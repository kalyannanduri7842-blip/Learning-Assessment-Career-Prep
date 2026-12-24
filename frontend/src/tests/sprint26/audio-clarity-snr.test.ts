import { checkAudioClaritySnr } from '../../modules/sprint26/audio-clarity-snr';

describe('checkAudioClaritySnr', () => {
  it('passes valid audio_clarity_snr_val readings within [15, 60] db_snr', () => {
    const res = checkAudioClaritySnr({ targetId: 'interview-26-a', reading: 37.5 });
    expect(res.passed).toBe(true);
    expect(res.remainingBuffer).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-range readings above 60 and validates bounds', () => {
    expect(checkAudioClaritySnr({ targetId: 'interview-26-b', reading: 71.25 }).passed).toBe(false);
    expect(() => checkAudioClaritySnr({ targetId: '', reading: 37.5 })).toThrow('targetId');
    expect(() => checkAudioClaritySnr({ targetId: 'interview-26-c', reading: -2 })).toThrow('audio_clarity_snr_val');
  });
});
