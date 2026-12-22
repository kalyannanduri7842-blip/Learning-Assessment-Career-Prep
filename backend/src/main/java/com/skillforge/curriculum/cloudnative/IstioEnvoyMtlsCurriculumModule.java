package com.skillforge.curriculum.cloudnative;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class IstioEnvoyMtlsCurriculumModule {

    public record IstioEnvoyMtlsScenarioSpec(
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

    public record IstioEnvoyMtlsEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<IstioEnvoyMtlsScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, IstioEnvoyMtlsScenarioSpec> registryIndex = new LinkedHashMap<>();

    public IstioEnvoyMtlsCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<IstioEnvoyMtlsScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public IstioEnvoyMtlsEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<IstioEnvoyMtlsScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new IstioEnvoyMtlsEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<IstioEnvoyMtlsScenarioSpec> loadPhaseOneEntries() {
        List<IstioEnvoyMtlsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_001",
            "canary_weight_shift_edgeboundary",
            "O_LOG_N_ISTIOENVOYMTLS",
            "CloudInfra_IstioEnvoyMtls",
            33,
            2,
            1.15,
            96.0,
            "IstioEnvoyMtlsEdgeBoundary_canary_weight_shift_Probe_001"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_002",
            "outlier_ejection_faultrecovery",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "HyperScaleDB_IstioEnvoyMtls",
            65,
            3,
            1.3,
            91.7,
            "IstioEnvoyMtlsFaultRecovery_outlier_ejection_Probe_002"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_003",
            "retry_budget_cap_shardrebalance",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "DevProductivity_IstioEnvoyMtls",
            103,
            4,
            1.45,
            87.0,
            "IstioEnvoyMtlsShardRebalance_retry_budget_cap_Probe_003"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_004",
            "spire_workload_id_lockcontention",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "RealTimeAds_IstioEnvoyMtls",
            145,
            5,
            1.6,
            81.1,
            "IstioEnvoyMtlsLockContention_spire_workload_id_Probe_004"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_005",
            "wasm_telemetry_invariantaudit",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "DistributedKV_IstioEnvoyMtls",
            215,
            1,
            1.75,
            72.4,
            "IstioEnvoyMtlsInvariantAudit_wasm_telemetry_Probe_005"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_006",
            "canary_weight_shift_failoverdrill",
            "O_1_CONST_ISTIOENVOYMTLS",
            "CloudInfra_IstioEnvoyMtls",
            45,
            2,
            1.9,
            91.0,
            "IstioEnvoyMtlsFailoverDrill_canary_weight_shift_Probe_006"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_007",
            "outlier_ejection_productiontrace",
            "O_LOG_N_ISTIOENVOYMTLS",
            "HyperScaleDB_IstioEnvoyMtls",
            63,
            3,
            2.05,
            96.0,
            "IstioEnvoyMtlsProductionTrace_outlier_ejection_Probe_007"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_008",
            "retry_budget_cap_baseline",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "DevProductivity_IstioEnvoyMtls",
            95,
            4,
            2.2,
            93.1,
            "IstioEnvoyMtlsBaseline_retry_budget_cap_Probe_008"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_009",
            "spire_workload_id_streamingload",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "RealTimeAds_IstioEnvoyMtls",
            133,
            5,
            1.0,
            88.4,
            "IstioEnvoyMtlsStreamingLoad_spire_workload_id_Probe_009"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_010",
            "wasm_telemetry_scaleout",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "DistributedKV_IstioEnvoyMtls",
            175,
            1,
            1.15,
            82.5,
            "IstioEnvoyMtlsScaleOut_wasm_telemetry_Probe_010"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_011",
            "canary_weight_shift_latencybudget",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "CloudInfra_IstioEnvoyMtls",
            245,
            2,
            1.3,
            73.8,
            "IstioEnvoyMtlsLatencyBudget_canary_weight_shift_Probe_011"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_012",
            "outlier_ejection_memoryceiling",
            "O_1_CONST_ISTIOENVOYMTLS",
            "HyperScaleDB_IstioEnvoyMtls",
            75,
            3,
            1.45,
            92.4,
            "IstioEnvoyMtlsMemoryCeiling_outlier_ejection_Probe_012"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_013",
            "retry_budget_cap_regressioncheck",
            "O_LOG_N_ISTIOENVOYMTLS",
            "DevProductivity_IstioEnvoyMtls",
            93,
            4,
            1.6,
            89.4,
            "IstioEnvoyMtlsRegressionCheck_retry_budget_cap_Probe_013"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_014",
            "spire_workload_id_zerodowntime",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "RealTimeAds_IstioEnvoyMtls",
            125,
            5,
            1.75,
            94.5,
            "IstioEnvoyMtlsZeroDowntime_spire_workload_id_Probe_014"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_015",
            "wasm_telemetry_staffreview",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "DistributedKV_IstioEnvoyMtls",
            163,
            1,
            1.9,
            89.8,
            "IstioEnvoyMtlsStaffReview_wasm_telemetry_Probe_015"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_016",
            "canary_weight_shift_edgeboundary",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "CloudInfra_IstioEnvoyMtls",
            205,
            2,
            2.05,
            83.9,
            "IstioEnvoyMtlsEdgeBoundary_canary_weight_shift_Probe_016"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_017",
            "outlier_ejection_faultrecovery",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "HyperScaleDB_IstioEnvoyMtls",
            190,
            3,
            2.2,
            75.2,
            "IstioEnvoyMtlsFaultRecovery_outlier_ejection_Probe_017"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_018",
            "retry_budget_cap_shardrebalance",
            "O_1_CONST_ISTIOENVOYMTLS",
            "DevProductivity_IstioEnvoyMtls",
            20,
            4,
            1.0,
            93.8,
            "IstioEnvoyMtlsShardRebalance_retry_budget_cap_Probe_018"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_019",
            "spire_workload_id_lockcontention",
            "O_LOG_N_ISTIOENVOYMTLS",
            "RealTimeAds_IstioEnvoyMtls",
            38,
            5,
            1.15,
            90.8,
            "IstioEnvoyMtlsLockContention_spire_workload_id_Probe_019"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_020",
            "wasm_telemetry_invariantaudit",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "DistributedKV_IstioEnvoyMtls",
            70,
            1,
            1.3,
            86.1,
            "IstioEnvoyMtlsInvariantAudit_wasm_telemetry_Probe_020"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_021",
            "canary_weight_shift_failoverdrill",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "CloudInfra_IstioEnvoyMtls",
            108,
            2,
            1.45,
            91.2,
            "IstioEnvoyMtlsFailoverDrill_canary_weight_shift_Probe_021"
        ));
        return batch;
    }

    private static List<IstioEnvoyMtlsScenarioSpec> loadPhaseTwoEntries() {
        List<IstioEnvoyMtlsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_022",
            "outlier_ejection_lockcontention",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "FinTechLedger_IstioEnvoyMtls",
            215,
            3,
            1.6,
            78.0,
            "IstioEnvoyMtlsLockContention_outlier_ejection_Probe_022"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_023",
            "retry_budget_cap_invariantaudit",
            "O_1_CONST_ISTIOENVOYMTLS",
            "EdgeSecurity_IstioEnvoyMtls",
            45,
            4,
            1.75,
            96.0,
            "IstioEnvoyMtlsInvariantAudit_retry_budget_cap_Probe_023"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_024",
            "spire_workload_id_failoverdrill",
            "O_LOG_N_ISTIOENVOYMTLS",
            "CorePlatform_IstioEnvoyMtls",
            63,
            5,
            1.9,
            93.6,
            "IstioEnvoyMtlsFailoverDrill_spire_workload_id_Probe_024"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_025",
            "wasm_telemetry_productiontrace",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "AutonomousML_IstioEnvoyMtls",
            95,
            1,
            2.05,
            88.9,
            "IstioEnvoyMtlsProductionTrace_wasm_telemetry_Probe_025"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_026",
            "canary_weight_shift_baseline",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "StreamIngest_IstioEnvoyMtls",
            133,
            2,
            2.2,
            84.2,
            "IstioEnvoyMtlsBaseline_canary_weight_shift_Probe_026"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_027",
            "outlier_ejection_streamingload",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "FinTechLedger_IstioEnvoyMtls",
            175,
            3,
            1.0,
            78.3,
            "IstioEnvoyMtlsStreamingLoad_outlier_ejection_Probe_027"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_028",
            "retry_budget_cap_scaleout",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "EdgeSecurity_IstioEnvoyMtls",
            245,
            4,
            1.15,
            79.4,
            "IstioEnvoyMtlsScaleOut_retry_budget_cap_Probe_028"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_029",
            "spire_workload_id_latencybudget",
            "O_1_CONST_ISTIOENVOYMTLS",
            "CorePlatform_IstioEnvoyMtls",
            75,
            5,
            1.3,
            96.0,
            "IstioEnvoyMtlsLatencyBudget_spire_workload_id_Probe_029"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_030",
            "wasm_telemetry_memoryceiling",
            "O_LOG_N_ISTIOENVOYMTLS",
            "AutonomousML_IstioEnvoyMtls",
            93,
            1,
            1.45,
            95.0,
            "IstioEnvoyMtlsMemoryCeiling_wasm_telemetry_Probe_030"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_031",
            "canary_weight_shift_regressioncheck",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "StreamIngest_IstioEnvoyMtls",
            125,
            2,
            1.6,
            90.3,
            "IstioEnvoyMtlsRegressionCheck_canary_weight_shift_Probe_031"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_032",
            "outlier_ejection_zerodowntime",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "FinTechLedger_IstioEnvoyMtls",
            163,
            3,
            1.75,
            85.6,
            "IstioEnvoyMtlsZeroDowntime_outlier_ejection_Probe_032"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_033",
            "retry_budget_cap_staffreview",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "EdgeSecurity_IstioEnvoyMtls",
            205,
            4,
            1.9,
            79.7,
            "IstioEnvoyMtlsStaffReview_retry_budget_cap_Probe_033"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_034",
            "spire_workload_id_edgeboundary",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "CorePlatform_IstioEnvoyMtls",
            190,
            5,
            2.05,
            71.0,
            "IstioEnvoyMtlsEdgeBoundary_spire_workload_id_Probe_034"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_035",
            "wasm_telemetry_faultrecovery",
            "O_1_CONST_ISTIOENVOYMTLS",
            "AutonomousML_IstioEnvoyMtls",
            20,
            1,
            2.2,
            96.0,
            "IstioEnvoyMtlsFaultRecovery_wasm_telemetry_Probe_035"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_036",
            "canary_weight_shift_shardrebalance",
            "O_LOG_N_ISTIOENVOYMTLS",
            "StreamIngest_IstioEnvoyMtls",
            38,
            2,
            1.0,
            96.0,
            "IstioEnvoyMtlsShardRebalance_canary_weight_shift_Probe_036"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_037",
            "outlier_ejection_lockcontention",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "FinTechLedger_IstioEnvoyMtls",
            70,
            3,
            1.15,
            91.7,
            "IstioEnvoyMtlsLockContention_outlier_ejection_Probe_037"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_038",
            "retry_budget_cap_invariantaudit",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "EdgeSecurity_IstioEnvoyMtls",
            108,
            4,
            1.3,
            87.0,
            "IstioEnvoyMtlsInvariantAudit_retry_budget_cap_Probe_038"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_039",
            "spire_workload_id_failoverdrill",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "CorePlatform_IstioEnvoyMtls",
            150,
            5,
            1.45,
            81.1,
            "IstioEnvoyMtlsFailoverDrill_spire_workload_id_Probe_039"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_040",
            "wasm_telemetry_productiontrace",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "AutonomousML_IstioEnvoyMtls",
            220,
            1,
            1.6,
            72.4,
            "IstioEnvoyMtlsProductionTrace_wasm_telemetry_Probe_040"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_041",
            "canary_weight_shift_baseline",
            "O_1_CONST_ISTIOENVOYMTLS",
            "StreamIngest_IstioEnvoyMtls",
            50,
            2,
            1.75,
            91.0,
            "IstioEnvoyMtlsBaseline_canary_weight_shift_Probe_041"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_042",
            "outlier_ejection_streamingload",
            "O_LOG_N_ISTIOENVOYMTLS",
            "FinTechLedger_IstioEnvoyMtls",
            68,
            3,
            1.9,
            96.0,
            "IstioEnvoyMtlsStreamingLoad_outlier_ejection_Probe_042"
        ));
        return batch;
    }

    private static List<IstioEnvoyMtlsScenarioSpec> loadPhaseThreeEntries() {
        List<IstioEnvoyMtlsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_043",
            "retry_budget_cap_productiontrace",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "RealTimeAds_IstioEnvoyMtls",
            133,
            4,
            2.05,
            89.8,
            "IstioEnvoyMtlsProductionTrace_retry_budget_cap_Probe_043"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_044",
            "spire_workload_id_baseline",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "DistributedKV_IstioEnvoyMtls",
            175,
            5,
            2.2,
            83.9,
            "IstioEnvoyMtlsBaseline_spire_workload_id_Probe_044"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_045",
            "wasm_telemetry_streamingload",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "CloudInfra_IstioEnvoyMtls",
            245,
            1,
            1.0,
            75.2,
            "IstioEnvoyMtlsStreamingLoad_wasm_telemetry_Probe_045"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_046",
            "canary_weight_shift_scaleout",
            "O_1_CONST_ISTIOENVOYMTLS",
            "HyperScaleDB_IstioEnvoyMtls",
            75,
            2,
            1.15,
            93.8,
            "IstioEnvoyMtlsScaleOut_canary_weight_shift_Probe_046"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_047",
            "outlier_ejection_latencybudget",
            "O_LOG_N_ISTIOENVOYMTLS",
            "DevProductivity_IstioEnvoyMtls",
            93,
            3,
            1.3,
            90.8,
            "IstioEnvoyMtlsLatencyBudget_outlier_ejection_Probe_047"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_048",
            "retry_budget_cap_memoryceiling",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "RealTimeAds_IstioEnvoyMtls",
            125,
            4,
            1.45,
            86.1,
            "IstioEnvoyMtlsMemoryCeiling_retry_budget_cap_Probe_048"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_049",
            "spire_workload_id_regressioncheck",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "DistributedKV_IstioEnvoyMtls",
            163,
            5,
            1.6,
            91.2,
            "IstioEnvoyMtlsRegressionCheck_spire_workload_id_Probe_049"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_050",
            "wasm_telemetry_zerodowntime",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "CloudInfra_IstioEnvoyMtls",
            205,
            1,
            1.75,
            85.3,
            "IstioEnvoyMtlsZeroDowntime_wasm_telemetry_Probe_050"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_051",
            "canary_weight_shift_staffreview",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "HyperScaleDB_IstioEnvoyMtls",
            190,
            2,
            1.9,
            76.6,
            "IstioEnvoyMtlsStaffReview_canary_weight_shift_Probe_051"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_052",
            "outlier_ejection_edgeboundary",
            "O_1_CONST_ISTIOENVOYMTLS",
            "DevProductivity_IstioEnvoyMtls",
            20,
            3,
            2.05,
            95.2,
            "IstioEnvoyMtlsEdgeBoundary_outlier_ejection_Probe_052"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_053",
            "retry_budget_cap_faultrecovery",
            "O_LOG_N_ISTIOENVOYMTLS",
            "RealTimeAds_IstioEnvoyMtls",
            38,
            4,
            2.2,
            92.2,
            "IstioEnvoyMtlsFaultRecovery_retry_budget_cap_Probe_053"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_054",
            "spire_workload_id_shardrebalance",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "DistributedKV_IstioEnvoyMtls",
            70,
            5,
            1.0,
            87.5,
            "IstioEnvoyMtlsShardRebalance_spire_workload_id_Probe_054"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_055",
            "wasm_telemetry_lockcontention",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "CloudInfra_IstioEnvoyMtls",
            108,
            1,
            1.15,
            82.8,
            "IstioEnvoyMtlsLockContention_wasm_telemetry_Probe_055"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_056",
            "canary_weight_shift_invariantaudit",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "HyperScaleDB_IstioEnvoyMtls",
            150,
            2,
            1.3,
            86.7,
            "IstioEnvoyMtlsInvariantAudit_canary_weight_shift_Probe_056"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_057",
            "outlier_ejection_failoverdrill",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "DevProductivity_IstioEnvoyMtls",
            220,
            3,
            1.45,
            78.0,
            "IstioEnvoyMtlsFailoverDrill_outlier_ejection_Probe_057"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_058",
            "retry_budget_cap_productiontrace",
            "O_1_CONST_ISTIOENVOYMTLS",
            "RealTimeAds_IstioEnvoyMtls",
            50,
            4,
            1.6,
            96.0,
            "IstioEnvoyMtlsProductionTrace_retry_budget_cap_Probe_058"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_059",
            "spire_workload_id_baseline",
            "O_LOG_N_ISTIOENVOYMTLS",
            "DistributedKV_IstioEnvoyMtls",
            68,
            5,
            1.75,
            93.6,
            "IstioEnvoyMtlsBaseline_spire_workload_id_Probe_059"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_060",
            "wasm_telemetry_streamingload",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "CloudInfra_IstioEnvoyMtls",
            100,
            1,
            1.9,
            88.9,
            "IstioEnvoyMtlsStreamingLoad_wasm_telemetry_Probe_060"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_061",
            "canary_weight_shift_scaleout",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "HyperScaleDB_IstioEnvoyMtls",
            138,
            2,
            2.05,
            84.2,
            "IstioEnvoyMtlsScaleOut_canary_weight_shift_Probe_061"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_062",
            "outlier_ejection_latencybudget",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "DevProductivity_IstioEnvoyMtls",
            180,
            3,
            2.2,
            78.3,
            "IstioEnvoyMtlsLatencyBudget_outlier_ejection_Probe_062"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_063",
            "retry_budget_cap_memoryceiling",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "RealTimeAds_IstioEnvoyMtls",
            250,
            4,
            1.0,
            79.4,
            "IstioEnvoyMtlsMemoryCeiling_retry_budget_cap_Probe_063"
        ));
        return batch;
    }

    private static List<IstioEnvoyMtlsScenarioSpec> loadPhaseFourEntries() {
        List<IstioEnvoyMtlsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_064",
            "spire_workload_id_scaleout",
            "O_LOG_N_ISTIOENVOYMTLS",
            "AutonomousML_IstioEnvoyMtls",
            93,
            5,
            1.15,
            96.0,
            "IstioEnvoyMtlsScaleOut_spire_workload_id_Probe_064"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_065",
            "wasm_telemetry_latencybudget",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "StreamIngest_IstioEnvoyMtls",
            125,
            1,
            1.3,
            91.7,
            "IstioEnvoyMtlsLatencyBudget_wasm_telemetry_Probe_065"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_066",
            "canary_weight_shift_memoryceiling",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "FinTechLedger_IstioEnvoyMtls",
            163,
            2,
            1.45,
            87.0,
            "IstioEnvoyMtlsMemoryCeiling_canary_weight_shift_Probe_066"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_067",
            "outlier_ejection_regressioncheck",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "EdgeSecurity_IstioEnvoyMtls",
            205,
            3,
            1.6,
            81.1,
            "IstioEnvoyMtlsRegressionCheck_outlier_ejection_Probe_067"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_068",
            "retry_budget_cap_zerodowntime",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "CorePlatform_IstioEnvoyMtls",
            190,
            4,
            1.75,
            72.4,
            "IstioEnvoyMtlsZeroDowntime_retry_budget_cap_Probe_068"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_069",
            "spire_workload_id_staffreview",
            "O_1_CONST_ISTIOENVOYMTLS",
            "AutonomousML_IstioEnvoyMtls",
            20,
            5,
            1.9,
            91.0,
            "IstioEnvoyMtlsStaffReview_spire_workload_id_Probe_069"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_070",
            "wasm_telemetry_edgeboundary",
            "O_LOG_N_ISTIOENVOYMTLS",
            "StreamIngest_IstioEnvoyMtls",
            38,
            1,
            2.05,
            96.0,
            "IstioEnvoyMtlsEdgeBoundary_wasm_telemetry_Probe_070"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_071",
            "canary_weight_shift_faultrecovery",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "FinTechLedger_IstioEnvoyMtls",
            70,
            2,
            2.2,
            93.1,
            "IstioEnvoyMtlsFaultRecovery_canary_weight_shift_Probe_071"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_072",
            "outlier_ejection_shardrebalance",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "EdgeSecurity_IstioEnvoyMtls",
            108,
            3,
            1.0,
            88.4,
            "IstioEnvoyMtlsShardRebalance_outlier_ejection_Probe_072"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_073",
            "retry_budget_cap_lockcontention",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "CorePlatform_IstioEnvoyMtls",
            150,
            4,
            1.15,
            82.5,
            "IstioEnvoyMtlsLockContention_retry_budget_cap_Probe_073"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_074",
            "spire_workload_id_invariantaudit",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "AutonomousML_IstioEnvoyMtls",
            220,
            5,
            1.3,
            73.8,
            "IstioEnvoyMtlsInvariantAudit_spire_workload_id_Probe_074"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_075",
            "wasm_telemetry_failoverdrill",
            "O_1_CONST_ISTIOENVOYMTLS",
            "StreamIngest_IstioEnvoyMtls",
            50,
            1,
            1.45,
            92.4,
            "IstioEnvoyMtlsFailoverDrill_wasm_telemetry_Probe_075"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_076",
            "canary_weight_shift_productiontrace",
            "O_LOG_N_ISTIOENVOYMTLS",
            "FinTechLedger_IstioEnvoyMtls",
            68,
            2,
            1.6,
            89.4,
            "IstioEnvoyMtlsProductionTrace_canary_weight_shift_Probe_076"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_077",
            "outlier_ejection_baseline",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "EdgeSecurity_IstioEnvoyMtls",
            100,
            3,
            1.75,
            94.5,
            "IstioEnvoyMtlsBaseline_outlier_ejection_Probe_077"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_078",
            "retry_budget_cap_streamingload",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "CorePlatform_IstioEnvoyMtls",
            138,
            4,
            1.9,
            89.8,
            "IstioEnvoyMtlsStreamingLoad_retry_budget_cap_Probe_078"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_079",
            "spire_workload_id_scaleout",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "AutonomousML_IstioEnvoyMtls",
            180,
            5,
            2.05,
            83.9,
            "IstioEnvoyMtlsScaleOut_spire_workload_id_Probe_079"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_080",
            "wasm_telemetry_latencybudget",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "StreamIngest_IstioEnvoyMtls",
            250,
            1,
            2.2,
            75.2,
            "IstioEnvoyMtlsLatencyBudget_wasm_telemetry_Probe_080"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_081",
            "canary_weight_shift_memoryceiling",
            "O_1_CONST_ISTIOENVOYMTLS",
            "FinTechLedger_IstioEnvoyMtls",
            80,
            2,
            1.0,
            93.8,
            "IstioEnvoyMtlsMemoryCeiling_canary_weight_shift_Probe_081"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_082",
            "outlier_ejection_regressioncheck",
            "O_LOG_N_ISTIOENVOYMTLS",
            "EdgeSecurity_IstioEnvoyMtls",
            98,
            3,
            1.15,
            90.8,
            "IstioEnvoyMtlsRegressionCheck_outlier_ejection_Probe_082"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_083",
            "retry_budget_cap_zerodowntime",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "CorePlatform_IstioEnvoyMtls",
            130,
            4,
            1.3,
            86.1,
            "IstioEnvoyMtlsZeroDowntime_retry_budget_cap_Probe_083"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_084",
            "spire_workload_id_staffreview",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "AutonomousML_IstioEnvoyMtls",
            168,
            5,
            1.45,
            91.2,
            "IstioEnvoyMtlsStaffReview_spire_workload_id_Probe_084"
        ));
        return batch;
    }

    private static List<IstioEnvoyMtlsScenarioSpec> loadPhaseFiveEntries() {
        List<IstioEnvoyMtlsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_085",
            "wasm_telemetry_regressioncheck",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "HyperScaleDB_IstioEnvoyMtls",
            190,
            1,
            1.6,
            78.0,
            "IstioEnvoyMtlsRegressionCheck_wasm_telemetry_Probe_085"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_086",
            "canary_weight_shift_zerodowntime",
            "O_1_CONST_ISTIOENVOYMTLS",
            "DevProductivity_IstioEnvoyMtls",
            20,
            2,
            1.75,
            96.0,
            "IstioEnvoyMtlsZeroDowntime_canary_weight_shift_Probe_086"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_087",
            "outlier_ejection_staffreview",
            "O_LOG_N_ISTIOENVOYMTLS",
            "RealTimeAds_IstioEnvoyMtls",
            38,
            3,
            1.9,
            93.6,
            "IstioEnvoyMtlsStaffReview_outlier_ejection_Probe_087"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_088",
            "retry_budget_cap_edgeboundary",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "DistributedKV_IstioEnvoyMtls",
            70,
            4,
            2.05,
            88.9,
            "IstioEnvoyMtlsEdgeBoundary_retry_budget_cap_Probe_088"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_089",
            "spire_workload_id_faultrecovery",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "CloudInfra_IstioEnvoyMtls",
            108,
            5,
            2.2,
            84.2,
            "IstioEnvoyMtlsFaultRecovery_spire_workload_id_Probe_089"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_090",
            "wasm_telemetry_shardrebalance",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "HyperScaleDB_IstioEnvoyMtls",
            150,
            1,
            1.0,
            78.3,
            "IstioEnvoyMtlsShardRebalance_wasm_telemetry_Probe_090"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_091",
            "canary_weight_shift_lockcontention",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "DevProductivity_IstioEnvoyMtls",
            220,
            2,
            1.15,
            79.4,
            "IstioEnvoyMtlsLockContention_canary_weight_shift_Probe_091"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_092",
            "outlier_ejection_invariantaudit",
            "O_1_CONST_ISTIOENVOYMTLS",
            "RealTimeAds_IstioEnvoyMtls",
            50,
            3,
            1.3,
            96.0,
            "IstioEnvoyMtlsInvariantAudit_outlier_ejection_Probe_092"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_093",
            "retry_budget_cap_failoverdrill",
            "O_LOG_N_ISTIOENVOYMTLS",
            "DistributedKV_IstioEnvoyMtls",
            68,
            4,
            1.45,
            95.0,
            "IstioEnvoyMtlsFailoverDrill_retry_budget_cap_Probe_093"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_094",
            "spire_workload_id_productiontrace",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "CloudInfra_IstioEnvoyMtls",
            100,
            5,
            1.6,
            90.3,
            "IstioEnvoyMtlsProductionTrace_spire_workload_id_Probe_094"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_095",
            "wasm_telemetry_baseline",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "HyperScaleDB_IstioEnvoyMtls",
            138,
            1,
            1.75,
            85.6,
            "IstioEnvoyMtlsBaseline_wasm_telemetry_Probe_095"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_096",
            "canary_weight_shift_streamingload",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "DevProductivity_IstioEnvoyMtls",
            180,
            2,
            1.9,
            79.7,
            "IstioEnvoyMtlsStreamingLoad_canary_weight_shift_Probe_096"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_097",
            "outlier_ejection_scaleout",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "RealTimeAds_IstioEnvoyMtls",
            250,
            3,
            2.05,
            71.0,
            "IstioEnvoyMtlsScaleOut_outlier_ejection_Probe_097"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_098",
            "retry_budget_cap_latencybudget",
            "O_1_CONST_ISTIOENVOYMTLS",
            "DistributedKV_IstioEnvoyMtls",
            80,
            4,
            2.2,
            96.0,
            "IstioEnvoyMtlsLatencyBudget_retry_budget_cap_Probe_098"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_099",
            "spire_workload_id_memoryceiling",
            "O_LOG_N_ISTIOENVOYMTLS",
            "CloudInfra_IstioEnvoyMtls",
            98,
            5,
            1.0,
            96.0,
            "IstioEnvoyMtlsMemoryCeiling_spire_workload_id_Probe_099"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_100",
            "wasm_telemetry_regressioncheck",
            "O_N_LINEAR_ISTIOENVOYMTLS",
            "HyperScaleDB_IstioEnvoyMtls",
            130,
            1,
            1.15,
            91.7,
            "IstioEnvoyMtlsRegressionCheck_wasm_telemetry_Probe_100"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_canary_weight_shift_101",
            "canary_weight_shift_zerodowntime",
            "O_N_LOG_N_ISTIOENVOYMTLS",
            "DevProductivity_IstioEnvoyMtls",
            168,
            2,
            1.3,
            87.0,
            "IstioEnvoyMtlsZeroDowntime_canary_weight_shift_Probe_101"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_outlier_ejection_102",
            "outlier_ejection_staffreview",
            "O_N_SQRT_N_ISTIOENVOYMTLS",
            "RealTimeAds_IstioEnvoyMtls",
            125,
            3,
            1.45,
            81.1,
            "IstioEnvoyMtlsStaffReview_outlier_ejection_Probe_102"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_retry_budget_cap_103",
            "retry_budget_cap_edgeboundary",
            "O_N_2_QUAD_ISTIOENVOYMTLS",
            "DistributedKV_IstioEnvoyMtls",
            195,
            4,
            1.6,
            72.4,
            "IstioEnvoyMtlsEdgeBoundary_retry_budget_cap_Probe_103"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_spire_workload_id_104",
            "spire_workload_id_faultrecovery",
            "O_1_CONST_ISTIOENVOYMTLS",
            "CloudInfra_IstioEnvoyMtls",
            25,
            5,
            1.75,
            91.0,
            "IstioEnvoyMtlsFaultRecovery_spire_workload_id_Probe_104"
        ));
        batch.add(new IstioEnvoyMtlsScenarioSpec(
            "istio_envoy_mtls_wasm_telemetry_105",
            "wasm_telemetry_shardrebalance",
            "O_LOG_N_ISTIOENVOYMTLS",
            "HyperScaleDB_IstioEnvoyMtls",
            43,
            1,
            1.9,
            96.0,
            "IstioEnvoyMtlsShardRebalance_wasm_telemetry_Probe_105"
        ));
        return batch;
    }

    public double computeIstioEnvoyMtlsCanaryWeightShiftMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IstioEnvoyMtls.canary_weight_shift");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeIstioEnvoyMtlsOutlierEjectionMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IstioEnvoyMtls.outlier_ejection");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeIstioEnvoyMtlsRetryBudgetCapMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IstioEnvoyMtls.retry_budget_cap");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeIstioEnvoyMtlsSpireWorkloadIdMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IstioEnvoyMtls.spire_workload_id");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeIstioEnvoyMtlsWasmTelemetryMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IstioEnvoyMtls.wasm_telemetry");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
