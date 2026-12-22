import React from 'react';
import { BrowserRouter, Navigate, Route, Routes } from 'react-router-dom';
import { Provider, useSelector } from 'react-redux';
import { RootState, store } from './store/authSlice';
import LoginPage from './pages/LoginPage';
import SkillForgeWorkspace from './pages/SkillForgeWorkspace';

function Protected({ children }: { children: React.ReactElement }) {
  const user = useSelector((s: RootState) => s.auth.user);
  return user ? children : <Navigate to="/login" replace />;
}

export function SkillForgeRoutes() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/login" element={<LoginPage />} />
        <Route path="/app" element={<Protected><SkillForgeWorkspace /></Protected>} />
        <Route path="*" element={<Navigate to="/app" replace />} />
      </Routes>
    </BrowserRouter>
  );
}

export default function App() {
  return (
    <Provider store={store}>
      <SkillForgeRoutes />
    </Provider>
  );
}
