import React from 'react';
import { render, screen } from '@testing-library/react';
import { describe, expect, it } from 'vitest';
import App from '../App';

describe('SkillForge Enterprise Career Prep UI', () => {
  it('renders login and registration portal with all 4 role shortcuts', () => {
    render(<App />);
    expect(screen.getByRole('heading', { name: /SkillForge/i })).toBeInTheDocument();
    expect(screen.getByRole('button', { name: /Student Sign Up/i })).toBeInTheDocument();
    expect(screen.getByRole('button', { name: /Instructor/i })).toBeInTheDocument();
    expect(screen.getByRole('button', { name: /Platform Admin/i })).toBeInTheDocument();
  });
});
