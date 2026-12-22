package com.skillforge.curriculum.cloudnative;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class K8sHpaPodDisruptCurriculumModule {

    public record K8sHpaPodDisruptScenarioSpec(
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

    public record K8sHpaPodDisruptEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<K8sHpaPodDisruptScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, K8sHpaPodDisruptScenarioSpec> registryIndex = new LinkedHashMap<>();

    public K8sHpaPodDisruptCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<K8sHpaPodDisruptScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public K8sHpaPodDisruptEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<K8sHpaPodDisruptScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new K8sHpaPodDisruptEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<K8sHpaPodDisruptScenarioSpec> loadPhaseOneEntries() {
        List<K8sHpaPodDisruptScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_001",
            "pdb_min_available_edgeboundary",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "CloudInfra_K8sHpaPodDisrupt",
            33,
            2,
            1.15,
            96.0,
            "K8sHpaPodDisruptEdgeBoundary_pdb_min_available_Probe_001"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_002",
            "stabilization_window_faultrecovery",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "HyperScaleDB_K8sHpaPodDisrupt",
            65,
            3,
            1.3,
            91.7,
            "K8sHpaPodDisruptFaultRecovery_stabilization_window_Probe_002"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_003",
            "topology_spread_shardrebalance",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "DevProductivity_K8sHpaPodDisrupt",
            103,
            4,
            1.45,
            87.0,
            "K8sHpaPodDisruptShardRebalance_topology_spread_Probe_003"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_004",
            "readiness_probe_lag_lockcontention",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "RealTimeAds_K8sHpaPodDisrupt",
            145,
            5,
            1.6,
            81.1,
            "K8sHpaPodDisruptLockContention_readiness_probe_lag_Probe_004"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_005",
            "oom_limit_ratio_invariantaudit",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "DistributedKV_K8sHpaPodDisrupt",
            215,
            1,
            1.75,
            72.4,
            "K8sHpaPodDisruptInvariantAudit_oom_limit_ratio_Probe_005"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_006",
            "pdb_min_available_failoverdrill",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "CloudInfra_K8sHpaPodDisrupt",
            45,
            2,
            1.9,
            91.0,
            "K8sHpaPodDisruptFailoverDrill_pdb_min_available_Probe_006"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_007",
            "stabilization_window_productiontrace",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "HyperScaleDB_K8sHpaPodDisrupt",
            63,
            3,
            2.05,
            96.0,
            "K8sHpaPodDisruptProductionTrace_stabilization_window_Probe_007"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_008",
            "topology_spread_baseline",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "DevProductivity_K8sHpaPodDisrupt",
            95,
            4,
            2.2,
            93.1,
            "K8sHpaPodDisruptBaseline_topology_spread_Probe_008"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_009",
            "readiness_probe_lag_streamingload",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "RealTimeAds_K8sHpaPodDisrupt",
            133,
            5,
            1.0,
            88.4,
            "K8sHpaPodDisruptStreamingLoad_readiness_probe_lag_Probe_009"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_010",
            "oom_limit_ratio_scaleout",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "DistributedKV_K8sHpaPodDisrupt",
            175,
            1,
            1.15,
            82.5,
            "K8sHpaPodDisruptScaleOut_oom_limit_ratio_Probe_010"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_011",
            "pdb_min_available_latencybudget",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "CloudInfra_K8sHpaPodDisrupt",
            245,
            2,
            1.3,
            73.8,
            "K8sHpaPodDisruptLatencyBudget_pdb_min_available_Probe_011"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_012",
            "stabilization_window_memoryceiling",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "HyperScaleDB_K8sHpaPodDisrupt",
            75,
            3,
            1.45,
            92.4,
            "K8sHpaPodDisruptMemoryCeiling_stabilization_window_Probe_012"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_013",
            "topology_spread_regressioncheck",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "DevProductivity_K8sHpaPodDisrupt",
            93,
            4,
            1.6,
            89.4,
            "K8sHpaPodDisruptRegressionCheck_topology_spread_Probe_013"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_014",
            "readiness_probe_lag_zerodowntime",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "RealTimeAds_K8sHpaPodDisrupt",
            125,
            5,
            1.75,
            94.5,
            "K8sHpaPodDisruptZeroDowntime_readiness_probe_lag_Probe_014"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_015",
            "oom_limit_ratio_staffreview",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "DistributedKV_K8sHpaPodDisrupt",
            163,
            1,
            1.9,
            89.8,
            "K8sHpaPodDisruptStaffReview_oom_limit_ratio_Probe_015"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_016",
            "pdb_min_available_edgeboundary",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "CloudInfra_K8sHpaPodDisrupt",
            205,
            2,
            2.05,
            83.9,
            "K8sHpaPodDisruptEdgeBoundary_pdb_min_available_Probe_016"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_017",
            "stabilization_window_faultrecovery",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "HyperScaleDB_K8sHpaPodDisrupt",
            190,
            3,
            2.2,
            75.2,
            "K8sHpaPodDisruptFaultRecovery_stabilization_window_Probe_017"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_018",
            "topology_spread_shardrebalance",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "DevProductivity_K8sHpaPodDisrupt",
            20,
            4,
            1.0,
            93.8,
            "K8sHpaPodDisruptShardRebalance_topology_spread_Probe_018"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_019",
            "readiness_probe_lag_lockcontention",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "RealTimeAds_K8sHpaPodDisrupt",
            38,
            5,
            1.15,
            90.8,
            "K8sHpaPodDisruptLockContention_readiness_probe_lag_Probe_019"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_020",
            "oom_limit_ratio_invariantaudit",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "DistributedKV_K8sHpaPodDisrupt",
            70,
            1,
            1.3,
            86.1,
            "K8sHpaPodDisruptInvariantAudit_oom_limit_ratio_Probe_020"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_021",
            "pdb_min_available_failoverdrill",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "CloudInfra_K8sHpaPodDisrupt",
            108,
            2,
            1.45,
            91.2,
            "K8sHpaPodDisruptFailoverDrill_pdb_min_available_Probe_021"
        ));
        return batch;
    }

    private static List<K8sHpaPodDisruptScenarioSpec> loadPhaseTwoEntries() {
        List<K8sHpaPodDisruptScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_022",
            "stabilization_window_lockcontention",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "FinTechLedger_K8sHpaPodDisrupt",
            215,
            3,
            1.6,
            78.0,
            "K8sHpaPodDisruptLockContention_stabilization_window_Probe_022"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_023",
            "topology_spread_invariantaudit",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "EdgeSecurity_K8sHpaPodDisrupt",
            45,
            4,
            1.75,
            96.0,
            "K8sHpaPodDisruptInvariantAudit_topology_spread_Probe_023"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_024",
            "readiness_probe_lag_failoverdrill",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "CorePlatform_K8sHpaPodDisrupt",
            63,
            5,
            1.9,
            93.6,
            "K8sHpaPodDisruptFailoverDrill_readiness_probe_lag_Probe_024"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_025",
            "oom_limit_ratio_productiontrace",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "AutonomousML_K8sHpaPodDisrupt",
            95,
            1,
            2.05,
            88.9,
            "K8sHpaPodDisruptProductionTrace_oom_limit_ratio_Probe_025"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_026",
            "pdb_min_available_baseline",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "StreamIngest_K8sHpaPodDisrupt",
            133,
            2,
            2.2,
            84.2,
            "K8sHpaPodDisruptBaseline_pdb_min_available_Probe_026"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_027",
            "stabilization_window_streamingload",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "FinTechLedger_K8sHpaPodDisrupt",
            175,
            3,
            1.0,
            78.3,
            "K8sHpaPodDisruptStreamingLoad_stabilization_window_Probe_027"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_028",
            "topology_spread_scaleout",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "EdgeSecurity_K8sHpaPodDisrupt",
            245,
            4,
            1.15,
            79.4,
            "K8sHpaPodDisruptScaleOut_topology_spread_Probe_028"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_029",
            "readiness_probe_lag_latencybudget",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "CorePlatform_K8sHpaPodDisrupt",
            75,
            5,
            1.3,
            96.0,
            "K8sHpaPodDisruptLatencyBudget_readiness_probe_lag_Probe_029"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_030",
            "oom_limit_ratio_memoryceiling",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "AutonomousML_K8sHpaPodDisrupt",
            93,
            1,
            1.45,
            95.0,
            "K8sHpaPodDisruptMemoryCeiling_oom_limit_ratio_Probe_030"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_031",
            "pdb_min_available_regressioncheck",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "StreamIngest_K8sHpaPodDisrupt",
            125,
            2,
            1.6,
            90.3,
            "K8sHpaPodDisruptRegressionCheck_pdb_min_available_Probe_031"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_032",
            "stabilization_window_zerodowntime",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "FinTechLedger_K8sHpaPodDisrupt",
            163,
            3,
            1.75,
            85.6,
            "K8sHpaPodDisruptZeroDowntime_stabilization_window_Probe_032"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_033",
            "topology_spread_staffreview",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "EdgeSecurity_K8sHpaPodDisrupt",
            205,
            4,
            1.9,
            79.7,
            "K8sHpaPodDisruptStaffReview_topology_spread_Probe_033"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_034",
            "readiness_probe_lag_edgeboundary",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "CorePlatform_K8sHpaPodDisrupt",
            190,
            5,
            2.05,
            71.0,
            "K8sHpaPodDisruptEdgeBoundary_readiness_probe_lag_Probe_034"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_035",
            "oom_limit_ratio_faultrecovery",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "AutonomousML_K8sHpaPodDisrupt",
            20,
            1,
            2.2,
            96.0,
            "K8sHpaPodDisruptFaultRecovery_oom_limit_ratio_Probe_035"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_036",
            "pdb_min_available_shardrebalance",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "StreamIngest_K8sHpaPodDisrupt",
            38,
            2,
            1.0,
            96.0,
            "K8sHpaPodDisruptShardRebalance_pdb_min_available_Probe_036"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_037",
            "stabilization_window_lockcontention",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "FinTechLedger_K8sHpaPodDisrupt",
            70,
            3,
            1.15,
            91.7,
            "K8sHpaPodDisruptLockContention_stabilization_window_Probe_037"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_038",
            "topology_spread_invariantaudit",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "EdgeSecurity_K8sHpaPodDisrupt",
            108,
            4,
            1.3,
            87.0,
            "K8sHpaPodDisruptInvariantAudit_topology_spread_Probe_038"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_039",
            "readiness_probe_lag_failoverdrill",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "CorePlatform_K8sHpaPodDisrupt",
            150,
            5,
            1.45,
            81.1,
            "K8sHpaPodDisruptFailoverDrill_readiness_probe_lag_Probe_039"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_040",
            "oom_limit_ratio_productiontrace",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "AutonomousML_K8sHpaPodDisrupt",
            220,
            1,
            1.6,
            72.4,
            "K8sHpaPodDisruptProductionTrace_oom_limit_ratio_Probe_040"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_041",
            "pdb_min_available_baseline",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "StreamIngest_K8sHpaPodDisrupt",
            50,
            2,
            1.75,
            91.0,
            "K8sHpaPodDisruptBaseline_pdb_min_available_Probe_041"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_042",
            "stabilization_window_streamingload",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "FinTechLedger_K8sHpaPodDisrupt",
            68,
            3,
            1.9,
            96.0,
            "K8sHpaPodDisruptStreamingLoad_stabilization_window_Probe_042"
        ));
        return batch;
    }

    private static List<K8sHpaPodDisruptScenarioSpec> loadPhaseThreeEntries() {
        List<K8sHpaPodDisruptScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_043",
            "topology_spread_productiontrace",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "RealTimeAds_K8sHpaPodDisrupt",
            133,
            4,
            2.05,
            89.8,
            "K8sHpaPodDisruptProductionTrace_topology_spread_Probe_043"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_044",
            "readiness_probe_lag_baseline",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "DistributedKV_K8sHpaPodDisrupt",
            175,
            5,
            2.2,
            83.9,
            "K8sHpaPodDisruptBaseline_readiness_probe_lag_Probe_044"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_045",
            "oom_limit_ratio_streamingload",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "CloudInfra_K8sHpaPodDisrupt",
            245,
            1,
            1.0,
            75.2,
            "K8sHpaPodDisruptStreamingLoad_oom_limit_ratio_Probe_045"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_046",
            "pdb_min_available_scaleout",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "HyperScaleDB_K8sHpaPodDisrupt",
            75,
            2,
            1.15,
            93.8,
            "K8sHpaPodDisruptScaleOut_pdb_min_available_Probe_046"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_047",
            "stabilization_window_latencybudget",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "DevProductivity_K8sHpaPodDisrupt",
            93,
            3,
            1.3,
            90.8,
            "K8sHpaPodDisruptLatencyBudget_stabilization_window_Probe_047"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_048",
            "topology_spread_memoryceiling",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "RealTimeAds_K8sHpaPodDisrupt",
            125,
            4,
            1.45,
            86.1,
            "K8sHpaPodDisruptMemoryCeiling_topology_spread_Probe_048"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_049",
            "readiness_probe_lag_regressioncheck",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "DistributedKV_K8sHpaPodDisrupt",
            163,
            5,
            1.6,
            91.2,
            "K8sHpaPodDisruptRegressionCheck_readiness_probe_lag_Probe_049"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_050",
            "oom_limit_ratio_zerodowntime",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "CloudInfra_K8sHpaPodDisrupt",
            205,
            1,
            1.75,
            85.3,
            "K8sHpaPodDisruptZeroDowntime_oom_limit_ratio_Probe_050"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_051",
            "pdb_min_available_staffreview",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "HyperScaleDB_K8sHpaPodDisrupt",
            190,
            2,
            1.9,
            76.6,
            "K8sHpaPodDisruptStaffReview_pdb_min_available_Probe_051"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_052",
            "stabilization_window_edgeboundary",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "DevProductivity_K8sHpaPodDisrupt",
            20,
            3,
            2.05,
            95.2,
            "K8sHpaPodDisruptEdgeBoundary_stabilization_window_Probe_052"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_053",
            "topology_spread_faultrecovery",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "RealTimeAds_K8sHpaPodDisrupt",
            38,
            4,
            2.2,
            92.2,
            "K8sHpaPodDisruptFaultRecovery_topology_spread_Probe_053"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_054",
            "readiness_probe_lag_shardrebalance",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "DistributedKV_K8sHpaPodDisrupt",
            70,
            5,
            1.0,
            87.5,
            "K8sHpaPodDisruptShardRebalance_readiness_probe_lag_Probe_054"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_055",
            "oom_limit_ratio_lockcontention",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "CloudInfra_K8sHpaPodDisrupt",
            108,
            1,
            1.15,
            82.8,
            "K8sHpaPodDisruptLockContention_oom_limit_ratio_Probe_055"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_056",
            "pdb_min_available_invariantaudit",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "HyperScaleDB_K8sHpaPodDisrupt",
            150,
            2,
            1.3,
            86.7,
            "K8sHpaPodDisruptInvariantAudit_pdb_min_available_Probe_056"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_057",
            "stabilization_window_failoverdrill",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "DevProductivity_K8sHpaPodDisrupt",
            220,
            3,
            1.45,
            78.0,
            "K8sHpaPodDisruptFailoverDrill_stabilization_window_Probe_057"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_058",
            "topology_spread_productiontrace",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "RealTimeAds_K8sHpaPodDisrupt",
            50,
            4,
            1.6,
            96.0,
            "K8sHpaPodDisruptProductionTrace_topology_spread_Probe_058"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_059",
            "readiness_probe_lag_baseline",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "DistributedKV_K8sHpaPodDisrupt",
            68,
            5,
            1.75,
            93.6,
            "K8sHpaPodDisruptBaseline_readiness_probe_lag_Probe_059"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_060",
            "oom_limit_ratio_streamingload",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "CloudInfra_K8sHpaPodDisrupt",
            100,
            1,
            1.9,
            88.9,
            "K8sHpaPodDisruptStreamingLoad_oom_limit_ratio_Probe_060"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_061",
            "pdb_min_available_scaleout",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "HyperScaleDB_K8sHpaPodDisrupt",
            138,
            2,
            2.05,
            84.2,
            "K8sHpaPodDisruptScaleOut_pdb_min_available_Probe_061"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_062",
            "stabilization_window_latencybudget",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "DevProductivity_K8sHpaPodDisrupt",
            180,
            3,
            2.2,
            78.3,
            "K8sHpaPodDisruptLatencyBudget_stabilization_window_Probe_062"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_063",
            "topology_spread_memoryceiling",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "RealTimeAds_K8sHpaPodDisrupt",
            250,
            4,
            1.0,
            79.4,
            "K8sHpaPodDisruptMemoryCeiling_topology_spread_Probe_063"
        ));
        return batch;
    }

    private static List<K8sHpaPodDisruptScenarioSpec> loadPhaseFourEntries() {
        List<K8sHpaPodDisruptScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_064",
            "readiness_probe_lag_scaleout",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "AutonomousML_K8sHpaPodDisrupt",
            93,
            5,
            1.15,
            96.0,
            "K8sHpaPodDisruptScaleOut_readiness_probe_lag_Probe_064"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_065",
            "oom_limit_ratio_latencybudget",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "StreamIngest_K8sHpaPodDisrupt",
            125,
            1,
            1.3,
            91.7,
            "K8sHpaPodDisruptLatencyBudget_oom_limit_ratio_Probe_065"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_066",
            "pdb_min_available_memoryceiling",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "FinTechLedger_K8sHpaPodDisrupt",
            163,
            2,
            1.45,
            87.0,
            "K8sHpaPodDisruptMemoryCeiling_pdb_min_available_Probe_066"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_067",
            "stabilization_window_regressioncheck",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "EdgeSecurity_K8sHpaPodDisrupt",
            205,
            3,
            1.6,
            81.1,
            "K8sHpaPodDisruptRegressionCheck_stabilization_window_Probe_067"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_068",
            "topology_spread_zerodowntime",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "CorePlatform_K8sHpaPodDisrupt",
            190,
            4,
            1.75,
            72.4,
            "K8sHpaPodDisruptZeroDowntime_topology_spread_Probe_068"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_069",
            "readiness_probe_lag_staffreview",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "AutonomousML_K8sHpaPodDisrupt",
            20,
            5,
            1.9,
            91.0,
            "K8sHpaPodDisruptStaffReview_readiness_probe_lag_Probe_069"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_070",
            "oom_limit_ratio_edgeboundary",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "StreamIngest_K8sHpaPodDisrupt",
            38,
            1,
            2.05,
            96.0,
            "K8sHpaPodDisruptEdgeBoundary_oom_limit_ratio_Probe_070"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_071",
            "pdb_min_available_faultrecovery",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "FinTechLedger_K8sHpaPodDisrupt",
            70,
            2,
            2.2,
            93.1,
            "K8sHpaPodDisruptFaultRecovery_pdb_min_available_Probe_071"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_072",
            "stabilization_window_shardrebalance",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "EdgeSecurity_K8sHpaPodDisrupt",
            108,
            3,
            1.0,
            88.4,
            "K8sHpaPodDisruptShardRebalance_stabilization_window_Probe_072"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_073",
            "topology_spread_lockcontention",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "CorePlatform_K8sHpaPodDisrupt",
            150,
            4,
            1.15,
            82.5,
            "K8sHpaPodDisruptLockContention_topology_spread_Probe_073"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_074",
            "readiness_probe_lag_invariantaudit",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "AutonomousML_K8sHpaPodDisrupt",
            220,
            5,
            1.3,
            73.8,
            "K8sHpaPodDisruptInvariantAudit_readiness_probe_lag_Probe_074"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_075",
            "oom_limit_ratio_failoverdrill",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "StreamIngest_K8sHpaPodDisrupt",
            50,
            1,
            1.45,
            92.4,
            "K8sHpaPodDisruptFailoverDrill_oom_limit_ratio_Probe_075"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_076",
            "pdb_min_available_productiontrace",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "FinTechLedger_K8sHpaPodDisrupt",
            68,
            2,
            1.6,
            89.4,
            "K8sHpaPodDisruptProductionTrace_pdb_min_available_Probe_076"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_077",
            "stabilization_window_baseline",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "EdgeSecurity_K8sHpaPodDisrupt",
            100,
            3,
            1.75,
            94.5,
            "K8sHpaPodDisruptBaseline_stabilization_window_Probe_077"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_078",
            "topology_spread_streamingload",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "CorePlatform_K8sHpaPodDisrupt",
            138,
            4,
            1.9,
            89.8,
            "K8sHpaPodDisruptStreamingLoad_topology_spread_Probe_078"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_079",
            "readiness_probe_lag_scaleout",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "AutonomousML_K8sHpaPodDisrupt",
            180,
            5,
            2.05,
            83.9,
            "K8sHpaPodDisruptScaleOut_readiness_probe_lag_Probe_079"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_080",
            "oom_limit_ratio_latencybudget",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "StreamIngest_K8sHpaPodDisrupt",
            250,
            1,
            2.2,
            75.2,
            "K8sHpaPodDisruptLatencyBudget_oom_limit_ratio_Probe_080"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_081",
            "pdb_min_available_memoryceiling",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "FinTechLedger_K8sHpaPodDisrupt",
            80,
            2,
            1.0,
            93.8,
            "K8sHpaPodDisruptMemoryCeiling_pdb_min_available_Probe_081"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_082",
            "stabilization_window_regressioncheck",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "EdgeSecurity_K8sHpaPodDisrupt",
            98,
            3,
            1.15,
            90.8,
            "K8sHpaPodDisruptRegressionCheck_stabilization_window_Probe_082"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_083",
            "topology_spread_zerodowntime",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "CorePlatform_K8sHpaPodDisrupt",
            130,
            4,
            1.3,
            86.1,
            "K8sHpaPodDisruptZeroDowntime_topology_spread_Probe_083"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_084",
            "readiness_probe_lag_staffreview",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "AutonomousML_K8sHpaPodDisrupt",
            168,
            5,
            1.45,
            91.2,
            "K8sHpaPodDisruptStaffReview_readiness_probe_lag_Probe_084"
        ));
        return batch;
    }

    private static List<K8sHpaPodDisruptScenarioSpec> loadPhaseFiveEntries() {
        List<K8sHpaPodDisruptScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_085",
            "oom_limit_ratio_regressioncheck",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "HyperScaleDB_K8sHpaPodDisrupt",
            190,
            1,
            1.6,
            78.0,
            "K8sHpaPodDisruptRegressionCheck_oom_limit_ratio_Probe_085"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_086",
            "pdb_min_available_zerodowntime",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "DevProductivity_K8sHpaPodDisrupt",
            20,
            2,
            1.75,
            96.0,
            "K8sHpaPodDisruptZeroDowntime_pdb_min_available_Probe_086"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_087",
            "stabilization_window_staffreview",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "RealTimeAds_K8sHpaPodDisrupt",
            38,
            3,
            1.9,
            93.6,
            "K8sHpaPodDisruptStaffReview_stabilization_window_Probe_087"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_088",
            "topology_spread_edgeboundary",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "DistributedKV_K8sHpaPodDisrupt",
            70,
            4,
            2.05,
            88.9,
            "K8sHpaPodDisruptEdgeBoundary_topology_spread_Probe_088"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_089",
            "readiness_probe_lag_faultrecovery",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "CloudInfra_K8sHpaPodDisrupt",
            108,
            5,
            2.2,
            84.2,
            "K8sHpaPodDisruptFaultRecovery_readiness_probe_lag_Probe_089"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_090",
            "oom_limit_ratio_shardrebalance",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "HyperScaleDB_K8sHpaPodDisrupt",
            150,
            1,
            1.0,
            78.3,
            "K8sHpaPodDisruptShardRebalance_oom_limit_ratio_Probe_090"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_091",
            "pdb_min_available_lockcontention",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "DevProductivity_K8sHpaPodDisrupt",
            220,
            2,
            1.15,
            79.4,
            "K8sHpaPodDisruptLockContention_pdb_min_available_Probe_091"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_092",
            "stabilization_window_invariantaudit",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "RealTimeAds_K8sHpaPodDisrupt",
            50,
            3,
            1.3,
            96.0,
            "K8sHpaPodDisruptInvariantAudit_stabilization_window_Probe_092"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_093",
            "topology_spread_failoverdrill",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "DistributedKV_K8sHpaPodDisrupt",
            68,
            4,
            1.45,
            95.0,
            "K8sHpaPodDisruptFailoverDrill_topology_spread_Probe_093"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_094",
            "readiness_probe_lag_productiontrace",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "CloudInfra_K8sHpaPodDisrupt",
            100,
            5,
            1.6,
            90.3,
            "K8sHpaPodDisruptProductionTrace_readiness_probe_lag_Probe_094"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_095",
            "oom_limit_ratio_baseline",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "HyperScaleDB_K8sHpaPodDisrupt",
            138,
            1,
            1.75,
            85.6,
            "K8sHpaPodDisruptBaseline_oom_limit_ratio_Probe_095"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_096",
            "pdb_min_available_streamingload",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "DevProductivity_K8sHpaPodDisrupt",
            180,
            2,
            1.9,
            79.7,
            "K8sHpaPodDisruptStreamingLoad_pdb_min_available_Probe_096"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_097",
            "stabilization_window_scaleout",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "RealTimeAds_K8sHpaPodDisrupt",
            250,
            3,
            2.05,
            71.0,
            "K8sHpaPodDisruptScaleOut_stabilization_window_Probe_097"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_098",
            "topology_spread_latencybudget",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "DistributedKV_K8sHpaPodDisrupt",
            80,
            4,
            2.2,
            96.0,
            "K8sHpaPodDisruptLatencyBudget_topology_spread_Probe_098"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_099",
            "readiness_probe_lag_memoryceiling",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "CloudInfra_K8sHpaPodDisrupt",
            98,
            5,
            1.0,
            96.0,
            "K8sHpaPodDisruptMemoryCeiling_readiness_probe_lag_Probe_099"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_100",
            "oom_limit_ratio_regressioncheck",
            "O_N_LINEAR_K8SHPAPODDISRUPT",
            "HyperScaleDB_K8sHpaPodDisrupt",
            130,
            1,
            1.15,
            91.7,
            "K8sHpaPodDisruptRegressionCheck_oom_limit_ratio_Probe_100"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_pdb_min_available_101",
            "pdb_min_available_zerodowntime",
            "O_N_LOG_N_K8SHPAPODDISRUPT",
            "DevProductivity_K8sHpaPodDisrupt",
            168,
            2,
            1.3,
            87.0,
            "K8sHpaPodDisruptZeroDowntime_pdb_min_available_Probe_101"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_stabilization_window_102",
            "stabilization_window_staffreview",
            "O_N_SQRT_N_K8SHPAPODDISRUPT",
            "RealTimeAds_K8sHpaPodDisrupt",
            125,
            3,
            1.45,
            81.1,
            "K8sHpaPodDisruptStaffReview_stabilization_window_Probe_102"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_topology_spread_103",
            "topology_spread_edgeboundary",
            "O_N_2_QUAD_K8SHPAPODDISRUPT",
            "DistributedKV_K8sHpaPodDisrupt",
            195,
            4,
            1.6,
            72.4,
            "K8sHpaPodDisruptEdgeBoundary_topology_spread_Probe_103"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_readiness_probe_lag_104",
            "readiness_probe_lag_faultrecovery",
            "O_1_CONST_K8SHPAPODDISRUPT",
            "CloudInfra_K8sHpaPodDisrupt",
            25,
            5,
            1.75,
            91.0,
            "K8sHpaPodDisruptFaultRecovery_readiness_probe_lag_Probe_104"
        ));
        batch.add(new K8sHpaPodDisruptScenarioSpec(
            "k8s_hpa_pod_disrupt_oom_limit_ratio_105",
            "oom_limit_ratio_shardrebalance",
            "O_LOG_N_K8SHPAPODDISRUPT",
            "HyperScaleDB_K8sHpaPodDisrupt",
            43,
            1,
            1.9,
            96.0,
            "K8sHpaPodDisruptShardRebalance_oom_limit_ratio_Probe_105"
        ));
        return batch;
    }

    public double computeK8sHpaPodDisruptPdbMinAvailableMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for K8sHpaPodDisrupt.pdb_min_available");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeK8sHpaPodDisruptStabilizationWindowMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for K8sHpaPodDisrupt.stabilization_window");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeK8sHpaPodDisruptTopologySpreadMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for K8sHpaPodDisrupt.topology_spread");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeK8sHpaPodDisruptReadinessProbeLagMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for K8sHpaPodDisrupt.readiness_probe_lag");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeK8sHpaPodDisruptOomLimitRatioMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for K8sHpaPodDisrupt.oom_limit_ratio");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
