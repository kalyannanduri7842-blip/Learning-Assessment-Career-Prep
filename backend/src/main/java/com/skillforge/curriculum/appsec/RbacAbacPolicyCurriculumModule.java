package com.skillforge.curriculum.appsec;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class RbacAbacPolicyCurriculumModule {

    public record RbacAbacPolicyScenarioSpec(
        String scenarioKey,
        String subDomainTag,
        String complexityTarget,
        String companyTrack,
        int timeBudgetMs,
        int difficultyRank,
        double masteryWeight,
        double passFloorScore,
        String diagnosticFocus
    ) {}

    public record RbacAbacPolicyEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<RbacAbacPolicyScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, RbacAbacPolicyScenarioSpec> registryIndex = new LinkedHashMap<>();

    public RbacAbacPolicyCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<RbacAbacPolicyScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public RbacAbacPolicyEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<RbacAbacPolicyScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new RbacAbacPolicyEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<RbacAbacPolicyScenarioSpec> loadPhaseOneEntries() {
        List<RbacAbacPolicyScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_001",
            "tenant_claim_check_edgeboundary",
            "O_LOG_N_RBACABACPOLICY",
            "CloudInfra_RbacAbacPolicy",
            33,
            2,
            1.15,
            96.0,
            "RbacAbacPolicyEdgeBoundary_tenant_claim_check_Probe_001"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_002",
            "idor_object_guard_faultrecovery",
            "O_N_LINEAR_RBACABACPOLICY",
            "HyperScaleDB_RbacAbacPolicy",
            65,
            3,
            1.3,
            91.7,
            "RbacAbacPolicyFaultRecovery_idor_object_guard_Probe_002"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_003",
            "least_privilege_acl_shardrebalance",
            "O_N_LOG_N_RBACABACPOLICY",
            "DevProductivity_RbacAbacPolicy",
            103,
            4,
            1.45,
            87.0,
            "RbacAbacPolicyShardRebalance_least_privilege_acl_Probe_003"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_004",
            "opa_rego_eval_lockcontention",
            "O_N_SQRT_N_RBACABACPOLICY",
            "RealTimeAds_RbacAbacPolicy",
            145,
            5,
            1.6,
            81.1,
            "RbacAbacPolicyLockContention_opa_rego_eval_Probe_004"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_005",
            "audit_tamper_hash_invariantaudit",
            "O_N_2_QUAD_RBACABACPOLICY",
            "DistributedKV_RbacAbacPolicy",
            215,
            1,
            1.75,
            72.4,
            "RbacAbacPolicyInvariantAudit_audit_tamper_hash_Probe_005"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_006",
            "tenant_claim_check_failoverdrill",
            "O_1_CONST_RBACABACPOLICY",
            "CloudInfra_RbacAbacPolicy",
            45,
            2,
            1.9,
            91.0,
            "RbacAbacPolicyFailoverDrill_tenant_claim_check_Probe_006"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_007",
            "idor_object_guard_productiontrace",
            "O_LOG_N_RBACABACPOLICY",
            "HyperScaleDB_RbacAbacPolicy",
            63,
            3,
            2.05,
            96.0,
            "RbacAbacPolicyProductionTrace_idor_object_guard_Probe_007"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_008",
            "least_privilege_acl_baseline",
            "O_N_LINEAR_RBACABACPOLICY",
            "DevProductivity_RbacAbacPolicy",
            95,
            4,
            2.2,
            93.1,
            "RbacAbacPolicyBaseline_least_privilege_acl_Probe_008"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_009",
            "opa_rego_eval_streamingload",
            "O_N_LOG_N_RBACABACPOLICY",
            "RealTimeAds_RbacAbacPolicy",
            133,
            5,
            1.0,
            88.4,
            "RbacAbacPolicyStreamingLoad_opa_rego_eval_Probe_009"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_010",
            "audit_tamper_hash_scaleout",
            "O_N_SQRT_N_RBACABACPOLICY",
            "DistributedKV_RbacAbacPolicy",
            175,
            1,
            1.15,
            82.5,
            "RbacAbacPolicyScaleOut_audit_tamper_hash_Probe_010"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_011",
            "tenant_claim_check_latencybudget",
            "O_N_2_QUAD_RBACABACPOLICY",
            "CloudInfra_RbacAbacPolicy",
            245,
            2,
            1.3,
            73.8,
            "RbacAbacPolicyLatencyBudget_tenant_claim_check_Probe_011"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_012",
            "idor_object_guard_memoryceiling",
            "O_1_CONST_RBACABACPOLICY",
            "HyperScaleDB_RbacAbacPolicy",
            75,
            3,
            1.45,
            92.4,
            "RbacAbacPolicyMemoryCeiling_idor_object_guard_Probe_012"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_013",
            "least_privilege_acl_regressioncheck",
            "O_LOG_N_RBACABACPOLICY",
            "DevProductivity_RbacAbacPolicy",
            93,
            4,
            1.6,
            89.4,
            "RbacAbacPolicyRegressionCheck_least_privilege_acl_Probe_013"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_014",
            "opa_rego_eval_zerodowntime",
            "O_N_LINEAR_RBACABACPOLICY",
            "RealTimeAds_RbacAbacPolicy",
            125,
            5,
            1.75,
            94.5,
            "RbacAbacPolicyZeroDowntime_opa_rego_eval_Probe_014"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_015",
            "audit_tamper_hash_staffreview",
            "O_N_LOG_N_RBACABACPOLICY",
            "DistributedKV_RbacAbacPolicy",
            163,
            1,
            1.9,
            89.8,
            "RbacAbacPolicyStaffReview_audit_tamper_hash_Probe_015"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_016",
            "tenant_claim_check_edgeboundary",
            "O_N_SQRT_N_RBACABACPOLICY",
            "CloudInfra_RbacAbacPolicy",
            205,
            2,
            2.05,
            83.9,
            "RbacAbacPolicyEdgeBoundary_tenant_claim_check_Probe_016"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_017",
            "idor_object_guard_faultrecovery",
            "O_N_2_QUAD_RBACABACPOLICY",
            "HyperScaleDB_RbacAbacPolicy",
            190,
            3,
            2.2,
            75.2,
            "RbacAbacPolicyFaultRecovery_idor_object_guard_Probe_017"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_018",
            "least_privilege_acl_shardrebalance",
            "O_1_CONST_RBACABACPOLICY",
            "DevProductivity_RbacAbacPolicy",
            20,
            4,
            1.0,
            93.8,
            "RbacAbacPolicyShardRebalance_least_privilege_acl_Probe_018"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_019",
            "opa_rego_eval_lockcontention",
            "O_LOG_N_RBACABACPOLICY",
            "RealTimeAds_RbacAbacPolicy",
            38,
            5,
            1.15,
            90.8,
            "RbacAbacPolicyLockContention_opa_rego_eval_Probe_019"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_020",
            "audit_tamper_hash_invariantaudit",
            "O_N_LINEAR_RBACABACPOLICY",
            "DistributedKV_RbacAbacPolicy",
            70,
            1,
            1.3,
            86.1,
            "RbacAbacPolicyInvariantAudit_audit_tamper_hash_Probe_020"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_021",
            "tenant_claim_check_failoverdrill",
            "O_N_LOG_N_RBACABACPOLICY",
            "CloudInfra_RbacAbacPolicy",
            108,
            2,
            1.45,
            91.2,
            "RbacAbacPolicyFailoverDrill_tenant_claim_check_Probe_021"
        ));
        return batch;
    }

    private static List<RbacAbacPolicyScenarioSpec> loadPhaseTwoEntries() {
        List<RbacAbacPolicyScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_022",
            "idor_object_guard_lockcontention",
            "O_N_2_QUAD_RBACABACPOLICY",
            "FinTechLedger_RbacAbacPolicy",
            215,
            3,
            1.6,
            78.0,
            "RbacAbacPolicyLockContention_idor_object_guard_Probe_022"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_023",
            "least_privilege_acl_invariantaudit",
            "O_1_CONST_RBACABACPOLICY",
            "EdgeSecurity_RbacAbacPolicy",
            45,
            4,
            1.75,
            96.0,
            "RbacAbacPolicyInvariantAudit_least_privilege_acl_Probe_023"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_024",
            "opa_rego_eval_failoverdrill",
            "O_LOG_N_RBACABACPOLICY",
            "CorePlatform_RbacAbacPolicy",
            63,
            5,
            1.9,
            93.6,
            "RbacAbacPolicyFailoverDrill_opa_rego_eval_Probe_024"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_025",
            "audit_tamper_hash_productiontrace",
            "O_N_LINEAR_RBACABACPOLICY",
            "AutonomousML_RbacAbacPolicy",
            95,
            1,
            2.05,
            88.9,
            "RbacAbacPolicyProductionTrace_audit_tamper_hash_Probe_025"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_026",
            "tenant_claim_check_baseline",
            "O_N_LOG_N_RBACABACPOLICY",
            "StreamIngest_RbacAbacPolicy",
            133,
            2,
            2.2,
            84.2,
            "RbacAbacPolicyBaseline_tenant_claim_check_Probe_026"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_027",
            "idor_object_guard_streamingload",
            "O_N_SQRT_N_RBACABACPOLICY",
            "FinTechLedger_RbacAbacPolicy",
            175,
            3,
            1.0,
            78.3,
            "RbacAbacPolicyStreamingLoad_idor_object_guard_Probe_027"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_028",
            "least_privilege_acl_scaleout",
            "O_N_2_QUAD_RBACABACPOLICY",
            "EdgeSecurity_RbacAbacPolicy",
            245,
            4,
            1.15,
            79.4,
            "RbacAbacPolicyScaleOut_least_privilege_acl_Probe_028"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_029",
            "opa_rego_eval_latencybudget",
            "O_1_CONST_RBACABACPOLICY",
            "CorePlatform_RbacAbacPolicy",
            75,
            5,
            1.3,
            96.0,
            "RbacAbacPolicyLatencyBudget_opa_rego_eval_Probe_029"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_030",
            "audit_tamper_hash_memoryceiling",
            "O_LOG_N_RBACABACPOLICY",
            "AutonomousML_RbacAbacPolicy",
            93,
            1,
            1.45,
            95.0,
            "RbacAbacPolicyMemoryCeiling_audit_tamper_hash_Probe_030"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_031",
            "tenant_claim_check_regressioncheck",
            "O_N_LINEAR_RBACABACPOLICY",
            "StreamIngest_RbacAbacPolicy",
            125,
            2,
            1.6,
            90.3,
            "RbacAbacPolicyRegressionCheck_tenant_claim_check_Probe_031"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_032",
            "idor_object_guard_zerodowntime",
            "O_N_LOG_N_RBACABACPOLICY",
            "FinTechLedger_RbacAbacPolicy",
            163,
            3,
            1.75,
            85.6,
            "RbacAbacPolicyZeroDowntime_idor_object_guard_Probe_032"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_033",
            "least_privilege_acl_staffreview",
            "O_N_SQRT_N_RBACABACPOLICY",
            "EdgeSecurity_RbacAbacPolicy",
            205,
            4,
            1.9,
            79.7,
            "RbacAbacPolicyStaffReview_least_privilege_acl_Probe_033"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_034",
            "opa_rego_eval_edgeboundary",
            "O_N_2_QUAD_RBACABACPOLICY",
            "CorePlatform_RbacAbacPolicy",
            190,
            5,
            2.05,
            71.0,
            "RbacAbacPolicyEdgeBoundary_opa_rego_eval_Probe_034"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_035",
            "audit_tamper_hash_faultrecovery",
            "O_1_CONST_RBACABACPOLICY",
            "AutonomousML_RbacAbacPolicy",
            20,
            1,
            2.2,
            96.0,
            "RbacAbacPolicyFaultRecovery_audit_tamper_hash_Probe_035"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_036",
            "tenant_claim_check_shardrebalance",
            "O_LOG_N_RBACABACPOLICY",
            "StreamIngest_RbacAbacPolicy",
            38,
            2,
            1.0,
            96.0,
            "RbacAbacPolicyShardRebalance_tenant_claim_check_Probe_036"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_037",
            "idor_object_guard_lockcontention",
            "O_N_LINEAR_RBACABACPOLICY",
            "FinTechLedger_RbacAbacPolicy",
            70,
            3,
            1.15,
            91.7,
            "RbacAbacPolicyLockContention_idor_object_guard_Probe_037"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_038",
            "least_privilege_acl_invariantaudit",
            "O_N_LOG_N_RBACABACPOLICY",
            "EdgeSecurity_RbacAbacPolicy",
            108,
            4,
            1.3,
            87.0,
            "RbacAbacPolicyInvariantAudit_least_privilege_acl_Probe_038"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_039",
            "opa_rego_eval_failoverdrill",
            "O_N_SQRT_N_RBACABACPOLICY",
            "CorePlatform_RbacAbacPolicy",
            150,
            5,
            1.45,
            81.1,
            "RbacAbacPolicyFailoverDrill_opa_rego_eval_Probe_039"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_040",
            "audit_tamper_hash_productiontrace",
            "O_N_2_QUAD_RBACABACPOLICY",
            "AutonomousML_RbacAbacPolicy",
            220,
            1,
            1.6,
            72.4,
            "RbacAbacPolicyProductionTrace_audit_tamper_hash_Probe_040"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_041",
            "tenant_claim_check_baseline",
            "O_1_CONST_RBACABACPOLICY",
            "StreamIngest_RbacAbacPolicy",
            50,
            2,
            1.75,
            91.0,
            "RbacAbacPolicyBaseline_tenant_claim_check_Probe_041"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_042",
            "idor_object_guard_streamingload",
            "O_LOG_N_RBACABACPOLICY",
            "FinTechLedger_RbacAbacPolicy",
            68,
            3,
            1.9,
            96.0,
            "RbacAbacPolicyStreamingLoad_idor_object_guard_Probe_042"
        ));
        return batch;
    }

    private static List<RbacAbacPolicyScenarioSpec> loadPhaseThreeEntries() {
        List<RbacAbacPolicyScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_043",
            "least_privilege_acl_productiontrace",
            "O_N_LOG_N_RBACABACPOLICY",
            "RealTimeAds_RbacAbacPolicy",
            133,
            4,
            2.05,
            89.8,
            "RbacAbacPolicyProductionTrace_least_privilege_acl_Probe_043"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_044",
            "opa_rego_eval_baseline",
            "O_N_SQRT_N_RBACABACPOLICY",
            "DistributedKV_RbacAbacPolicy",
            175,
            5,
            2.2,
            83.9,
            "RbacAbacPolicyBaseline_opa_rego_eval_Probe_044"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_045",
            "audit_tamper_hash_streamingload",
            "O_N_2_QUAD_RBACABACPOLICY",
            "CloudInfra_RbacAbacPolicy",
            245,
            1,
            1.0,
            75.2,
            "RbacAbacPolicyStreamingLoad_audit_tamper_hash_Probe_045"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_046",
            "tenant_claim_check_scaleout",
            "O_1_CONST_RBACABACPOLICY",
            "HyperScaleDB_RbacAbacPolicy",
            75,
            2,
            1.15,
            93.8,
            "RbacAbacPolicyScaleOut_tenant_claim_check_Probe_046"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_047",
            "idor_object_guard_latencybudget",
            "O_LOG_N_RBACABACPOLICY",
            "DevProductivity_RbacAbacPolicy",
            93,
            3,
            1.3,
            90.8,
            "RbacAbacPolicyLatencyBudget_idor_object_guard_Probe_047"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_048",
            "least_privilege_acl_memoryceiling",
            "O_N_LINEAR_RBACABACPOLICY",
            "RealTimeAds_RbacAbacPolicy",
            125,
            4,
            1.45,
            86.1,
            "RbacAbacPolicyMemoryCeiling_least_privilege_acl_Probe_048"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_049",
            "opa_rego_eval_regressioncheck",
            "O_N_LOG_N_RBACABACPOLICY",
            "DistributedKV_RbacAbacPolicy",
            163,
            5,
            1.6,
            91.2,
            "RbacAbacPolicyRegressionCheck_opa_rego_eval_Probe_049"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_050",
            "audit_tamper_hash_zerodowntime",
            "O_N_SQRT_N_RBACABACPOLICY",
            "CloudInfra_RbacAbacPolicy",
            205,
            1,
            1.75,
            85.3,
            "RbacAbacPolicyZeroDowntime_audit_tamper_hash_Probe_050"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_051",
            "tenant_claim_check_staffreview",
            "O_N_2_QUAD_RBACABACPOLICY",
            "HyperScaleDB_RbacAbacPolicy",
            190,
            2,
            1.9,
            76.6,
            "RbacAbacPolicyStaffReview_tenant_claim_check_Probe_051"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_052",
            "idor_object_guard_edgeboundary",
            "O_1_CONST_RBACABACPOLICY",
            "DevProductivity_RbacAbacPolicy",
            20,
            3,
            2.05,
            95.2,
            "RbacAbacPolicyEdgeBoundary_idor_object_guard_Probe_052"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_053",
            "least_privilege_acl_faultrecovery",
            "O_LOG_N_RBACABACPOLICY",
            "RealTimeAds_RbacAbacPolicy",
            38,
            4,
            2.2,
            92.2,
            "RbacAbacPolicyFaultRecovery_least_privilege_acl_Probe_053"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_054",
            "opa_rego_eval_shardrebalance",
            "O_N_LINEAR_RBACABACPOLICY",
            "DistributedKV_RbacAbacPolicy",
            70,
            5,
            1.0,
            87.5,
            "RbacAbacPolicyShardRebalance_opa_rego_eval_Probe_054"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_055",
            "audit_tamper_hash_lockcontention",
            "O_N_LOG_N_RBACABACPOLICY",
            "CloudInfra_RbacAbacPolicy",
            108,
            1,
            1.15,
            82.8,
            "RbacAbacPolicyLockContention_audit_tamper_hash_Probe_055"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_056",
            "tenant_claim_check_invariantaudit",
            "O_N_SQRT_N_RBACABACPOLICY",
            "HyperScaleDB_RbacAbacPolicy",
            150,
            2,
            1.3,
            86.7,
            "RbacAbacPolicyInvariantAudit_tenant_claim_check_Probe_056"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_057",
            "idor_object_guard_failoverdrill",
            "O_N_2_QUAD_RBACABACPOLICY",
            "DevProductivity_RbacAbacPolicy",
            220,
            3,
            1.45,
            78.0,
            "RbacAbacPolicyFailoverDrill_idor_object_guard_Probe_057"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_058",
            "least_privilege_acl_productiontrace",
            "O_1_CONST_RBACABACPOLICY",
            "RealTimeAds_RbacAbacPolicy",
            50,
            4,
            1.6,
            96.0,
            "RbacAbacPolicyProductionTrace_least_privilege_acl_Probe_058"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_059",
            "opa_rego_eval_baseline",
            "O_LOG_N_RBACABACPOLICY",
            "DistributedKV_RbacAbacPolicy",
            68,
            5,
            1.75,
            93.6,
            "RbacAbacPolicyBaseline_opa_rego_eval_Probe_059"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_060",
            "audit_tamper_hash_streamingload",
            "O_N_LINEAR_RBACABACPOLICY",
            "CloudInfra_RbacAbacPolicy",
            100,
            1,
            1.9,
            88.9,
            "RbacAbacPolicyStreamingLoad_audit_tamper_hash_Probe_060"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_061",
            "tenant_claim_check_scaleout",
            "O_N_LOG_N_RBACABACPOLICY",
            "HyperScaleDB_RbacAbacPolicy",
            138,
            2,
            2.05,
            84.2,
            "RbacAbacPolicyScaleOut_tenant_claim_check_Probe_061"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_062",
            "idor_object_guard_latencybudget",
            "O_N_SQRT_N_RBACABACPOLICY",
            "DevProductivity_RbacAbacPolicy",
            180,
            3,
            2.2,
            78.3,
            "RbacAbacPolicyLatencyBudget_idor_object_guard_Probe_062"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_063",
            "least_privilege_acl_memoryceiling",
            "O_N_2_QUAD_RBACABACPOLICY",
            "RealTimeAds_RbacAbacPolicy",
            250,
            4,
            1.0,
            79.4,
            "RbacAbacPolicyMemoryCeiling_least_privilege_acl_Probe_063"
        ));
        return batch;
    }

    private static List<RbacAbacPolicyScenarioSpec> loadPhaseFourEntries() {
        List<RbacAbacPolicyScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_064",
            "opa_rego_eval_scaleout",
            "O_LOG_N_RBACABACPOLICY",
            "AutonomousML_RbacAbacPolicy",
            93,
            5,
            1.15,
            96.0,
            "RbacAbacPolicyScaleOut_opa_rego_eval_Probe_064"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_065",
            "audit_tamper_hash_latencybudget",
            "O_N_LINEAR_RBACABACPOLICY",
            "StreamIngest_RbacAbacPolicy",
            125,
            1,
            1.3,
            91.7,
            "RbacAbacPolicyLatencyBudget_audit_tamper_hash_Probe_065"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_066",
            "tenant_claim_check_memoryceiling",
            "O_N_LOG_N_RBACABACPOLICY",
            "FinTechLedger_RbacAbacPolicy",
            163,
            2,
            1.45,
            87.0,
            "RbacAbacPolicyMemoryCeiling_tenant_claim_check_Probe_066"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_067",
            "idor_object_guard_regressioncheck",
            "O_N_SQRT_N_RBACABACPOLICY",
            "EdgeSecurity_RbacAbacPolicy",
            205,
            3,
            1.6,
            81.1,
            "RbacAbacPolicyRegressionCheck_idor_object_guard_Probe_067"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_068",
            "least_privilege_acl_zerodowntime",
            "O_N_2_QUAD_RBACABACPOLICY",
            "CorePlatform_RbacAbacPolicy",
            190,
            4,
            1.75,
            72.4,
            "RbacAbacPolicyZeroDowntime_least_privilege_acl_Probe_068"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_069",
            "opa_rego_eval_staffreview",
            "O_1_CONST_RBACABACPOLICY",
            "AutonomousML_RbacAbacPolicy",
            20,
            5,
            1.9,
            91.0,
            "RbacAbacPolicyStaffReview_opa_rego_eval_Probe_069"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_070",
            "audit_tamper_hash_edgeboundary",
            "O_LOG_N_RBACABACPOLICY",
            "StreamIngest_RbacAbacPolicy",
            38,
            1,
            2.05,
            96.0,
            "RbacAbacPolicyEdgeBoundary_audit_tamper_hash_Probe_070"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_071",
            "tenant_claim_check_faultrecovery",
            "O_N_LINEAR_RBACABACPOLICY",
            "FinTechLedger_RbacAbacPolicy",
            70,
            2,
            2.2,
            93.1,
            "RbacAbacPolicyFaultRecovery_tenant_claim_check_Probe_071"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_072",
            "idor_object_guard_shardrebalance",
            "O_N_LOG_N_RBACABACPOLICY",
            "EdgeSecurity_RbacAbacPolicy",
            108,
            3,
            1.0,
            88.4,
            "RbacAbacPolicyShardRebalance_idor_object_guard_Probe_072"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_073",
            "least_privilege_acl_lockcontention",
            "O_N_SQRT_N_RBACABACPOLICY",
            "CorePlatform_RbacAbacPolicy",
            150,
            4,
            1.15,
            82.5,
            "RbacAbacPolicyLockContention_least_privilege_acl_Probe_073"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_074",
            "opa_rego_eval_invariantaudit",
            "O_N_2_QUAD_RBACABACPOLICY",
            "AutonomousML_RbacAbacPolicy",
            220,
            5,
            1.3,
            73.8,
            "RbacAbacPolicyInvariantAudit_opa_rego_eval_Probe_074"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_075",
            "audit_tamper_hash_failoverdrill",
            "O_1_CONST_RBACABACPOLICY",
            "StreamIngest_RbacAbacPolicy",
            50,
            1,
            1.45,
            92.4,
            "RbacAbacPolicyFailoverDrill_audit_tamper_hash_Probe_075"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_076",
            "tenant_claim_check_productiontrace",
            "O_LOG_N_RBACABACPOLICY",
            "FinTechLedger_RbacAbacPolicy",
            68,
            2,
            1.6,
            89.4,
            "RbacAbacPolicyProductionTrace_tenant_claim_check_Probe_076"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_077",
            "idor_object_guard_baseline",
            "O_N_LINEAR_RBACABACPOLICY",
            "EdgeSecurity_RbacAbacPolicy",
            100,
            3,
            1.75,
            94.5,
            "RbacAbacPolicyBaseline_idor_object_guard_Probe_077"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_078",
            "least_privilege_acl_streamingload",
            "O_N_LOG_N_RBACABACPOLICY",
            "CorePlatform_RbacAbacPolicy",
            138,
            4,
            1.9,
            89.8,
            "RbacAbacPolicyStreamingLoad_least_privilege_acl_Probe_078"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_079",
            "opa_rego_eval_scaleout",
            "O_N_SQRT_N_RBACABACPOLICY",
            "AutonomousML_RbacAbacPolicy",
            180,
            5,
            2.05,
            83.9,
            "RbacAbacPolicyScaleOut_opa_rego_eval_Probe_079"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_080",
            "audit_tamper_hash_latencybudget",
            "O_N_2_QUAD_RBACABACPOLICY",
            "StreamIngest_RbacAbacPolicy",
            250,
            1,
            2.2,
            75.2,
            "RbacAbacPolicyLatencyBudget_audit_tamper_hash_Probe_080"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_081",
            "tenant_claim_check_memoryceiling",
            "O_1_CONST_RBACABACPOLICY",
            "FinTechLedger_RbacAbacPolicy",
            80,
            2,
            1.0,
            93.8,
            "RbacAbacPolicyMemoryCeiling_tenant_claim_check_Probe_081"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_082",
            "idor_object_guard_regressioncheck",
            "O_LOG_N_RBACABACPOLICY",
            "EdgeSecurity_RbacAbacPolicy",
            98,
            3,
            1.15,
            90.8,
            "RbacAbacPolicyRegressionCheck_idor_object_guard_Probe_082"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_083",
            "least_privilege_acl_zerodowntime",
            "O_N_LINEAR_RBACABACPOLICY",
            "CorePlatform_RbacAbacPolicy",
            130,
            4,
            1.3,
            86.1,
            "RbacAbacPolicyZeroDowntime_least_privilege_acl_Probe_083"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_084",
            "opa_rego_eval_staffreview",
            "O_N_LOG_N_RBACABACPOLICY",
            "AutonomousML_RbacAbacPolicy",
            168,
            5,
            1.45,
            91.2,
            "RbacAbacPolicyStaffReview_opa_rego_eval_Probe_084"
        ));
        return batch;
    }

    private static List<RbacAbacPolicyScenarioSpec> loadPhaseFiveEntries() {
        List<RbacAbacPolicyScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_085",
            "audit_tamper_hash_regressioncheck",
            "O_N_2_QUAD_RBACABACPOLICY",
            "HyperScaleDB_RbacAbacPolicy",
            190,
            1,
            1.6,
            78.0,
            "RbacAbacPolicyRegressionCheck_audit_tamper_hash_Probe_085"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_086",
            "tenant_claim_check_zerodowntime",
            "O_1_CONST_RBACABACPOLICY",
            "DevProductivity_RbacAbacPolicy",
            20,
            2,
            1.75,
            96.0,
            "RbacAbacPolicyZeroDowntime_tenant_claim_check_Probe_086"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_087",
            "idor_object_guard_staffreview",
            "O_LOG_N_RBACABACPOLICY",
            "RealTimeAds_RbacAbacPolicy",
            38,
            3,
            1.9,
            93.6,
            "RbacAbacPolicyStaffReview_idor_object_guard_Probe_087"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_088",
            "least_privilege_acl_edgeboundary",
            "O_N_LINEAR_RBACABACPOLICY",
            "DistributedKV_RbacAbacPolicy",
            70,
            4,
            2.05,
            88.9,
            "RbacAbacPolicyEdgeBoundary_least_privilege_acl_Probe_088"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_089",
            "opa_rego_eval_faultrecovery",
            "O_N_LOG_N_RBACABACPOLICY",
            "CloudInfra_RbacAbacPolicy",
            108,
            5,
            2.2,
            84.2,
            "RbacAbacPolicyFaultRecovery_opa_rego_eval_Probe_089"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_090",
            "audit_tamper_hash_shardrebalance",
            "O_N_SQRT_N_RBACABACPOLICY",
            "HyperScaleDB_RbacAbacPolicy",
            150,
            1,
            1.0,
            78.3,
            "RbacAbacPolicyShardRebalance_audit_tamper_hash_Probe_090"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_091",
            "tenant_claim_check_lockcontention",
            "O_N_2_QUAD_RBACABACPOLICY",
            "DevProductivity_RbacAbacPolicy",
            220,
            2,
            1.15,
            79.4,
            "RbacAbacPolicyLockContention_tenant_claim_check_Probe_091"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_092",
            "idor_object_guard_invariantaudit",
            "O_1_CONST_RBACABACPOLICY",
            "RealTimeAds_RbacAbacPolicy",
            50,
            3,
            1.3,
            96.0,
            "RbacAbacPolicyInvariantAudit_idor_object_guard_Probe_092"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_093",
            "least_privilege_acl_failoverdrill",
            "O_LOG_N_RBACABACPOLICY",
            "DistributedKV_RbacAbacPolicy",
            68,
            4,
            1.45,
            95.0,
            "RbacAbacPolicyFailoverDrill_least_privilege_acl_Probe_093"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_094",
            "opa_rego_eval_productiontrace",
            "O_N_LINEAR_RBACABACPOLICY",
            "CloudInfra_RbacAbacPolicy",
            100,
            5,
            1.6,
            90.3,
            "RbacAbacPolicyProductionTrace_opa_rego_eval_Probe_094"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_095",
            "audit_tamper_hash_baseline",
            "O_N_LOG_N_RBACABACPOLICY",
            "HyperScaleDB_RbacAbacPolicy",
            138,
            1,
            1.75,
            85.6,
            "RbacAbacPolicyBaseline_audit_tamper_hash_Probe_095"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_096",
            "tenant_claim_check_streamingload",
            "O_N_SQRT_N_RBACABACPOLICY",
            "DevProductivity_RbacAbacPolicy",
            180,
            2,
            1.9,
            79.7,
            "RbacAbacPolicyStreamingLoad_tenant_claim_check_Probe_096"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_097",
            "idor_object_guard_scaleout",
            "O_N_2_QUAD_RBACABACPOLICY",
            "RealTimeAds_RbacAbacPolicy",
            250,
            3,
            2.05,
            71.0,
            "RbacAbacPolicyScaleOut_idor_object_guard_Probe_097"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_098",
            "least_privilege_acl_latencybudget",
            "O_1_CONST_RBACABACPOLICY",
            "DistributedKV_RbacAbacPolicy",
            80,
            4,
            2.2,
            96.0,
            "RbacAbacPolicyLatencyBudget_least_privilege_acl_Probe_098"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_099",
            "opa_rego_eval_memoryceiling",
            "O_LOG_N_RBACABACPOLICY",
            "CloudInfra_RbacAbacPolicy",
            98,
            5,
            1.0,
            96.0,
            "RbacAbacPolicyMemoryCeiling_opa_rego_eval_Probe_099"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_100",
            "audit_tamper_hash_regressioncheck",
            "O_N_LINEAR_RBACABACPOLICY",
            "HyperScaleDB_RbacAbacPolicy",
            130,
            1,
            1.15,
            91.7,
            "RbacAbacPolicyRegressionCheck_audit_tamper_hash_Probe_100"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_tenant_claim_check_101",
            "tenant_claim_check_zerodowntime",
            "O_N_LOG_N_RBACABACPOLICY",
            "DevProductivity_RbacAbacPolicy",
            168,
            2,
            1.3,
            87.0,
            "RbacAbacPolicyZeroDowntime_tenant_claim_check_Probe_101"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_idor_object_guard_102",
            "idor_object_guard_staffreview",
            "O_N_SQRT_N_RBACABACPOLICY",
            "RealTimeAds_RbacAbacPolicy",
            125,
            3,
            1.45,
            81.1,
            "RbacAbacPolicyStaffReview_idor_object_guard_Probe_102"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_least_privilege_acl_103",
            "least_privilege_acl_edgeboundary",
            "O_N_2_QUAD_RBACABACPOLICY",
            "DistributedKV_RbacAbacPolicy",
            195,
            4,
            1.6,
            72.4,
            "RbacAbacPolicyEdgeBoundary_least_privilege_acl_Probe_103"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_opa_rego_eval_104",
            "opa_rego_eval_faultrecovery",
            "O_1_CONST_RBACABACPOLICY",
            "CloudInfra_RbacAbacPolicy",
            25,
            5,
            1.75,
            91.0,
            "RbacAbacPolicyFaultRecovery_opa_rego_eval_Probe_104"
        ));
        batch.add(new RbacAbacPolicyScenarioSpec(
            "rbac_abac_policy_audit_tamper_hash_105",
            "audit_tamper_hash_shardrebalance",
            "O_LOG_N_RBACABACPOLICY",
            "HyperScaleDB_RbacAbacPolicy",
            43,
            1,
            1.9,
            96.0,
            "RbacAbacPolicyShardRebalance_audit_tamper_hash_Probe_105"
        ));
        return batch;
    }

    public double computeRbacAbacPolicyTenantClaimCheckMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for RbacAbacPolicy.tenant_claim_check");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeRbacAbacPolicyIdorObjectGuardMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for RbacAbacPolicy.idor_object_guard");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeRbacAbacPolicyLeastPrivilegeAclMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for RbacAbacPolicy.least_privilege_acl");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeRbacAbacPolicyOpaRegoEvalMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for RbacAbacPolicy.opa_rego_eval");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeRbacAbacPolicyAuditTamperHashMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for RbacAbacPolicy.audit_tamper_hash");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
