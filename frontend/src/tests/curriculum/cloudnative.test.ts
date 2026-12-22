import { k8sHpaPodDisruptCurriculumBank, evaluateK8sHpaPodDisruptMastery, scoreK8sHpaPodDisruptPdbMinAvailableSignal } from '../../curriculum/cloudnative/k8s-hpa-pod-disrupt';
import { istioEnvoyMtlsCurriculumBank, evaluateIstioEnvoyMtlsMastery, scoreIstioEnvoyMtlsCanaryWeightShiftSignal } from '../../curriculum/cloudnative/istio-envoy-mtls';
import { terraformStateDriftCurriculumBank, evaluateTerraformStateDriftMastery, scoreTerraformStateDriftRemoteLockDynamoSignal } from '../../curriculum/cloudnative/terraform-state-drift';
import { finopsSpotRightsizeCurriculumBank, evaluateFinopsSpotRightsizeMastery, scoreFinopsSpotRightsizeCpuThrottlingCfsSignal } from '../../curriculum/cloudnative/finops-spot-rightsize';
import { otelTraceSamplingCurriculumBank, evaluateOtelTraceSamplingMastery, scoreOtelTraceSamplingTailErrorSampleSignal } from '../../curriculum/cloudnative/otel-trace-sampling';

describe('SkillForge cloudnative curriculum modules', () => {
  it('evaluates K8sHpaPodDisrupt mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of k8sHpaPodDisruptCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateK8sHpaPodDisruptMastery(scores);
    expect(passed.totalNodes).toBe(k8sHpaPodDisruptCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = k8sHpaPodDisruptCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateK8sHpaPodDisruptMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreK8sHpaPodDisruptPdbMinAvailableSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates IstioEnvoyMtls mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of istioEnvoyMtlsCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateIstioEnvoyMtlsMastery(scores);
    expect(passed.totalNodes).toBe(istioEnvoyMtlsCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = istioEnvoyMtlsCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateIstioEnvoyMtlsMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreIstioEnvoyMtlsCanaryWeightShiftSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates TerraformStateDrift mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of terraformStateDriftCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateTerraformStateDriftMastery(scores);
    expect(passed.totalNodes).toBe(terraformStateDriftCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = terraformStateDriftCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateTerraformStateDriftMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreTerraformStateDriftRemoteLockDynamoSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates FinopsSpotRightsize mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of finopsSpotRightsizeCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateFinopsSpotRightsizeMastery(scores);
    expect(passed.totalNodes).toBe(finopsSpotRightsizeCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = finopsSpotRightsizeCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateFinopsSpotRightsizeMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreFinopsSpotRightsizeCpuThrottlingCfsSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates OtelTraceSampling mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of otelTraceSamplingCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateOtelTraceSamplingMastery(scores);
    expect(passed.totalNodes).toBe(otelTraceSamplingCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = otelTraceSamplingCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateOtelTraceSamplingMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreOtelTraceSamplingTailErrorSampleSignal(95, 100, 1)).toBeLessThan(95);
  });
});
