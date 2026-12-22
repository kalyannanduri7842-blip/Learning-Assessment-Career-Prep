package com.skillforge.curriculum.appsec;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class Oauth2PkceFlowCurriculumModule {

    public record Oauth2PkceFlowScenarioSpec(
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

    public record Oauth2PkceFlowEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<Oauth2PkceFlowScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, Oauth2PkceFlowScenarioSpec> registryIndex = new LinkedHashMap<>();

    public Oauth2PkceFlowCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<Oauth2PkceFlowScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public Oauth2PkceFlowEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<Oauth2PkceFlowScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new Oauth2PkceFlowEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<Oauth2PkceFlowScenarioSpec> loadPhaseOneEntries() {
        List<Oauth2PkceFlowScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_001",
            "code_verifier_s256_edgeboundary",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "CloudInfra_Oauth2PkceFlow",
            33,
            2,
            1.15,
            96.0,
            "Oauth2PkceFlowEdgeBoundary_code_verifier_s256_Probe_001"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_002",
            "state_nonce_csrf_faultrecovery",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "HyperScaleDB_Oauth2PkceFlow",
            65,
            3,
            1.3,
            91.7,
            "Oauth2PkceFlowFaultRecovery_state_nonce_csrf_Probe_002"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_003",
            "refresh_rotation_shardrebalance",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "DevProductivity_Oauth2PkceFlow",
            103,
            4,
            1.45,
            87.0,
            "Oauth2PkceFlowShardRebalance_refresh_rotation_Probe_003"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_004",
            "token_binding_dpop_lockcontention",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "RealTimeAds_Oauth2PkceFlow",
            145,
            5,
            1.6,
            81.1,
            "Oauth2PkceFlowLockContention_token_binding_dpop_Probe_004"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_005",
            "jwks_kid_pin_invariantaudit",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "DistributedKV_Oauth2PkceFlow",
            215,
            1,
            1.75,
            72.4,
            "Oauth2PkceFlowInvariantAudit_jwks_kid_pin_Probe_005"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_006",
            "code_verifier_s256_failoverdrill",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "CloudInfra_Oauth2PkceFlow",
            45,
            2,
            1.9,
            91.0,
            "Oauth2PkceFlowFailoverDrill_code_verifier_s256_Probe_006"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_007",
            "state_nonce_csrf_productiontrace",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "HyperScaleDB_Oauth2PkceFlow",
            63,
            3,
            2.05,
            96.0,
            "Oauth2PkceFlowProductionTrace_state_nonce_csrf_Probe_007"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_008",
            "refresh_rotation_baseline",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "DevProductivity_Oauth2PkceFlow",
            95,
            4,
            2.2,
            93.1,
            "Oauth2PkceFlowBaseline_refresh_rotation_Probe_008"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_009",
            "token_binding_dpop_streamingload",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "RealTimeAds_Oauth2PkceFlow",
            133,
            5,
            1.0,
            88.4,
            "Oauth2PkceFlowStreamingLoad_token_binding_dpop_Probe_009"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_010",
            "jwks_kid_pin_scaleout",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "DistributedKV_Oauth2PkceFlow",
            175,
            1,
            1.15,
            82.5,
            "Oauth2PkceFlowScaleOut_jwks_kid_pin_Probe_010"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_011",
            "code_verifier_s256_latencybudget",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "CloudInfra_Oauth2PkceFlow",
            245,
            2,
            1.3,
            73.8,
            "Oauth2PkceFlowLatencyBudget_code_verifier_s256_Probe_011"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_012",
            "state_nonce_csrf_memoryceiling",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "HyperScaleDB_Oauth2PkceFlow",
            75,
            3,
            1.45,
            92.4,
            "Oauth2PkceFlowMemoryCeiling_state_nonce_csrf_Probe_012"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_013",
            "refresh_rotation_regressioncheck",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "DevProductivity_Oauth2PkceFlow",
            93,
            4,
            1.6,
            89.4,
            "Oauth2PkceFlowRegressionCheck_refresh_rotation_Probe_013"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_014",
            "token_binding_dpop_zerodowntime",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "RealTimeAds_Oauth2PkceFlow",
            125,
            5,
            1.75,
            94.5,
            "Oauth2PkceFlowZeroDowntime_token_binding_dpop_Probe_014"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_015",
            "jwks_kid_pin_staffreview",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "DistributedKV_Oauth2PkceFlow",
            163,
            1,
            1.9,
            89.8,
            "Oauth2PkceFlowStaffReview_jwks_kid_pin_Probe_015"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_016",
            "code_verifier_s256_edgeboundary",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "CloudInfra_Oauth2PkceFlow",
            205,
            2,
            2.05,
            83.9,
            "Oauth2PkceFlowEdgeBoundary_code_verifier_s256_Probe_016"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_017",
            "state_nonce_csrf_faultrecovery",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "HyperScaleDB_Oauth2PkceFlow",
            190,
            3,
            2.2,
            75.2,
            "Oauth2PkceFlowFaultRecovery_state_nonce_csrf_Probe_017"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_018",
            "refresh_rotation_shardrebalance",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "DevProductivity_Oauth2PkceFlow",
            20,
            4,
            1.0,
            93.8,
            "Oauth2PkceFlowShardRebalance_refresh_rotation_Probe_018"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_019",
            "token_binding_dpop_lockcontention",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "RealTimeAds_Oauth2PkceFlow",
            38,
            5,
            1.15,
            90.8,
            "Oauth2PkceFlowLockContention_token_binding_dpop_Probe_019"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_020",
            "jwks_kid_pin_invariantaudit",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "DistributedKV_Oauth2PkceFlow",
            70,
            1,
            1.3,
            86.1,
            "Oauth2PkceFlowInvariantAudit_jwks_kid_pin_Probe_020"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_021",
            "code_verifier_s256_failoverdrill",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "CloudInfra_Oauth2PkceFlow",
            108,
            2,
            1.45,
            91.2,
            "Oauth2PkceFlowFailoverDrill_code_verifier_s256_Probe_021"
        ));
        return batch;
    }

    private static List<Oauth2PkceFlowScenarioSpec> loadPhaseTwoEntries() {
        List<Oauth2PkceFlowScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_022",
            "state_nonce_csrf_lockcontention",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "FinTechLedger_Oauth2PkceFlow",
            215,
            3,
            1.6,
            78.0,
            "Oauth2PkceFlowLockContention_state_nonce_csrf_Probe_022"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_023",
            "refresh_rotation_invariantaudit",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "EdgeSecurity_Oauth2PkceFlow",
            45,
            4,
            1.75,
            96.0,
            "Oauth2PkceFlowInvariantAudit_refresh_rotation_Probe_023"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_024",
            "token_binding_dpop_failoverdrill",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "CorePlatform_Oauth2PkceFlow",
            63,
            5,
            1.9,
            93.6,
            "Oauth2PkceFlowFailoverDrill_token_binding_dpop_Probe_024"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_025",
            "jwks_kid_pin_productiontrace",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "AutonomousML_Oauth2PkceFlow",
            95,
            1,
            2.05,
            88.9,
            "Oauth2PkceFlowProductionTrace_jwks_kid_pin_Probe_025"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_026",
            "code_verifier_s256_baseline",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "StreamIngest_Oauth2PkceFlow",
            133,
            2,
            2.2,
            84.2,
            "Oauth2PkceFlowBaseline_code_verifier_s256_Probe_026"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_027",
            "state_nonce_csrf_streamingload",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "FinTechLedger_Oauth2PkceFlow",
            175,
            3,
            1.0,
            78.3,
            "Oauth2PkceFlowStreamingLoad_state_nonce_csrf_Probe_027"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_028",
            "refresh_rotation_scaleout",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "EdgeSecurity_Oauth2PkceFlow",
            245,
            4,
            1.15,
            79.4,
            "Oauth2PkceFlowScaleOut_refresh_rotation_Probe_028"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_029",
            "token_binding_dpop_latencybudget",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "CorePlatform_Oauth2PkceFlow",
            75,
            5,
            1.3,
            96.0,
            "Oauth2PkceFlowLatencyBudget_token_binding_dpop_Probe_029"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_030",
            "jwks_kid_pin_memoryceiling",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "AutonomousML_Oauth2PkceFlow",
            93,
            1,
            1.45,
            95.0,
            "Oauth2PkceFlowMemoryCeiling_jwks_kid_pin_Probe_030"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_031",
            "code_verifier_s256_regressioncheck",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "StreamIngest_Oauth2PkceFlow",
            125,
            2,
            1.6,
            90.3,
            "Oauth2PkceFlowRegressionCheck_code_verifier_s256_Probe_031"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_032",
            "state_nonce_csrf_zerodowntime",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "FinTechLedger_Oauth2PkceFlow",
            163,
            3,
            1.75,
            85.6,
            "Oauth2PkceFlowZeroDowntime_state_nonce_csrf_Probe_032"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_033",
            "refresh_rotation_staffreview",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "EdgeSecurity_Oauth2PkceFlow",
            205,
            4,
            1.9,
            79.7,
            "Oauth2PkceFlowStaffReview_refresh_rotation_Probe_033"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_034",
            "token_binding_dpop_edgeboundary",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "CorePlatform_Oauth2PkceFlow",
            190,
            5,
            2.05,
            71.0,
            "Oauth2PkceFlowEdgeBoundary_token_binding_dpop_Probe_034"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_035",
            "jwks_kid_pin_faultrecovery",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "AutonomousML_Oauth2PkceFlow",
            20,
            1,
            2.2,
            96.0,
            "Oauth2PkceFlowFaultRecovery_jwks_kid_pin_Probe_035"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_036",
            "code_verifier_s256_shardrebalance",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "StreamIngest_Oauth2PkceFlow",
            38,
            2,
            1.0,
            96.0,
            "Oauth2PkceFlowShardRebalance_code_verifier_s256_Probe_036"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_037",
            "state_nonce_csrf_lockcontention",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "FinTechLedger_Oauth2PkceFlow",
            70,
            3,
            1.15,
            91.7,
            "Oauth2PkceFlowLockContention_state_nonce_csrf_Probe_037"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_038",
            "refresh_rotation_invariantaudit",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "EdgeSecurity_Oauth2PkceFlow",
            108,
            4,
            1.3,
            87.0,
            "Oauth2PkceFlowInvariantAudit_refresh_rotation_Probe_038"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_039",
            "token_binding_dpop_failoverdrill",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "CorePlatform_Oauth2PkceFlow",
            150,
            5,
            1.45,
            81.1,
            "Oauth2PkceFlowFailoverDrill_token_binding_dpop_Probe_039"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_040",
            "jwks_kid_pin_productiontrace",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "AutonomousML_Oauth2PkceFlow",
            220,
            1,
            1.6,
            72.4,
            "Oauth2PkceFlowProductionTrace_jwks_kid_pin_Probe_040"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_041",
            "code_verifier_s256_baseline",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "StreamIngest_Oauth2PkceFlow",
            50,
            2,
            1.75,
            91.0,
            "Oauth2PkceFlowBaseline_code_verifier_s256_Probe_041"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_042",
            "state_nonce_csrf_streamingload",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "FinTechLedger_Oauth2PkceFlow",
            68,
            3,
            1.9,
            96.0,
            "Oauth2PkceFlowStreamingLoad_state_nonce_csrf_Probe_042"
        ));
        return batch;
    }

    private static List<Oauth2PkceFlowScenarioSpec> loadPhaseThreeEntries() {
        List<Oauth2PkceFlowScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_043",
            "refresh_rotation_productiontrace",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "RealTimeAds_Oauth2PkceFlow",
            133,
            4,
            2.05,
            89.8,
            "Oauth2PkceFlowProductionTrace_refresh_rotation_Probe_043"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_044",
            "token_binding_dpop_baseline",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "DistributedKV_Oauth2PkceFlow",
            175,
            5,
            2.2,
            83.9,
            "Oauth2PkceFlowBaseline_token_binding_dpop_Probe_044"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_045",
            "jwks_kid_pin_streamingload",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "CloudInfra_Oauth2PkceFlow",
            245,
            1,
            1.0,
            75.2,
            "Oauth2PkceFlowStreamingLoad_jwks_kid_pin_Probe_045"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_046",
            "code_verifier_s256_scaleout",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "HyperScaleDB_Oauth2PkceFlow",
            75,
            2,
            1.15,
            93.8,
            "Oauth2PkceFlowScaleOut_code_verifier_s256_Probe_046"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_047",
            "state_nonce_csrf_latencybudget",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "DevProductivity_Oauth2PkceFlow",
            93,
            3,
            1.3,
            90.8,
            "Oauth2PkceFlowLatencyBudget_state_nonce_csrf_Probe_047"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_048",
            "refresh_rotation_memoryceiling",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "RealTimeAds_Oauth2PkceFlow",
            125,
            4,
            1.45,
            86.1,
            "Oauth2PkceFlowMemoryCeiling_refresh_rotation_Probe_048"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_049",
            "token_binding_dpop_regressioncheck",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "DistributedKV_Oauth2PkceFlow",
            163,
            5,
            1.6,
            91.2,
            "Oauth2PkceFlowRegressionCheck_token_binding_dpop_Probe_049"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_050",
            "jwks_kid_pin_zerodowntime",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "CloudInfra_Oauth2PkceFlow",
            205,
            1,
            1.75,
            85.3,
            "Oauth2PkceFlowZeroDowntime_jwks_kid_pin_Probe_050"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_051",
            "code_verifier_s256_staffreview",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "HyperScaleDB_Oauth2PkceFlow",
            190,
            2,
            1.9,
            76.6,
            "Oauth2PkceFlowStaffReview_code_verifier_s256_Probe_051"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_052",
            "state_nonce_csrf_edgeboundary",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "DevProductivity_Oauth2PkceFlow",
            20,
            3,
            2.05,
            95.2,
            "Oauth2PkceFlowEdgeBoundary_state_nonce_csrf_Probe_052"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_053",
            "refresh_rotation_faultrecovery",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "RealTimeAds_Oauth2PkceFlow",
            38,
            4,
            2.2,
            92.2,
            "Oauth2PkceFlowFaultRecovery_refresh_rotation_Probe_053"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_054",
            "token_binding_dpop_shardrebalance",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "DistributedKV_Oauth2PkceFlow",
            70,
            5,
            1.0,
            87.5,
            "Oauth2PkceFlowShardRebalance_token_binding_dpop_Probe_054"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_055",
            "jwks_kid_pin_lockcontention",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "CloudInfra_Oauth2PkceFlow",
            108,
            1,
            1.15,
            82.8,
            "Oauth2PkceFlowLockContention_jwks_kid_pin_Probe_055"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_056",
            "code_verifier_s256_invariantaudit",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "HyperScaleDB_Oauth2PkceFlow",
            150,
            2,
            1.3,
            86.7,
            "Oauth2PkceFlowInvariantAudit_code_verifier_s256_Probe_056"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_057",
            "state_nonce_csrf_failoverdrill",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "DevProductivity_Oauth2PkceFlow",
            220,
            3,
            1.45,
            78.0,
            "Oauth2PkceFlowFailoverDrill_state_nonce_csrf_Probe_057"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_058",
            "refresh_rotation_productiontrace",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "RealTimeAds_Oauth2PkceFlow",
            50,
            4,
            1.6,
            96.0,
            "Oauth2PkceFlowProductionTrace_refresh_rotation_Probe_058"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_059",
            "token_binding_dpop_baseline",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "DistributedKV_Oauth2PkceFlow",
            68,
            5,
            1.75,
            93.6,
            "Oauth2PkceFlowBaseline_token_binding_dpop_Probe_059"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_060",
            "jwks_kid_pin_streamingload",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "CloudInfra_Oauth2PkceFlow",
            100,
            1,
            1.9,
            88.9,
            "Oauth2PkceFlowStreamingLoad_jwks_kid_pin_Probe_060"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_061",
            "code_verifier_s256_scaleout",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "HyperScaleDB_Oauth2PkceFlow",
            138,
            2,
            2.05,
            84.2,
            "Oauth2PkceFlowScaleOut_code_verifier_s256_Probe_061"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_062",
            "state_nonce_csrf_latencybudget",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "DevProductivity_Oauth2PkceFlow",
            180,
            3,
            2.2,
            78.3,
            "Oauth2PkceFlowLatencyBudget_state_nonce_csrf_Probe_062"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_063",
            "refresh_rotation_memoryceiling",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "RealTimeAds_Oauth2PkceFlow",
            250,
            4,
            1.0,
            79.4,
            "Oauth2PkceFlowMemoryCeiling_refresh_rotation_Probe_063"
        ));
        return batch;
    }

    private static List<Oauth2PkceFlowScenarioSpec> loadPhaseFourEntries() {
        List<Oauth2PkceFlowScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_064",
            "token_binding_dpop_scaleout",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "AutonomousML_Oauth2PkceFlow",
            93,
            5,
            1.15,
            96.0,
            "Oauth2PkceFlowScaleOut_token_binding_dpop_Probe_064"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_065",
            "jwks_kid_pin_latencybudget",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "StreamIngest_Oauth2PkceFlow",
            125,
            1,
            1.3,
            91.7,
            "Oauth2PkceFlowLatencyBudget_jwks_kid_pin_Probe_065"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_066",
            "code_verifier_s256_memoryceiling",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "FinTechLedger_Oauth2PkceFlow",
            163,
            2,
            1.45,
            87.0,
            "Oauth2PkceFlowMemoryCeiling_code_verifier_s256_Probe_066"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_067",
            "state_nonce_csrf_regressioncheck",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "EdgeSecurity_Oauth2PkceFlow",
            205,
            3,
            1.6,
            81.1,
            "Oauth2PkceFlowRegressionCheck_state_nonce_csrf_Probe_067"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_068",
            "refresh_rotation_zerodowntime",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "CorePlatform_Oauth2PkceFlow",
            190,
            4,
            1.75,
            72.4,
            "Oauth2PkceFlowZeroDowntime_refresh_rotation_Probe_068"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_069",
            "token_binding_dpop_staffreview",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "AutonomousML_Oauth2PkceFlow",
            20,
            5,
            1.9,
            91.0,
            "Oauth2PkceFlowStaffReview_token_binding_dpop_Probe_069"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_070",
            "jwks_kid_pin_edgeboundary",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "StreamIngest_Oauth2PkceFlow",
            38,
            1,
            2.05,
            96.0,
            "Oauth2PkceFlowEdgeBoundary_jwks_kid_pin_Probe_070"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_071",
            "code_verifier_s256_faultrecovery",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "FinTechLedger_Oauth2PkceFlow",
            70,
            2,
            2.2,
            93.1,
            "Oauth2PkceFlowFaultRecovery_code_verifier_s256_Probe_071"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_072",
            "state_nonce_csrf_shardrebalance",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "EdgeSecurity_Oauth2PkceFlow",
            108,
            3,
            1.0,
            88.4,
            "Oauth2PkceFlowShardRebalance_state_nonce_csrf_Probe_072"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_073",
            "refresh_rotation_lockcontention",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "CorePlatform_Oauth2PkceFlow",
            150,
            4,
            1.15,
            82.5,
            "Oauth2PkceFlowLockContention_refresh_rotation_Probe_073"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_074",
            "token_binding_dpop_invariantaudit",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "AutonomousML_Oauth2PkceFlow",
            220,
            5,
            1.3,
            73.8,
            "Oauth2PkceFlowInvariantAudit_token_binding_dpop_Probe_074"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_075",
            "jwks_kid_pin_failoverdrill",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "StreamIngest_Oauth2PkceFlow",
            50,
            1,
            1.45,
            92.4,
            "Oauth2PkceFlowFailoverDrill_jwks_kid_pin_Probe_075"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_076",
            "code_verifier_s256_productiontrace",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "FinTechLedger_Oauth2PkceFlow",
            68,
            2,
            1.6,
            89.4,
            "Oauth2PkceFlowProductionTrace_code_verifier_s256_Probe_076"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_077",
            "state_nonce_csrf_baseline",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "EdgeSecurity_Oauth2PkceFlow",
            100,
            3,
            1.75,
            94.5,
            "Oauth2PkceFlowBaseline_state_nonce_csrf_Probe_077"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_078",
            "refresh_rotation_streamingload",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "CorePlatform_Oauth2PkceFlow",
            138,
            4,
            1.9,
            89.8,
            "Oauth2PkceFlowStreamingLoad_refresh_rotation_Probe_078"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_079",
            "token_binding_dpop_scaleout",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "AutonomousML_Oauth2PkceFlow",
            180,
            5,
            2.05,
            83.9,
            "Oauth2PkceFlowScaleOut_token_binding_dpop_Probe_079"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_080",
            "jwks_kid_pin_latencybudget",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "StreamIngest_Oauth2PkceFlow",
            250,
            1,
            2.2,
            75.2,
            "Oauth2PkceFlowLatencyBudget_jwks_kid_pin_Probe_080"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_081",
            "code_verifier_s256_memoryceiling",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "FinTechLedger_Oauth2PkceFlow",
            80,
            2,
            1.0,
            93.8,
            "Oauth2PkceFlowMemoryCeiling_code_verifier_s256_Probe_081"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_082",
            "state_nonce_csrf_regressioncheck",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "EdgeSecurity_Oauth2PkceFlow",
            98,
            3,
            1.15,
            90.8,
            "Oauth2PkceFlowRegressionCheck_state_nonce_csrf_Probe_082"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_083",
            "refresh_rotation_zerodowntime",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "CorePlatform_Oauth2PkceFlow",
            130,
            4,
            1.3,
            86.1,
            "Oauth2PkceFlowZeroDowntime_refresh_rotation_Probe_083"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_084",
            "token_binding_dpop_staffreview",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "AutonomousML_Oauth2PkceFlow",
            168,
            5,
            1.45,
            91.2,
            "Oauth2PkceFlowStaffReview_token_binding_dpop_Probe_084"
        ));
        return batch;
    }

    private static List<Oauth2PkceFlowScenarioSpec> loadPhaseFiveEntries() {
        List<Oauth2PkceFlowScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_085",
            "jwks_kid_pin_regressioncheck",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "HyperScaleDB_Oauth2PkceFlow",
            190,
            1,
            1.6,
            78.0,
            "Oauth2PkceFlowRegressionCheck_jwks_kid_pin_Probe_085"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_086",
            "code_verifier_s256_zerodowntime",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "DevProductivity_Oauth2PkceFlow",
            20,
            2,
            1.75,
            96.0,
            "Oauth2PkceFlowZeroDowntime_code_verifier_s256_Probe_086"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_087",
            "state_nonce_csrf_staffreview",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "RealTimeAds_Oauth2PkceFlow",
            38,
            3,
            1.9,
            93.6,
            "Oauth2PkceFlowStaffReview_state_nonce_csrf_Probe_087"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_088",
            "refresh_rotation_edgeboundary",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "DistributedKV_Oauth2PkceFlow",
            70,
            4,
            2.05,
            88.9,
            "Oauth2PkceFlowEdgeBoundary_refresh_rotation_Probe_088"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_089",
            "token_binding_dpop_faultrecovery",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "CloudInfra_Oauth2PkceFlow",
            108,
            5,
            2.2,
            84.2,
            "Oauth2PkceFlowFaultRecovery_token_binding_dpop_Probe_089"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_090",
            "jwks_kid_pin_shardrebalance",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "HyperScaleDB_Oauth2PkceFlow",
            150,
            1,
            1.0,
            78.3,
            "Oauth2PkceFlowShardRebalance_jwks_kid_pin_Probe_090"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_091",
            "code_verifier_s256_lockcontention",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "DevProductivity_Oauth2PkceFlow",
            220,
            2,
            1.15,
            79.4,
            "Oauth2PkceFlowLockContention_code_verifier_s256_Probe_091"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_092",
            "state_nonce_csrf_invariantaudit",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "RealTimeAds_Oauth2PkceFlow",
            50,
            3,
            1.3,
            96.0,
            "Oauth2PkceFlowInvariantAudit_state_nonce_csrf_Probe_092"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_093",
            "refresh_rotation_failoverdrill",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "DistributedKV_Oauth2PkceFlow",
            68,
            4,
            1.45,
            95.0,
            "Oauth2PkceFlowFailoverDrill_refresh_rotation_Probe_093"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_094",
            "token_binding_dpop_productiontrace",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "CloudInfra_Oauth2PkceFlow",
            100,
            5,
            1.6,
            90.3,
            "Oauth2PkceFlowProductionTrace_token_binding_dpop_Probe_094"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_095",
            "jwks_kid_pin_baseline",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "HyperScaleDB_Oauth2PkceFlow",
            138,
            1,
            1.75,
            85.6,
            "Oauth2PkceFlowBaseline_jwks_kid_pin_Probe_095"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_096",
            "code_verifier_s256_streamingload",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "DevProductivity_Oauth2PkceFlow",
            180,
            2,
            1.9,
            79.7,
            "Oauth2PkceFlowStreamingLoad_code_verifier_s256_Probe_096"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_097",
            "state_nonce_csrf_scaleout",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "RealTimeAds_Oauth2PkceFlow",
            250,
            3,
            2.05,
            71.0,
            "Oauth2PkceFlowScaleOut_state_nonce_csrf_Probe_097"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_098",
            "refresh_rotation_latencybudget",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "DistributedKV_Oauth2PkceFlow",
            80,
            4,
            2.2,
            96.0,
            "Oauth2PkceFlowLatencyBudget_refresh_rotation_Probe_098"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_099",
            "token_binding_dpop_memoryceiling",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "CloudInfra_Oauth2PkceFlow",
            98,
            5,
            1.0,
            96.0,
            "Oauth2PkceFlowMemoryCeiling_token_binding_dpop_Probe_099"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_100",
            "jwks_kid_pin_regressioncheck",
            "O_N_LINEAR_OAUTH2PKCEFLOW",
            "HyperScaleDB_Oauth2PkceFlow",
            130,
            1,
            1.15,
            91.7,
            "Oauth2PkceFlowRegressionCheck_jwks_kid_pin_Probe_100"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_code_verifier_s256_101",
            "code_verifier_s256_zerodowntime",
            "O_N_LOG_N_OAUTH2PKCEFLOW",
            "DevProductivity_Oauth2PkceFlow",
            168,
            2,
            1.3,
            87.0,
            "Oauth2PkceFlowZeroDowntime_code_verifier_s256_Probe_101"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_state_nonce_csrf_102",
            "state_nonce_csrf_staffreview",
            "O_N_SQRT_N_OAUTH2PKCEFLOW",
            "RealTimeAds_Oauth2PkceFlow",
            125,
            3,
            1.45,
            81.1,
            "Oauth2PkceFlowStaffReview_state_nonce_csrf_Probe_102"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_refresh_rotation_103",
            "refresh_rotation_edgeboundary",
            "O_N_2_QUAD_OAUTH2PKCEFLOW",
            "DistributedKV_Oauth2PkceFlow",
            195,
            4,
            1.6,
            72.4,
            "Oauth2PkceFlowEdgeBoundary_refresh_rotation_Probe_103"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_token_binding_dpop_104",
            "token_binding_dpop_faultrecovery",
            "O_1_CONST_OAUTH2PKCEFLOW",
            "CloudInfra_Oauth2PkceFlow",
            25,
            5,
            1.75,
            91.0,
            "Oauth2PkceFlowFaultRecovery_token_binding_dpop_Probe_104"
        ));
        batch.add(new Oauth2PkceFlowScenarioSpec(
            "oauth2_pkce_flow_jwks_kid_pin_105",
            "jwks_kid_pin_shardrebalance",
            "O_LOG_N_OAUTH2PKCEFLOW",
            "HyperScaleDB_Oauth2PkceFlow",
            43,
            1,
            1.9,
            96.0,
            "Oauth2PkceFlowShardRebalance_jwks_kid_pin_Probe_105"
        ));
        return batch;
    }

    public double computeOauth2PkceFlowCodeVerifierS256MasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for Oauth2PkceFlow.code_verifier_s256");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeOauth2PkceFlowStateNonceCsrfMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for Oauth2PkceFlow.state_nonce_csrf");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeOauth2PkceFlowRefreshRotationMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for Oauth2PkceFlow.refresh_rotation");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeOauth2PkceFlowTokenBindingDpopMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for Oauth2PkceFlow.token_binding_dpop");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeOauth2PkceFlowJwksKidPinMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for Oauth2PkceFlow.jwks_kid_pin");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
