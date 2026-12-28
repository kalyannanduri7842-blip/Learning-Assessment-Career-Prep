import { verifyTrieBranchFactor } from '../../modules/sprint100/trie-branch-factor';

describe('verifyTrieBranchFactor', () => {
  it('passes valid trie_branch_factor_val inside [2, 64] edges', () => {
    const res = verifyTrieBranchFactor({ subjectId: 'dsa-100-a', measured: 33.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 64 and invalid inputs', () => {
    expect(verifyTrieBranchFactor({ subjectId: 'dsa-100-b', measured: 79.5 }).passed).toBe(false);
    expect(() => verifyTrieBranchFactor({ subjectId: '', measured: 33.0 })).toThrow('subjectId');
    expect(() => verifyTrieBranchFactor({ subjectId: 'dsa-100-c', measured: -3 })).toThrow('trie_branch_factor_val');
  });
});
