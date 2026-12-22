import React from 'react';
import { BarChart, Bar, XAxis, YAxis, Tooltip, ResponsiveContainer, CartesianGrid } from 'recharts';

export default function DashboardView({ analytics, announcements }: { analytics: any; announcements: any[] }) {
  if (!analytics) return <div className="sf-card">Loading analytics dashboard...</div>;
  const k = analytics.kpis || {};

  const cards = [
    { label: 'Mock Tests Attempted', value: k.testsAttempted ?? 0 },
    { label: 'Average Score', value: k.averageScore ?? 0 },
    { label: 'Highest Score', value: k.highestScore ?? 0 },
    { label: 'Accuracy %', value: `${k.accuracyPercent ?? 0}%` },
    { label: 'Coding Solved', value: k.codingSolved ?? 0 },
    { label: 'Leaderboard Points', value: k.totalPoints ?? 0 },
    { label: 'Daily Prep Streak', value: `${k.dailyStreak ?? 0} Days` },
    { label: 'Registered Students', value: k.totalStudents ?? 0 }
  ];

  return (
    <div>
      <div className="sf-kpi-grid">
        {cards.map((c) => (
          <div className="sf-card" key={c.label}>
            <div style={{ fontSize: 11, fontWeight: 700, color: 'var(--sf-muted)', textTransform: 'uppercase' }}>{c.label}</div>
            <div style={{ fontSize: 24, fontWeight: 800, marginTop: 6 }}>{c.value}</div>
          </div>
        ))}
      </div>

      <div className="sf-charts">
        <div className="sf-card">
          <h3 style={{ marginTop: 0 }}>Topic Mastery &amp; Readiness %</h3>
          <div style={{ width: '100%', height: 240 }}>
            <ResponsiveContainer>
              <BarChart data={analytics.topicPerformance || []}>
                <CartesianGrid strokeDasharray="3 3" />
                <XAxis dataKey="topic" />
                <YAxis />
                <Tooltip />
                <Bar dataKey="pct" fill="#4f46e5" radius={[5, 5, 0, 0]} />
              </BarChart>
            </ResponsiveContainer>
          </div>
        </div>

        <div className="sf-card">
          <h3 style={{ marginTop: 0 }}>Strengths vs Improvement Areas</h3>
          <div style={{ display: 'grid', gap: 10 }}>
            <div>
              <strong>Strong Topics:</strong>{' '}
              {(k.strongTopics || []).map((t: string) => <span key={t} className="sf-badge" style={{ marginRight: 6 }}>{t}</span>)}
            </div>
            <div>
              <strong>Focus Areas:</strong>{' '}
              {(k.weakTopics || []).map((t: string) => <span key={t} className="sf-badge" style={{ background: '#fee2e2', color: '#991b1b', marginRight: 6 }}>{t}</span>)}
            </div>
          </div>
          <h4 style={{ marginBottom: 8 }}>Cohort Announcements</h4>
          {(announcements || []).slice(0, 3).map((a: any) => (
            <div key={a.id} style={{ padding: '8px 0', borderBottom: '1px solid var(--sf-border)', fontSize: 13 }}>
              <strong>{a.title}</strong> — <span style={{ color: 'var(--sf-muted)' }}>{a.content}</span>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
}
