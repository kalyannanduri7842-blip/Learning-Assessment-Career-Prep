import { evaluateDockerCpuQuota } from '../../modules/sprint25/docker-cpu-quota';

describe('evaluateDockerCpuQuota', () => {
  it('approves nominal docker_cpu_quota_score values inside [5, 90] pct_cpu', () => {
    const ok = evaluateDockerCpuQuota({ entityKey: 'sandbox-101', observedMetric: 47.5 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 90 and rejects negative inputs', () => {
    const over = evaluateDockerCpuQuota({ entityKey: 'sandbox-102', observedMetric: 111.25 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateDockerCpuQuota({ entityKey: '', observedMetric: 47.5 })).toThrow('entityKey');
    expect(() => evaluateDockerCpuQuota({ entityKey: 'sandbox-103', observedMetric: -1 })).toThrow('docker_cpu_quota_score');
  });
});
