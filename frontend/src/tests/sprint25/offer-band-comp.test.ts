import { evaluateOfferBandComp } from '../../modules/sprint25/offer-band-comp';

describe('evaluateOfferBandComp', () => {
  it('approves nominal offer_band_comp_score values inside [40, 100] percentile', () => {
    const ok = evaluateOfferBandComp({ entityKey: 'career-101', observedMetric: 70.0 });
    expect(ok.compliant).toBe(true);
    expect(ok.headroom).toBeGreaterThanOrEqual(0);
  });

  it('flags out-of-bounds readings above 100 and rejects negative inputs', () => {
    const over = evaluateOfferBandComp({ entityKey: 'career-102', observedMetric: 115.0 });
    expect(over.compliant).toBe(false);
    expect(() => evaluateOfferBandComp({ entityKey: '', observedMetric: 70.0 })).toThrow('entityKey');
    expect(() => evaluateOfferBandComp({ entityKey: 'career-103', observedMetric: -1 })).toThrow('offer_band_comp_score');
  });
});
