import { checkWebcamGazeDrift } from '../../modules/sprint26/webcam-gaze-drift';

describe('checkWebcamGazeDrift', () => {
  it('passes valid webcam_gaze_drift_val readings within [0, 12] sec_drift', () => {
    const res = checkWebcamGazeDrift({ targetId: 'proctor-26-a', reading: 6.0 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 12 and validates bounds', () => {
    expect(checkWebcamGazeDrift({ targetId: 'proctor-26-b', reading: 16.0 }).passed).toBe(false);
    expect(() => checkWebcamGazeDrift({ targetId: '', reading: 6.0 })).toThrow('targetId');
    expect(() => checkWebcamGazeDrift({ targetId: 'proctor-26-c', reading: -2 })).toThrow('webcam_gaze_drift_val');
  });
});
