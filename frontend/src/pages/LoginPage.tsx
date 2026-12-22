import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useDispatch } from 'react-redux';
import { GraduationCap } from 'lucide-react';
import api from '../services/api';
import { setCredentials } from '../store/authSlice';

const DEMO_USERS = [
  { label: 'Student (Aarav)', email: 'student@skillforge.demo' },
  { label: 'Instructor (Dr. Meera)', email: 'instructor@skillforge.demo' },
  { label: 'Placement Coordinator', email: 'coordinator@skillforge.demo' },
  { label: 'Platform Admin', email: 'admin@skillforge.demo' }
];

export default function LoginPage() {
  const [mode, setMode] = useState<'login' | 'register'>('login');
  const [fullName, setFullName] = useState('');
  const [collegeName, setCollegeName] = useState('National Institute of Technology');
  const [email, setEmail] = useState('student@skillforge.demo');
  const [password, setPassword] = useState('SkillForge@1234');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const dispatch = useDispatch();
  const navigate = useNavigate();

  const submit = async (e: React.FormEvent) => {
    e.preventDefault();
    setError('');
    setLoading(true);
    try {
      const res = mode === 'login'
        ? await api.post('/auth/login', { email, password })
        : await api.post('/auth/register', { fullName, email, password, collegeName, degree: 'B.Tech CSE', graduationYear: 2027, targetRole: 'Software Engineer' });
      dispatch(setCredentials({ token: res.data.data.accessToken, user: res.data.data.user }));
      navigate('/app');
    } catch (err: any) {
      setError(err.response?.data?.message || 'Authentication failed');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="sf-login-bg">
      <div className="sf-login-card">
        <div style={{ display: 'flex', alignItems: 'center', gap: 12, marginBottom: 18 }}>
          <div className="sf-logo"><GraduationCap size={20} /></div>
          <div>
            <h1 style={{ margin: 0, fontSize: 22 }}>SkillForge</h1>
            <div style={{ fontSize: 12, color: '#64748b' }}>Smart Learning, Aptitude &amp; Career Preparation</div>
          </div>
        </div>

        <div style={{ display: 'flex', gap: 8, marginBottom: 14 }}>
          <button type="button" className={`sf-btn ${mode === 'login' ? 'sf-btn-primary' : 'sf-btn-outline'}`} onClick={() => setMode('login')}>Sign In</button>
          <button type="button" className={`sf-btn ${mode === 'register' ? 'sf-btn-primary' : 'sf-btn-outline'}`} onClick={() => setMode('register')}>Student Sign Up</button>
        </div>

        {error && <div style={{ background: '#fee2e2', color: '#991b1b', padding: 10, borderRadius: 8, fontSize: 13, marginBottom: 12 }}>{error}</div>}

        <form onSubmit={submit} style={{ display: 'grid', gap: 10 }}>
          {mode === 'register' && (
            <>
              <input className="sf-input" placeholder="Full Name" value={fullName} onChange={(e) => setFullName(e.target.value)} required />
              <input className="sf-input" placeholder="College / University Name" value={collegeName} onChange={(e) => setCollegeName(e.target.value)} required />
            </>
          )}
          <input className="sf-input" type="email" placeholder="Email Address" value={email} onChange={(e) => setEmail(e.target.value)} required />
          <input className="sf-input" type="password" placeholder="Password" value={password} onChange={(e) => setPassword(e.target.value)} required />
          <button type="submit" className="sf-btn sf-btn-primary" style={{ justifyContent: 'center', padding: 11 }} disabled={loading}>
            {loading ? 'Please wait...' : mode === 'login' ? 'Enter SkillForge Workspace' : 'Create Student Account'}
          </button>
        </form>

        {mode === 'login' && (
          <div style={{ marginTop: 16, paddingTop: 12, borderTop: '1px solid #e2e8f0' }}>
            <div style={{ fontSize: 11, fontWeight: 700, color: '#64748b', textTransform: 'uppercase' }}>Demo Accounts (Password: SkillForge@1234)</div>
            <div className="sf-role-chips">
              {DEMO_USERS.map((u) => (
                <button key={u.email} type="button" className="sf-chip" onClick={() => { setEmail(u.email); setPassword('SkillForge@1234'); }}>
                  {u.label}
                </button>
              ))}
            </div>
          </div>
        )}
      </div>
    </div>
  );
}
