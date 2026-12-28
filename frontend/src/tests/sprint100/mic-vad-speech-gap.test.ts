import { verifyMicVadSpeechGap } from '../../modules/sprint100/mic-vad-speech-gap';

describe('verifyMicVadSpeechGap', () => {
  it('passes valid mic_vad_speech_gap_val inside [0, 10] alerts', () => {
    const res = verifyMicVadSpeechGap({ subjectId: 'proctor-100-a', measured: 5.0 });
    expect(res.passed).toBe(true);
    expect(res.ceilingMargin).toBeGreaterThanOrEqual(0);
  });

  it('rejects out-of-range measurements above 10 and invalid inputs', () => {
    expect(verifyMicVadSpeechGap({ subjectId: 'proctor-100-b', measured: 14.0 }).passed).toBe(false);
    expect(() => verifyMicVadSpeechGap({ subjectId: '', measured: 5.0 })).toThrow('subjectId');
    expect(() => verifyMicVadSpeechGap({ subjectId: 'proctor-100-c', measured: -3 })).toThrow('mic_vad_speech_gap_val');
  });
});
