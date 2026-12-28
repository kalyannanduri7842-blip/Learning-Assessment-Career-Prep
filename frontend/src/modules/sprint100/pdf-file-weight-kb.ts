export interface PdfFileWeightKbParams {
  readonly subjectId: string;
  readonly measured: number;
  readonly deltaPct?: number;
}

export interface PdfFileWeightKbReport {
  readonly subjectId: string;
  readonly normalizedValue: number;
  readonly passed: boolean;
  readonly ceilingMargin: number;
  readonly unit: 'KB';
}

/**
 * Prevents bloated multi-MB image-only PDF uploads.
 */
export function verifyPdfFileWeightKb(params: PdfFileWeightKbParams): PdfFileWeightKbReport {
  if (!params.subjectId.trim()) {
    throw new Error('subjectId is required');
  }
  const delta = params.deltaPct ?? 0;
  if (!Number.isFinite(params.measured) || params.measured < 0 || !Number.isFinite(delta) || delta < -40) {
    throw new Error('Invalid pdf_file_weight_kb_val measurement');
  }
  const normalizedValue = Number((params.measured * (1 + delta / 100)).toFixed(2));
  return {
    subjectId: params.subjectId.trim(),
    normalizedValue,
    passed: normalizedValue >= 15 && normalizedValue <= 2048,
    ceilingMargin: Number((2048 - normalizedValue).toFixed(2)),
    unit: 'KB',
  };
}
