import React, { useEffect, useState } from 'react';
import { Clock, Play, Send } from 'lucide-react';
import api from '../services/api';

export function ExamEngineView({ exams, onRefresh, notify }: { exams: any[]; onRefresh: () => void; notify: (m: string, err?: boolean) => void }) {
  const [attempt, setAttempt] = useState<any>(null);
  const [qIdx, setQIdx] = useState(0);
  const [answers, setAnswers] = useState<Record<number, { selectedOption?: string; markedForReview?: boolean }>>({});
  const [secondsLeft, setSecondsLeft] = useState(0);
  const [result, setResult] = useState<any>(null);

  useEffect(() => {
    if (!attempt || secondsLeft <= 0) return;
    const t = setInterval(() => {
      setSecondsLeft((prev) => {
        if (prev <= 1) {
          clearInterval(t);
          submitExam(true);
          return 0;
        }
        return prev - 1;
      });
    }, 1000);
    return () => clearInterval(t);
  }, [attempt, secondsLeft]);

  const startExam = async (examId: number) => {
    try {
      const res = await api.post(`/exams/${examId}/start`);
      const data = res.data.data;
      setAttempt(data);
      setResult(null);
      setQIdx(0);
      setAnswers({});
      const ms = new Date(data.expiresAt).getTime() - Date.now();
      setSecondsLeft(Math.max(30, Math.floor(ms / 1000)));
    } catch (err: any) { notify(err.response?.data?.message || 'Failed to start exam', true); }
  };

  const selectOption = async (qId: number, opt: string, reviewFlag?: boolean) => {
    const next = { ...answers[qId], selectedOption: opt, markedForReview: reviewFlag ?? answers[qId]?.markedForReview ?? false };
    setAnswers((prev) => ({ ...prev, [qId]: next }));
    try {
      await api.post(`/exams/attempts/${attempt.attemptId}/answer`, { questionId: qId, selectedOption: opt, markedForReview: next.markedForReview });
    } catch (err: any) { notify(err.response?.data?.message || 'Save failed', true); }
  };

  const submitExam = async (autoSubmitted = false) => {
    if (!attempt) return;
    try {
      const res = await api.post(`/exams/attempts/${attempt.attemptId}/submit?autoSubmitted=${autoSubmitted}`);
      setResult(res.data.data);
      setAttempt(null);
      notify(autoSubmitted ? 'Timer expired: exam auto-submitted' : 'Exam evaluated & scored!');
      onRefresh();
    } catch (err: any) { notify(err.response?.data?.message || 'Submit failed', true); }
  };

  if (result) {
    return (
      <div className="sf-card">
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
          <h3 style={{ margin: 0 }}>Exam Result: {result.examTitle}</h3>
          <button className="sf-btn sf-btn-outline" onClick={() => setResult(null)}>Back to Mock Exams</button>
        </div>
        <p><strong>Score:</strong> {result.score} / {result.maxScore} | <strong>Accuracy:</strong> {result.accuracyPercent}% | <strong>Correct:</strong> {result.correctCount} | <strong>Wrong:</strong> {result.wrongCount}</p>
        {(result.review || []).map((r: any) => (
          <div key={r.questionId} style={{ padding: 10, borderBottom: '1px solid var(--sf-border)', fontSize: 13 }}>
            <div><strong>{r.prompt}</strong></div>
            <div>Your Answer: <strong>{r.selectedOption || 'Skipped'}</strong> | Correct Key: <strong style={{ color: '#16a34a' }}>{r.correctOption}</strong></div>
            <div style={{ color: 'var(--sf-muted)' }}>{r.explanation}</div>
          </div>
        ))}
      </div>
    );
  }

  if (attempt) {
    const q = attempt.questions[qIdx];
    const sel = answers[q.questionId]?.selectedOption;
    return (
      <div className="sf-card">
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: 14 }}>
          <h3 style={{ margin: 0 }}>{attempt.examTitle} — Question {qIdx + 1}/{attempt.questions.length}</h3>
          <div style={{ display: 'flex', gap: 10, alignItems: 'center' }}>
            <span className="sf-badge"><Clock size={12} /> {Math.floor(secondsLeft / 60)}m {secondsLeft % 60}s</span>
            <button className="sf-btn sf-btn-primary" onClick={() => submitExam(false)}><Send size={14} /> Submit Exam</button>
          </div>
        </div>
        <p style={{ fontSize: 15, fontWeight: 600 }}>{q.prompt}</p>
        <div style={{ display: 'grid', gap: 8, marginBottom: 14 }}>
          {(['A', 'B', 'C', 'D'] as const).map((opt) => (
            <button key={opt} className={`sf-btn ${sel === opt ? 'sf-btn-primary' : 'sf-btn-outline'}`} style={{ justifyContent: 'flex-start' }} onClick={() => selectOption(q.questionId, opt)}>
              <strong>{opt}.</strong> {q[`option${opt}`]}
            </button>
          ))}
        </div>
        <div style={{ display: 'flex', gap: 8, flexWrap: 'wrap' }}>
          <button className="sf-btn sf-btn-outline" disabled={qIdx === 0} onClick={() => setQIdx(qIdx - 1)}>Previous</button>
          <button className="sf-btn sf-btn-outline" disabled={qIdx === attempt.questions.length - 1} onClick={() => setQIdx(qIdx + 1)}>Next</button>
          <button className="sf-btn sf-btn-outline" onClick={() => selectOption(q.questionId, sel || '', true)}>Mark for Review</button>
        </div>
      </div>
    );
  }

  return (
    <div className="sf-card">
      <h3 style={{ marginTop: 0 }}>Timed Aptitude &amp; Technical Mock Tests</h3>
      <table className="sf-table">
        <thead><tr><th>Code</th><th>Title</th><th>Category</th><th>Duration</th><th>Negative Marking</th><th>Questions</th><th>Action</th></tr></thead>
        <tbody>{exams.map((ex) => (
          <tr key={ex.id}>
            <td><strong>{ex.examCode}</strong></td><td>{ex.title}</td><td>{ex.categoryName}</td>
            <td>{ex.durationMinutes} min</td><td>-{ex.negativeMarkPerWrong}</td><td>{ex.questionCount}</td>
            <td><button className="sf-btn sf-btn-primary" onClick={() => startExam(ex.id)}><Play size={13} /> Start</button></td>
          </tr>
        ))}</tbody>
      </table>
    </div>
  );
}

export function CodingPracticeView({ problems, submissions, onRefresh, notify }: { problems: any[]; submissions: any[]; onRefresh: () => void; notify: (m: string, err?: boolean) => void }) {
  const [selected, setSelected] = useState<any>(problems[0] || null);
  const [code, setCode] = useState(problems[0]?.starterCode || '');

  useEffect(() => {
    if (!selected && problems.length > 0) {
      setSelected(problems[0]);
      setCode(problems[0].starterCode || '');
    }
  }, [problems]);

  const submit = async () => {
    if (!selected) return;
    try {
      const res = await api.post('/coding/submit', { problemId: selected.id, language: selected.language, sourceCode: code });
      const sub = res.data.data;
      notify(`Sandbox Verdict: ${sub.verdict} (${sub.passedCases}/${sub.totalCases} cases)`);
      onRefresh();
    } catch (err: any) { notify(err.response?.data?.message || 'Submission error', true); }
  };

  return (
    <div style={{ display: 'grid', gridTemplateColumns: '1fr 1.2fr', gap: 16 }}>
      <div className="sf-card">
        <h3 style={{ marginTop: 0 }}>Coding Challenges (Isolated Runner)</h3>
        {problems.map((p) => (
          <div key={p.id} style={{ padding: 10, borderBottom: '1px solid var(--sf-border)', cursor: 'pointer' }} onClick={() => { setSelected(p); setCode(p.starterCode || ''); }}>
            <div style={{ display: 'flex', justifyContent: 'space-between' }}>
              <strong>{p.title}</strong>
              <span className="sf-badge">{p.language} • {p.difficulty} {p.solved ? '✓' : ''}</span>
            </div>
            <div style={{ fontSize: 12, color: 'var(--sf-muted)' }}>{p.topic}</div>
          </div>
        ))}
      </div>

      <div className="sf-card">
        {selected ? (
          <>
            <h3 style={{ marginTop: 0 }}>{selected.title}</h3>
            <p style={{ fontSize: 13 }}>{selected.description}</p>
            <div style={{ fontSize: 12, background: '#f1f5f9', color: '#0f172a', padding: 8, borderRadius: 6, marginBottom: 10 }}>
              <strong>Sample Input:</strong> {selected.sampleInput} | <strong>Expected Output:</strong> {selected.sampleOutput}
            </div>
            <textarea className="sf-textarea" rows={9} style={{ fontFamily: 'monospace' }} value={code} onChange={(e) => setCode(e.target.value)} />
            <div style={{ marginTop: 10, display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
              <button className="sf-btn sf-btn-primary" onClick={submit}>Run in Sandbox &amp; Submit</button>
              <span style={{ fontSize: 12, color: 'var(--sf-muted)' }}>{submissions.length} submissions recorded</span>
            </div>
          </>
        ) : 'Select a coding challenge'}
      </div>
    </div>
  );
}
