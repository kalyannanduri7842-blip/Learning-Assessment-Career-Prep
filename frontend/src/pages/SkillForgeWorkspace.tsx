import React, { useEffect, useState } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import {
  Award, Bell, BookOpen, Code2, FileText, GraduationCap, LayoutDashboard,
  LogOut, Moon, PenTool, Shield, Sun, Trophy
} from 'lucide-react';
import { logout, RootState, toggleTheme } from '../store/authSlice';
import api from '../services/api';
import DashboardView from '../components/DashboardView';
import { ExamEngineView, CodingPracticeView } from '../components/ExamCodingViews';
import { InterviewPrepView, ResumeBuilderView } from '../components/InterviewResumeViews';
import { LeaderboardAndAdminView } from '../components/LeaderboardAdminViews';

const NAV = [
  { id: 'dashboard', label: 'Analytics Dashboard', icon: LayoutDashboard },
  { id: 'exams', label: 'Mock Tests', icon: PenTool },
  { id: 'coding', label: 'Coding Practice', icon: Code2 },
  { id: 'interview', label: 'Interview Prep', icon: BookOpen },
  { id: 'resume', label: 'Resume Builder', icon: FileText },
  { id: 'leaderboard', label: 'Leaderboard', icon: Trophy },
  { id: 'notifications', label: 'Notifications', icon: Bell },
  { id: 'authoring', label: 'Question & Exam Bank', icon: Award, roles: ['ADMIN', 'INSTRUCTOR', 'PLACEMENT_COORDINATOR'] },
  { id: 'admin', label: 'Cohort & Admin', icon: Shield, roles: ['ADMIN', 'PLACEMENT_COORDINATOR'] }
];

export default function SkillForgeWorkspace() {
  const { user, darkMode } = useSelector((s: RootState) => s.auth);
  const dispatch = useDispatch();
  const [tab, setTab] = useState('dashboard');
  const [toast, setToast] = useState<{ msg: string; err: boolean } | null>(null);

  const [analytics, setAnalytics] = useState<any>(null);
  const [exams, setExams] = useState<any[]>([]);
  const [categories, setCategories] = useState<any[]>([]);
  const [problems, setProblems] = useState<any[]>([]);
  const [submissions, setSubmissions] = useState<any[]>([]);
  const [interviewQs, setInterviewQs] = useState<any[]>([]);
  const [notes, setNotes] = useState<any[]>([]);
  const [revisions, setRevisions] = useState<any[]>([]);
  const [resume, setResume] = useState<any>(null);
  const [leaderboard, setLeaderboard] = useState<any[]>([]);
  const [notifications, setNotifications] = useState<any[]>([]);
  const [announcements, setAnnouncements] = useState<any[]>([]);
  const [users, setUsers] = useState<any[]>([]);
  const [auditLogs, setAuditLogs] = useState<any[]>([]);

  const notify = (msg: string, err = false) => {
    setToast({ msg, err });
    setTimeout(() => setToast(null), 4000);
  };

  const roles = user?.roles || [];
  const hasAny = (allowed?: string[]) => !allowed || allowed.some((r) => roles.includes(r));

  const loadAll = async () => {
    const safeGet = async (url: string, fallback: any) => {
      try { const res = await api.get(url); return res.data.data; } catch { return fallback; }
    };

    const [an, ex, cat, prb, sub, iq, nt, rev, rsm, lb, ntf, ann] = await Promise.all([
      safeGet('/analytics/dashboard', null),
      safeGet('/exams', []),
      safeGet('/exams/categories', []),
      safeGet('/coding/problems', { content: [] }),
      safeGet('/coding/submissions/me', []),
      safeGet('/interview/questions', []),
      safeGet('/notes', []),
      safeGet('/revisions', []),
      safeGet('/resumes/me', null),
      safeGet('/leaderboard?period=GLOBAL', []),
      safeGet('/notifications/me', []),
      safeGet('/announcements', [])
    ]);

    setAnalytics(an); setExams(ex); setCategories(cat); setProblems(prb.content || []);
    setSubmissions(sub); setInterviewQs(iq); setNotes(nt); setRevisions(rev);
    setResume(rsm); setLeaderboard(lb); setNotifications(ntf); setAnnouncements(ann);

    if (hasAny(['ADMIN', 'PLACEMENT_COORDINATOR'])) setUsers(await safeGet('/users', []));
    if (hasAny(['ADMIN'])) setAuditLogs(await safeGet('/audit-logs', []));
  };

  useEffect(() => { loadAll(); }, []);

  return (
    <div className={`sf-shell ${darkMode ? 'dark-mode' : ''}`}>
      <aside className="sf-sidebar">
        <div className="sf-brand">
          <div className="sf-logo"><GraduationCap size={18} /></div>
          <div>
            <div style={{ fontWeight: 800, fontSize: 16 }}>SkillForge</div>
            <div style={{ fontSize: 11, color: '#94a3b8' }}>Placement &amp; Learning ERP</div>
          </div>
        </div>
        <div className="sf-nav-list">
          {NAV.filter((n) => hasAny(n.roles)).map((n) => {
            const Icon = n.icon;
            return (
              <button key={n.id} className={`sf-nav-btn ${tab === n.id ? 'active' : ''}`} onClick={() => setTab(n.id)}>
                <Icon size={16} /><span>{n.label}</span>
              </button>
            );
          })}
        </div>
      </aside>

      <div className="sf-main">
        <header className="sf-topbar">
          <div style={{ fontWeight: 700, fontSize: 15 }}>Welcome, {user?.fullName} ({user?.collegeName})</div>
          <div style={{ display: 'flex', alignItems: 'center', gap: 10 }}>
            <span className="sf-badge">{roles[0]}</span>
            <button className="sf-btn sf-btn-outline" onClick={() => dispatch(toggleTheme())}>
              {darkMode ? <Sun size={15} /> : <Moon size={15} />}
            </button>
            <button className="sf-btn sf-btn-outline" onClick={() => dispatch(logout())}>
              <LogOut size={15} /> Logout
            </button>
          </div>
        </header>

        <main className="sf-pad">
          {toast && (
            <div style={{ padding: 10, borderRadius: 8, marginBottom: 14, background: toast.err ? '#fee2e2' : '#dcfce7', color: toast.err ? '#991b1b' : '#166534', fontWeight: 600, fontSize: 13 }}>
              {toast.msg}
            </div>
          )}

          {tab === 'dashboard' && <DashboardView analytics={analytics} announcements={announcements} />}
          {tab === 'exams' && <ExamEngineView exams={exams} onRefresh={loadAll} notify={notify} />}
          {tab === 'coding' && <CodingPracticeView problems={problems} submissions={submissions} onRefresh={loadAll} notify={notify} />}
          {tab === 'interview' && <InterviewPrepView questions={interviewQs} notes={notes} revisions={revisions} onRefresh={loadAll} notify={notify} />}
          {tab === 'resume' && <ResumeBuilderView resume={resume} onRefresh={loadAll} notify={notify} />}
          {['leaderboard', 'notifications', 'authoring', 'admin'].includes(tab) && (
            <LeaderboardAndAdminView
              tab={tab} leaderboard={leaderboard} notifications={notifications}
              users={users} auditLogs={auditLogs} categories={categories}
              onRefresh={loadAll} notify={notify}
            />
          )}
        </main>
      </div>
    </div>
  );
}
