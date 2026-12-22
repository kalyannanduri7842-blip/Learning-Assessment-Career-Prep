import React, { useState } from 'react';
import api from '../services/api';

export function LeaderboardAndAdminView({ tab, leaderboard, notifications, users, auditLogs, categories, onRefresh, notify }: any) {
  const [period, setPeriod] = useState('GLOBAL');
  const [college, setCollege] = useState('');
  const [annForm, setAnnForm] = useState({ title: '', content: '' });
  const [qForm, setQForm] = useState({ categoryId: '', prompt: '', optionA: '', optionB: '', optionC: '', optionD: '', correctOption: 'A', explanation: '', difficulty: 'MEDIUM' });

  const postAnnouncement = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      await api.post('/announcements', annForm);
      notify('Announcement published to cohort');
      setAnnForm({ title: '', content: '' });
      onRefresh();
    } catch { notify('Permission denied', true); }
  };

  const toggleUser = async (id: number, active: boolean) => {
    try {
      await api.patch(`/users/${id}/status?active=${active}`);
      notify('Account status updated');
      onRefresh();
    } catch { notify('Admin role required', true); }
  };

  const addQuestion = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      await api.post('/questions', { ...qForm, categoryId: Number(qForm.categoryId || categories[0]?.id) });
      notify('Question added to question bank');
      setQForm({ categoryId: '', prompt: '', optionA: '', optionB: '', optionC: '', optionD: '', correctOption: 'A', explanation: '', difficulty: 'MEDIUM' });
      onRefresh();
    } catch { notify('Instructor/Admin role required', true); }
  };

  if (tab === 'leaderboard') {
    const filtered = (leaderboard || []).filter((l: any) => !college || l.collegeName.toLowerCase().includes(college.toLowerCase()));
    return (
      <div className="sf-card">
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: 12, gap: 10 }}>
          <h3 style={{ margin: 0 }}>Verified Anti-Cheat Leaderboard</h3>
          <div style={{ display: 'flex', gap: 8 }}>
            <input className="sf-input" style={{ width: 200 }} placeholder="Filter by College..." value={college} onChange={(e) => setCollege(e.target.value)} />
            <select className="sf-select" style={{ width: 140 }} value={period} onChange={(e) => setPeriod(e.target.value)}>
              <option value="GLOBAL">GLOBAL</option><option value="WEEKLY">WEEKLY</option><option value="MONTHLY">MONTHLY</option>
            </select>
          </div>
        </div>
        <table className="sf-table">
          <thead><tr><th>Rank</th><th>Student</th><th>College</th><th>Total Pts</th><th>Weekly</th><th>Monthly</th></tr></thead>
          <tbody>{filtered.map((r: any) => (
            <tr key={r.userId}><td><strong>#{r.rank}</strong></td><td>{r.fullName}</td><td>{r.collegeName}</td><td>{r.totalPoints}</td><td>{r.weeklyPoints}</td><td>{r.monthlyPoints}</td></tr>
          ))}</tbody>
        </table>
      </div>
    );
  }

  if (tab === 'notifications') {
    return (
      <div className="sf-card">
        <h3 style={{ marginTop: 0 }}>Notifications &amp; Study Reminders</h3>
        {(notifications || []).map((n: any) => (
          <div key={n.id} style={{ padding: 10, borderBottom: '1px solid var(--sf-border)', fontSize: 13 }}>
            <span className="sf-badge">{n.category}</span> <strong>{n.title}</strong> — {n.message}
          </div>
        ))}
      </div>
    );
  }

  if (tab === 'authoring') {
    return (
      <div className="sf-card">
        <h3 style={{ marginTop: 0 }}>Instructor Authoring: Add Mock Test Question &amp; Announcements</h3>
        <form onSubmit={addQuestion} style={{ display: 'grid', gap: 8, marginBottom: 16 }}>
          <select className="sf-select" value={qForm.categoryId} onChange={(e) => setQForm({ ...qForm, categoryId: e.target.value })}>
            {(categories || []).map((c: any) => <option key={c.id} value={c.id}>{c.name}</option>)}
          </select>
          <input className="sf-input" placeholder="Question Prompt" value={qForm.prompt} onChange={(e) => setQForm({ ...qForm, prompt: e.target.value })} required />
          <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: 8 }}>
            <input className="sf-input" placeholder="Option A" value={qForm.optionA} onChange={(e) => setQForm({ ...qForm, optionA: e.target.value })} required />
            <input className="sf-input" placeholder="Option B" value={qForm.optionB} onChange={(e) => setQForm({ ...qForm, optionB: e.target.value })} required />
            <input className="sf-input" placeholder="Option C" value={qForm.optionC} onChange={(e) => setQForm({ ...qForm, optionC: e.target.value })} required />
            <input className="sf-input" placeholder="Option D" value={qForm.optionD} onChange={(e) => setQForm({ ...qForm, optionD: e.target.value })} required />
          </div>
          <div style={{ display: 'grid', gridTemplateColumns: '1fr 2fr', gap: 8 }}>
            <select className="sf-select" value={qForm.correctOption} onChange={(e) => setQForm({ ...qForm, correctOption: e.target.value })}>
              <option value="A">Correct: A</option><option value="B">Correct: B</option><option value="C">Correct: C</option><option value="D">Correct: D</option>
            </select>
            <input className="sf-input" placeholder="Detailed Explanation" value={qForm.explanation} onChange={(e) => setQForm({ ...qForm, explanation: e.target.value })} />
          </div>
          <button className="sf-btn sf-btn-primary" type="submit" style={{ width: 200 }}>Publish Question</button>
        </form>

        <form onSubmit={postAnnouncement} style={{ display: 'grid', gap: 8 }}>
          <input className="sf-input" placeholder="Announcement Title" value={annForm.title} onChange={(e) => setAnnForm({ ...annForm, title: e.target.value })} required />
          <input className="sf-input" placeholder="Announcement Content" value={annForm.content} onChange={(e) => setAnnForm({ ...annForm, content: e.target.value })} required />
          <button className="sf-btn sf-btn-outline" type="submit" style={{ width: 200 }}>Post Announcement</button>
        </form>
      </div>
    );
  }

  if (tab === 'admin') {
    return (
      <>
        <div className="sf-card" style={{ marginBottom: 16 }}>
          <h3 style={{ marginTop: 0 }}>Platform User &amp; Cohort Directory</h3>
          <table className="sf-table">
            <thead><tr><th>Name</th><th>Email</th><th>Role</th><th>College</th><th>Points</th><th>Status</th><th>Action</th></tr></thead>
            <tbody>{(users || []).map((u: any) => (
              <tr key={u.id}>
                <td>{u.fullName}</td><td>{u.email}</td><td>{u.roles?.join(', ')}</td><td>{u.collegeName}</td><td>{u.totalPoints}</td>
                <td><span className="sf-badge">{u.active ? 'ACTIVE' : 'DISABLED'}</span></td>
                <td><button className="sf-btn sf-btn-outline" onClick={() => toggleUser(u.id, !u.active)}>{u.active ? 'Deactivate' : 'Activate'}</button></td>
              </tr>
            ))}</tbody>
          </table>
        </div>

        <div className="sf-card">
          <h3 style={{ marginTop: 0 }}>Security Audit Trail</h3>
          <table className="sf-table">
            <thead><tr><th>Actor</th><th>Action</th><th>Entity</th><th>Details</th></tr></thead>
            <tbody>{(auditLogs || []).map((a: any) => (
              <tr key={a.id}><td>{a.actorUsername}</td><td><span className="sf-badge">{a.action}</span></td><td>{a.entityType} #{a.entityId}</td><td>{a.details}</td></tr>
            ))}</tbody>
          </table>
        </div>
      </>
    );
  }

  return null;
}
