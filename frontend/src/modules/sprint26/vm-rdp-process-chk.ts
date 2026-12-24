export interface VmRdpProcessChkRequest {
  readonly targetId: string;
  readonly reading: number;
  readonly adjustmentPct?: number;
}

export interface VmRdpProcessChkVerdict {
  readonly targetId: string;
  readonly adjustedValue: number;
  readonly passed: boolean;
  readonly remainingBuffer: number;
  readonly unit: 'blocked_procs';
}

/**
 * Flags unauthorized remote-control processes during sessions.
 */
export function checkVmRdpProcessChk(req: VmRdpProcessChkRequest): VmRdpProcessChkVerdict {
  if (!req.targetId.trim()) {
    throw new Error('targetId is required');
  }
  const adj = req.adjustmentPct ?? 0;
  if (!Number.isFinite(req.reading) || req.reading < 0 || !Number.isFinite(adj) || adj < -50) {
    throw new Error('Invalid vm_rdp_process_chk_val reading');
  }
  const adjustedValue = Number((req.reading * (1 + adj / 100)).toFixed(2));
  return {
    targetId: req.targetId.trim(),
    adjustedValue,
    passed: adjustedValue >= 0 && adjustedValue <= 0,
    remainingBuffer: Number((0 - adjustedValue).toFixed(2)),
    unit: 'blocked_procs',
  };
}
