import { oauth2PkceFlowCurriculumBank, evaluateOauth2PkceFlowMastery, scoreOauth2PkceFlowCodeVerifierS256Signal } from '../../curriculum/appsec/oauth2-pkce-flow';
import { rbacAbacPolicyCurriculumBank, evaluateRbacAbacPolicyMastery, scoreRbacAbacPolicyTenantClaimCheckSignal } from '../../curriculum/appsec/rbac-abac-policy';
import { sqliXssSanitizerCurriculumBank, evaluateSqliXssSanitizerMastery, scoreSqliXssSanitizerParameterizedBindSignal } from '../../curriculum/appsec/sqli-xss-sanitizer';
import { tlsMtlsCertChainCurriculumBank, evaluateTlsMtlsCertChainMastery, scoreTlsMtlsCertChainOcspStaplingVerifySignal } from '../../curriculum/appsec/tls-mtls-cert-chain';
import { supplychainSbomScanCurriculumBank, evaluateSupplychainSbomScanMastery, scoreSupplychainSbomScanCyclonedxCveGateSignal } from '../../curriculum/appsec/supplychain-sbom-scan';

describe('SkillForge appsec curriculum modules', () => {
  it('evaluates Oauth2PkceFlow mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of oauth2PkceFlowCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateOauth2PkceFlowMastery(scores);
    expect(passed.totalNodes).toBe(oauth2PkceFlowCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = oauth2PkceFlowCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateOauth2PkceFlowMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreOauth2PkceFlowCodeVerifierS256Signal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates RbacAbacPolicy mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of rbacAbacPolicyCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateRbacAbacPolicyMastery(scores);
    expect(passed.totalNodes).toBe(rbacAbacPolicyCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = rbacAbacPolicyCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateRbacAbacPolicyMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreRbacAbacPolicyTenantClaimCheckSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates SqliXssSanitizer mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of sqliXssSanitizerCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateSqliXssSanitizerMastery(scores);
    expect(passed.totalNodes).toBe(sqliXssSanitizerCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = sqliXssSanitizerCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateSqliXssSanitizerMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreSqliXssSanitizerParameterizedBindSignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates TlsMtlsCertChain mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of tlsMtlsCertChainCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateTlsMtlsCertChainMastery(scores);
    expect(passed.totalNodes).toBe(tlsMtlsCertChainCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = tlsMtlsCertChainCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateTlsMtlsCertChainMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreTlsMtlsCertChainOcspStaplingVerifySignal(95, 100, 1)).toBeLessThan(95);
  });

  it('evaluates SupplychainSbomScan mastery and flags remediation below threshold', () => {
    const scores: Record<string, number> = {};
    for (const node of supplychainSbomScanCurriculumBank) {
      scores[node.nodeId] = 98;
    }
    const passed = evaluateSupplychainSbomScanMastery(scores);
    expect(passed.totalNodes).toBe(supplychainSbomScanCurriculumBank.length);
    expect(passed.clearedForPromotion).toBe(true);
    expect(passed.remediationNodes.length).toBe(0);

    const firstId = supplychainSbomScanCurriculumBank[0].nodeId;
    scores[firstId] = 35;
    const failed = evaluateSupplychainSbomScanMastery(scores);
    expect(failed.clearedForPromotion).toBe(false);
    expect(failed.remediationNodes.map((n) => n.nodeId)).toContain(firstId);
    expect(scoreSupplychainSbomScanCyclonedxCveGateSignal(95, 100, 1)).toBeLessThan(95);
  });
});
