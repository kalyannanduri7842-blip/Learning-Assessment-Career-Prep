import React, { useEffect, useState } from 'react';
import { Bookmark, Printer } from 'lucide-react';
import api from '../services/api';

export function InterviewPrepView({ questions, notes, revisions, onRefresh, notify }: { questions: any[]; notes: any[]; revisions: any[]; onRefresh: () => void; notify: (m: string, err?: boolean) => void }) {
  const [topicFilter, setTopicFilter] = useState('');
  const [noteForm, setNoteForm] = useState({ title: '', content: '' });

  const toggleBm = async (qId: number) => {
    try {
      await api.post(`/bookmarks?targetType=INTERVIEW&targetId=${qId}`);
      notify('Bookmark updated');
      onRefresh();
    } catch { notify('Bookmark failed', true); }
  };

  const addRev = async (qId: number) => {
    try {
      await api.post(`/revisions?interviewQuestionId=${qId}&intervalDays=3`);
      notify('Scheduled spaced repetition review (+3 days)');
      onRefresh();
    } catch { notify('Schedule failed', true); }
  };

  const saveNote = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      await api.post('/notes', noteForm);
      notify('Study note saved');
      setNoteForm({ title: '', content: '' });
      onRefresh();
    } catch { notify('Note error', true); }
  };

  const filtered = topicFilter ? questions.filter((q) => q.topic.toLowerCase().includes(topicFilter.toLowerCase())) : questions;

  return (
    <div style={{ display: 'grid', gap: 16 }}>
      <div className="sf-card">
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: 10 }}>
          <h3 style={{ margin: 0 }}>Structured Interview Preparation &amp; Spaced Repetition</h3>
          <input className="sf-input" style={{ width: 240 }} placeholder="Filter topic (Java, Spring, SQL)..." value={topicFilter} onChange={(e) => setTopicFilter(e.target.value)} />
        </div>
        {filtered.map((q) => (
          <div key={q.id} style={{ padding: 12, borderBottom: '1px solid var(--sf-border)' }}>
            <div style={{ display: 'flex', justifyContent: 'space-between', gap: 10 }}>
              <strong>{q.question}</strong>
              <span className="sf-badge">{q.topic} • {q.difficulty}</span>
            </div>
            <p style={{ fontSize: 13, color: 'var(--sf-muted)', margin: '6px 0' }}>{q.modelAnswer}</p>
            <div style={{ display: 'flex', gap: 8 }}>
              <button className="sf-btn sf-btn-outline" onClick={() => toggleBm(q.id)}><Bookmark size={13} /> {q.bookmarked ? 'Bookmarked' : 'Bookmark'}</button>
              <button className="sf-btn sf-btn-outline" onClick={() => addRev(q.id)}>Schedule Revision (+3d)</button>
            </div>
          </div>
        ))}
      </div>

      <div className="sf-card">
        <h3 style={{ marginTop: 0 }}>Personal Study Notes &amp; Upcoming Revisions ({revisions.length})</h3>
        <form onSubmit={saveNote} style={{ display: 'grid', gap: 8, marginBottom: 12 }}>
          <input className="sf-input" placeholder="Note Title" value={noteForm.title} onChange={(e) => setNoteForm({ ...noteForm, title: e.target.value })} required />
          <textarea className="sf-textarea" placeholder="Key takeaways..." value={noteForm.content} onChange={(e) => setNoteForm({ ...noteForm, content: e.target.value })} required />
          <button className="sf-btn sf-btn-primary" type="submit" style={{ width: 160 }}>Save Study Note</button>
        </form>
        {notes.map((n) => (
          <div key={n.id} style={{ padding: 8, borderBottom: '1px solid var(--sf-border)', fontSize: 13 }}>
            <strong>{n.title}</strong>: {n.content}
          </div>
        ))}
      </div>
    </div>
  );
}

export function ResumeBuilderView({ resume, onRefresh, notify }: { resume: any; onRefresh: () => void; notify: (m: string, err?: boolean) => void }) {
  const [form, setForm] = useState<any>(resume || { templateName: 'ATS_PRO', headline: '', summary: '', skillsCsv: '', educationSummary: '', achievementsSummary: '', projects: [], certifications: [] });

  useEffect(() => {
    if (resume) setForm(resume);
  }, [resume]);

  const save = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      await api.put('/resumes/me', {
        templateName: form.templateName || 'ATS_PRO',
        headline: form.headline,
        summary: form.summary,
        skillsCsv: form.skillsCsv,
        educationSummary: form.educationSummary,
        achievementsSummary: form.achievementsSummary,
        projects: form.projects || [],
        certifications: form.certifications || []
      });
      notify('Resume & portfolio saved to database');
      onRefresh();
    } catch { notify('Save failed', true); }
  };

  return (
    <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: 16 }}>
      <div className="sf-card">
        <h3 style={{ marginTop: 0 }}>Resume &amp; Portfolio Editor</h3>
        <form onSubmit={save} style={{ display: 'grid', gap: 10 }}>
          <select className="sf-select" value={form.templateName} onChange={(e) => setForm({ ...form, templateName: e.target.value })}>
            <option value="ATS_PRO">Template: ATS_PRO</option>
            <option value="CLASSIC">Template: CLASSIC</option>
            <option value="MODERN">Template: MODERN</option>
          </select>
          <input className="sf-input" placeholder="Headline" value={form.headline || ''} onChange={(e) => setForm({ ...form, headline: e.target.value })} />
          <textarea className="sf-textarea" rows={3} placeholder="Professional Summary" value={form.summary || ''} onChange={(e) => setForm({ ...form, summary: e.target.value })} />
          <input className="sf-input" placeholder="Skills (comma-separated)" value={form.skillsCsv || ''} onChange={(e) => setForm({ ...form, skillsCsv: e.target.value })} />
          <input className="sf-input" placeholder="Education" value={form.educationSummary || ''} onChange={(e) => setForm({ ...form, educationSummary: e.target.value })} />
          <button className="sf-btn sf-btn-primary" type="submit">Save Resume</button>
        </form>
      </div>

      <div className="sf-card" style={{ background: '#ffffff', color: '#0f172a' }}>
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
          <h3 style={{ margin: 0 }}>Live Resume Preview ({form.templateName})</h3>
          <button className="sf-btn sf-btn-outline" onClick={() => window.print()}><Printer size={14} /> Export PDF</button>
        </div>
        <hr />
        <h2 style={{ margin: '6px 0' }}>{form.fullName}</h2>
        <div style={{ fontSize: 13, color: '#4f46e5', fontWeight: 600 }}>{form.headline}</div>
        <p style={{ fontSize: 13 }}>{form.summary}</p>
        <h4>Technical Skills</h4>
        <p style={{ fontSize: 13 }}>{form.skillsCsv}</p>
        <h4>Education</h4>
        <p style={{ fontSize: 13 }}>{form.educationSummary}</p>
        <h4>Featured Projects</h4>
        {(form.projects || []).map((p: any, idx: number) => (
          <div key={idx} style={{ fontSize: 13, marginBottom: 6 }}>
            <strong>{p.title}</strong> ({p.techStack}) — {p.description}
          </div>
        ))}
      </div>
    </div>
  );
}
