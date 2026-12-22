package com.skillforge.curriculum.graphalgorithms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class KruskalDsuForestCurriculumModule {

    public record KruskalDsuForestScenarioSpec(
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

    public record KruskalDsuForestEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<KruskalDsuForestScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, KruskalDsuForestScenarioSpec> registryIndex = new LinkedHashMap<>();

    public KruskalDsuForestCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<KruskalDsuForestScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public KruskalDsuForestEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<KruskalDsuForestScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new KruskalDsuForestEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<KruskalDsuForestScenarioSpec> loadPhaseOneEntries() {
        List<KruskalDsuForestScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_001",
            "path_compression_edgeboundary",
            "O_LOG_N_KRUSKALDSUFOREST",
            "CloudInfra_KruskalDsuForest",
            33,
            2,
            1.15,
            96.0,
            "KruskalDsuForestEdgeBoundary_path_compression_Probe_001"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_002",
            "union_by_rank_faultrecovery",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "HyperScaleDB_KruskalDsuForest",
            65,
            3,
            1.3,
            91.7,
            "KruskalDsuForestFaultRecovery_union_by_rank_Probe_002"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_003",
            "mst_weight_shardrebalance",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "DevProductivity_KruskalDsuForest",
            103,
            4,
            1.45,
            87.0,
            "KruskalDsuForestShardRebalance_mst_weight_Probe_003"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_004",
            "second_best_mst_lockcontention",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "RealTimeAds_KruskalDsuForest",
            145,
            5,
            1.6,
            81.1,
            "KruskalDsuForestLockContention_second_best_mst_Probe_004"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_005",
            "offline_connectivity_invariantaudit",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "DistributedKV_KruskalDsuForest",
            215,
            1,
            1.75,
            72.4,
            "KruskalDsuForestInvariantAudit_offline_connectivity_Probe_005"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_006",
            "path_compression_failoverdrill",
            "O_1_CONST_KRUSKALDSUFOREST",
            "CloudInfra_KruskalDsuForest",
            45,
            2,
            1.9,
            91.0,
            "KruskalDsuForestFailoverDrill_path_compression_Probe_006"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_007",
            "union_by_rank_productiontrace",
            "O_LOG_N_KRUSKALDSUFOREST",
            "HyperScaleDB_KruskalDsuForest",
            63,
            3,
            2.05,
            96.0,
            "KruskalDsuForestProductionTrace_union_by_rank_Probe_007"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_008",
            "mst_weight_baseline",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "DevProductivity_KruskalDsuForest",
            95,
            4,
            2.2,
            93.1,
            "KruskalDsuForestBaseline_mst_weight_Probe_008"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_009",
            "second_best_mst_streamingload",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "RealTimeAds_KruskalDsuForest",
            133,
            5,
            1.0,
            88.4,
            "KruskalDsuForestStreamingLoad_second_best_mst_Probe_009"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_010",
            "offline_connectivity_scaleout",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "DistributedKV_KruskalDsuForest",
            175,
            1,
            1.15,
            82.5,
            "KruskalDsuForestScaleOut_offline_connectivity_Probe_010"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_011",
            "path_compression_latencybudget",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "CloudInfra_KruskalDsuForest",
            245,
            2,
            1.3,
            73.8,
            "KruskalDsuForestLatencyBudget_path_compression_Probe_011"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_012",
            "union_by_rank_memoryceiling",
            "O_1_CONST_KRUSKALDSUFOREST",
            "HyperScaleDB_KruskalDsuForest",
            75,
            3,
            1.45,
            92.4,
            "KruskalDsuForestMemoryCeiling_union_by_rank_Probe_012"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_013",
            "mst_weight_regressioncheck",
            "O_LOG_N_KRUSKALDSUFOREST",
            "DevProductivity_KruskalDsuForest",
            93,
            4,
            1.6,
            89.4,
            "KruskalDsuForestRegressionCheck_mst_weight_Probe_013"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_014",
            "second_best_mst_zerodowntime",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "RealTimeAds_KruskalDsuForest",
            125,
            5,
            1.75,
            94.5,
            "KruskalDsuForestZeroDowntime_second_best_mst_Probe_014"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_015",
            "offline_connectivity_staffreview",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "DistributedKV_KruskalDsuForest",
            163,
            1,
            1.9,
            89.8,
            "KruskalDsuForestStaffReview_offline_connectivity_Probe_015"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_016",
            "path_compression_edgeboundary",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "CloudInfra_KruskalDsuForest",
            205,
            2,
            2.05,
            83.9,
            "KruskalDsuForestEdgeBoundary_path_compression_Probe_016"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_017",
            "union_by_rank_faultrecovery",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "HyperScaleDB_KruskalDsuForest",
            190,
            3,
            2.2,
            75.2,
            "KruskalDsuForestFaultRecovery_union_by_rank_Probe_017"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_018",
            "mst_weight_shardrebalance",
            "O_1_CONST_KRUSKALDSUFOREST",
            "DevProductivity_KruskalDsuForest",
            20,
            4,
            1.0,
            93.8,
            "KruskalDsuForestShardRebalance_mst_weight_Probe_018"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_019",
            "second_best_mst_lockcontention",
            "O_LOG_N_KRUSKALDSUFOREST",
            "RealTimeAds_KruskalDsuForest",
            38,
            5,
            1.15,
            90.8,
            "KruskalDsuForestLockContention_second_best_mst_Probe_019"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_020",
            "offline_connectivity_invariantaudit",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "DistributedKV_KruskalDsuForest",
            70,
            1,
            1.3,
            86.1,
            "KruskalDsuForestInvariantAudit_offline_connectivity_Probe_020"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_021",
            "path_compression_failoverdrill",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "CloudInfra_KruskalDsuForest",
            108,
            2,
            1.45,
            91.2,
            "KruskalDsuForestFailoverDrill_path_compression_Probe_021"
        ));
        return batch;
    }

    private static List<KruskalDsuForestScenarioSpec> loadPhaseTwoEntries() {
        List<KruskalDsuForestScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_022",
            "union_by_rank_lockcontention",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "FinTechLedger_KruskalDsuForest",
            215,
            3,
            1.6,
            78.0,
            "KruskalDsuForestLockContention_union_by_rank_Probe_022"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_023",
            "mst_weight_invariantaudit",
            "O_1_CONST_KRUSKALDSUFOREST",
            "EdgeSecurity_KruskalDsuForest",
            45,
            4,
            1.75,
            96.0,
            "KruskalDsuForestInvariantAudit_mst_weight_Probe_023"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_024",
            "second_best_mst_failoverdrill",
            "O_LOG_N_KRUSKALDSUFOREST",
            "CorePlatform_KruskalDsuForest",
            63,
            5,
            1.9,
            93.6,
            "KruskalDsuForestFailoverDrill_second_best_mst_Probe_024"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_025",
            "offline_connectivity_productiontrace",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "AutonomousML_KruskalDsuForest",
            95,
            1,
            2.05,
            88.9,
            "KruskalDsuForestProductionTrace_offline_connectivity_Probe_025"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_026",
            "path_compression_baseline",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "StreamIngest_KruskalDsuForest",
            133,
            2,
            2.2,
            84.2,
            "KruskalDsuForestBaseline_path_compression_Probe_026"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_027",
            "union_by_rank_streamingload",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "FinTechLedger_KruskalDsuForest",
            175,
            3,
            1.0,
            78.3,
            "KruskalDsuForestStreamingLoad_union_by_rank_Probe_027"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_028",
            "mst_weight_scaleout",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "EdgeSecurity_KruskalDsuForest",
            245,
            4,
            1.15,
            79.4,
            "KruskalDsuForestScaleOut_mst_weight_Probe_028"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_029",
            "second_best_mst_latencybudget",
            "O_1_CONST_KRUSKALDSUFOREST",
            "CorePlatform_KruskalDsuForest",
            75,
            5,
            1.3,
            96.0,
            "KruskalDsuForestLatencyBudget_second_best_mst_Probe_029"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_030",
            "offline_connectivity_memoryceiling",
            "O_LOG_N_KRUSKALDSUFOREST",
            "AutonomousML_KruskalDsuForest",
            93,
            1,
            1.45,
            95.0,
            "KruskalDsuForestMemoryCeiling_offline_connectivity_Probe_030"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_031",
            "path_compression_regressioncheck",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "StreamIngest_KruskalDsuForest",
            125,
            2,
            1.6,
            90.3,
            "KruskalDsuForestRegressionCheck_path_compression_Probe_031"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_032",
            "union_by_rank_zerodowntime",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "FinTechLedger_KruskalDsuForest",
            163,
            3,
            1.75,
            85.6,
            "KruskalDsuForestZeroDowntime_union_by_rank_Probe_032"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_033",
            "mst_weight_staffreview",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "EdgeSecurity_KruskalDsuForest",
            205,
            4,
            1.9,
            79.7,
            "KruskalDsuForestStaffReview_mst_weight_Probe_033"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_034",
            "second_best_mst_edgeboundary",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "CorePlatform_KruskalDsuForest",
            190,
            5,
            2.05,
            71.0,
            "KruskalDsuForestEdgeBoundary_second_best_mst_Probe_034"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_035",
            "offline_connectivity_faultrecovery",
            "O_1_CONST_KRUSKALDSUFOREST",
            "AutonomousML_KruskalDsuForest",
            20,
            1,
            2.2,
            96.0,
            "KruskalDsuForestFaultRecovery_offline_connectivity_Probe_035"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_036",
            "path_compression_shardrebalance",
            "O_LOG_N_KRUSKALDSUFOREST",
            "StreamIngest_KruskalDsuForest",
            38,
            2,
            1.0,
            96.0,
            "KruskalDsuForestShardRebalance_path_compression_Probe_036"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_037",
            "union_by_rank_lockcontention",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "FinTechLedger_KruskalDsuForest",
            70,
            3,
            1.15,
            91.7,
            "KruskalDsuForestLockContention_union_by_rank_Probe_037"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_038",
            "mst_weight_invariantaudit",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "EdgeSecurity_KruskalDsuForest",
            108,
            4,
            1.3,
            87.0,
            "KruskalDsuForestInvariantAudit_mst_weight_Probe_038"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_039",
            "second_best_mst_failoverdrill",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "CorePlatform_KruskalDsuForest",
            150,
            5,
            1.45,
            81.1,
            "KruskalDsuForestFailoverDrill_second_best_mst_Probe_039"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_040",
            "offline_connectivity_productiontrace",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "AutonomousML_KruskalDsuForest",
            220,
            1,
            1.6,
            72.4,
            "KruskalDsuForestProductionTrace_offline_connectivity_Probe_040"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_041",
            "path_compression_baseline",
            "O_1_CONST_KRUSKALDSUFOREST",
            "StreamIngest_KruskalDsuForest",
            50,
            2,
            1.75,
            91.0,
            "KruskalDsuForestBaseline_path_compression_Probe_041"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_042",
            "union_by_rank_streamingload",
            "O_LOG_N_KRUSKALDSUFOREST",
            "FinTechLedger_KruskalDsuForest",
            68,
            3,
            1.9,
            96.0,
            "KruskalDsuForestStreamingLoad_union_by_rank_Probe_042"
        ));
        return batch;
    }

    private static List<KruskalDsuForestScenarioSpec> loadPhaseThreeEntries() {
        List<KruskalDsuForestScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_043",
            "mst_weight_productiontrace",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "RealTimeAds_KruskalDsuForest",
            133,
            4,
            2.05,
            89.8,
            "KruskalDsuForestProductionTrace_mst_weight_Probe_043"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_044",
            "second_best_mst_baseline",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "DistributedKV_KruskalDsuForest",
            175,
            5,
            2.2,
            83.9,
            "KruskalDsuForestBaseline_second_best_mst_Probe_044"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_045",
            "offline_connectivity_streamingload",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "CloudInfra_KruskalDsuForest",
            245,
            1,
            1.0,
            75.2,
            "KruskalDsuForestStreamingLoad_offline_connectivity_Probe_045"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_046",
            "path_compression_scaleout",
            "O_1_CONST_KRUSKALDSUFOREST",
            "HyperScaleDB_KruskalDsuForest",
            75,
            2,
            1.15,
            93.8,
            "KruskalDsuForestScaleOut_path_compression_Probe_046"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_047",
            "union_by_rank_latencybudget",
            "O_LOG_N_KRUSKALDSUFOREST",
            "DevProductivity_KruskalDsuForest",
            93,
            3,
            1.3,
            90.8,
            "KruskalDsuForestLatencyBudget_union_by_rank_Probe_047"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_048",
            "mst_weight_memoryceiling",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "RealTimeAds_KruskalDsuForest",
            125,
            4,
            1.45,
            86.1,
            "KruskalDsuForestMemoryCeiling_mst_weight_Probe_048"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_049",
            "second_best_mst_regressioncheck",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "DistributedKV_KruskalDsuForest",
            163,
            5,
            1.6,
            91.2,
            "KruskalDsuForestRegressionCheck_second_best_mst_Probe_049"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_050",
            "offline_connectivity_zerodowntime",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "CloudInfra_KruskalDsuForest",
            205,
            1,
            1.75,
            85.3,
            "KruskalDsuForestZeroDowntime_offline_connectivity_Probe_050"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_051",
            "path_compression_staffreview",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "HyperScaleDB_KruskalDsuForest",
            190,
            2,
            1.9,
            76.6,
            "KruskalDsuForestStaffReview_path_compression_Probe_051"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_052",
            "union_by_rank_edgeboundary",
            "O_1_CONST_KRUSKALDSUFOREST",
            "DevProductivity_KruskalDsuForest",
            20,
            3,
            2.05,
            95.2,
            "KruskalDsuForestEdgeBoundary_union_by_rank_Probe_052"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_053",
            "mst_weight_faultrecovery",
            "O_LOG_N_KRUSKALDSUFOREST",
            "RealTimeAds_KruskalDsuForest",
            38,
            4,
            2.2,
            92.2,
            "KruskalDsuForestFaultRecovery_mst_weight_Probe_053"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_054",
            "second_best_mst_shardrebalance",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "DistributedKV_KruskalDsuForest",
            70,
            5,
            1.0,
            87.5,
            "KruskalDsuForestShardRebalance_second_best_mst_Probe_054"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_055",
            "offline_connectivity_lockcontention",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "CloudInfra_KruskalDsuForest",
            108,
            1,
            1.15,
            82.8,
            "KruskalDsuForestLockContention_offline_connectivity_Probe_055"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_056",
            "path_compression_invariantaudit",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "HyperScaleDB_KruskalDsuForest",
            150,
            2,
            1.3,
            86.7,
            "KruskalDsuForestInvariantAudit_path_compression_Probe_056"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_057",
            "union_by_rank_failoverdrill",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "DevProductivity_KruskalDsuForest",
            220,
            3,
            1.45,
            78.0,
            "KruskalDsuForestFailoverDrill_union_by_rank_Probe_057"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_058",
            "mst_weight_productiontrace",
            "O_1_CONST_KRUSKALDSUFOREST",
            "RealTimeAds_KruskalDsuForest",
            50,
            4,
            1.6,
            96.0,
            "KruskalDsuForestProductionTrace_mst_weight_Probe_058"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_059",
            "second_best_mst_baseline",
            "O_LOG_N_KRUSKALDSUFOREST",
            "DistributedKV_KruskalDsuForest",
            68,
            5,
            1.75,
            93.6,
            "KruskalDsuForestBaseline_second_best_mst_Probe_059"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_060",
            "offline_connectivity_streamingload",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "CloudInfra_KruskalDsuForest",
            100,
            1,
            1.9,
            88.9,
            "KruskalDsuForestStreamingLoad_offline_connectivity_Probe_060"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_061",
            "path_compression_scaleout",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "HyperScaleDB_KruskalDsuForest",
            138,
            2,
            2.05,
            84.2,
            "KruskalDsuForestScaleOut_path_compression_Probe_061"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_062",
            "union_by_rank_latencybudget",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "DevProductivity_KruskalDsuForest",
            180,
            3,
            2.2,
            78.3,
            "KruskalDsuForestLatencyBudget_union_by_rank_Probe_062"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_063",
            "mst_weight_memoryceiling",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "RealTimeAds_KruskalDsuForest",
            250,
            4,
            1.0,
            79.4,
            "KruskalDsuForestMemoryCeiling_mst_weight_Probe_063"
        ));
        return batch;
    }

    private static List<KruskalDsuForestScenarioSpec> loadPhaseFourEntries() {
        List<KruskalDsuForestScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_064",
            "second_best_mst_scaleout",
            "O_LOG_N_KRUSKALDSUFOREST",
            "AutonomousML_KruskalDsuForest",
            93,
            5,
            1.15,
            96.0,
            "KruskalDsuForestScaleOut_second_best_mst_Probe_064"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_065",
            "offline_connectivity_latencybudget",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "StreamIngest_KruskalDsuForest",
            125,
            1,
            1.3,
            91.7,
            "KruskalDsuForestLatencyBudget_offline_connectivity_Probe_065"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_066",
            "path_compression_memoryceiling",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "FinTechLedger_KruskalDsuForest",
            163,
            2,
            1.45,
            87.0,
            "KruskalDsuForestMemoryCeiling_path_compression_Probe_066"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_067",
            "union_by_rank_regressioncheck",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "EdgeSecurity_KruskalDsuForest",
            205,
            3,
            1.6,
            81.1,
            "KruskalDsuForestRegressionCheck_union_by_rank_Probe_067"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_068",
            "mst_weight_zerodowntime",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "CorePlatform_KruskalDsuForest",
            190,
            4,
            1.75,
            72.4,
            "KruskalDsuForestZeroDowntime_mst_weight_Probe_068"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_069",
            "second_best_mst_staffreview",
            "O_1_CONST_KRUSKALDSUFOREST",
            "AutonomousML_KruskalDsuForest",
            20,
            5,
            1.9,
            91.0,
            "KruskalDsuForestStaffReview_second_best_mst_Probe_069"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_070",
            "offline_connectivity_edgeboundary",
            "O_LOG_N_KRUSKALDSUFOREST",
            "StreamIngest_KruskalDsuForest",
            38,
            1,
            2.05,
            96.0,
            "KruskalDsuForestEdgeBoundary_offline_connectivity_Probe_070"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_071",
            "path_compression_faultrecovery",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "FinTechLedger_KruskalDsuForest",
            70,
            2,
            2.2,
            93.1,
            "KruskalDsuForestFaultRecovery_path_compression_Probe_071"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_072",
            "union_by_rank_shardrebalance",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "EdgeSecurity_KruskalDsuForest",
            108,
            3,
            1.0,
            88.4,
            "KruskalDsuForestShardRebalance_union_by_rank_Probe_072"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_073",
            "mst_weight_lockcontention",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "CorePlatform_KruskalDsuForest",
            150,
            4,
            1.15,
            82.5,
            "KruskalDsuForestLockContention_mst_weight_Probe_073"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_074",
            "second_best_mst_invariantaudit",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "AutonomousML_KruskalDsuForest",
            220,
            5,
            1.3,
            73.8,
            "KruskalDsuForestInvariantAudit_second_best_mst_Probe_074"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_075",
            "offline_connectivity_failoverdrill",
            "O_1_CONST_KRUSKALDSUFOREST",
            "StreamIngest_KruskalDsuForest",
            50,
            1,
            1.45,
            92.4,
            "KruskalDsuForestFailoverDrill_offline_connectivity_Probe_075"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_076",
            "path_compression_productiontrace",
            "O_LOG_N_KRUSKALDSUFOREST",
            "FinTechLedger_KruskalDsuForest",
            68,
            2,
            1.6,
            89.4,
            "KruskalDsuForestProductionTrace_path_compression_Probe_076"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_077",
            "union_by_rank_baseline",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "EdgeSecurity_KruskalDsuForest",
            100,
            3,
            1.75,
            94.5,
            "KruskalDsuForestBaseline_union_by_rank_Probe_077"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_078",
            "mst_weight_streamingload",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "CorePlatform_KruskalDsuForest",
            138,
            4,
            1.9,
            89.8,
            "KruskalDsuForestStreamingLoad_mst_weight_Probe_078"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_079",
            "second_best_mst_scaleout",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "AutonomousML_KruskalDsuForest",
            180,
            5,
            2.05,
            83.9,
            "KruskalDsuForestScaleOut_second_best_mst_Probe_079"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_080",
            "offline_connectivity_latencybudget",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "StreamIngest_KruskalDsuForest",
            250,
            1,
            2.2,
            75.2,
            "KruskalDsuForestLatencyBudget_offline_connectivity_Probe_080"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_081",
            "path_compression_memoryceiling",
            "O_1_CONST_KRUSKALDSUFOREST",
            "FinTechLedger_KruskalDsuForest",
            80,
            2,
            1.0,
            93.8,
            "KruskalDsuForestMemoryCeiling_path_compression_Probe_081"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_082",
            "union_by_rank_regressioncheck",
            "O_LOG_N_KRUSKALDSUFOREST",
            "EdgeSecurity_KruskalDsuForest",
            98,
            3,
            1.15,
            90.8,
            "KruskalDsuForestRegressionCheck_union_by_rank_Probe_082"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_083",
            "mst_weight_zerodowntime",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "CorePlatform_KruskalDsuForest",
            130,
            4,
            1.3,
            86.1,
            "KruskalDsuForestZeroDowntime_mst_weight_Probe_083"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_084",
            "second_best_mst_staffreview",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "AutonomousML_KruskalDsuForest",
            168,
            5,
            1.45,
            91.2,
            "KruskalDsuForestStaffReview_second_best_mst_Probe_084"
        ));
        return batch;
    }

    private static List<KruskalDsuForestScenarioSpec> loadPhaseFiveEntries() {
        List<KruskalDsuForestScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_085",
            "offline_connectivity_regressioncheck",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "HyperScaleDB_KruskalDsuForest",
            190,
            1,
            1.6,
            78.0,
            "KruskalDsuForestRegressionCheck_offline_connectivity_Probe_085"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_086",
            "path_compression_zerodowntime",
            "O_1_CONST_KRUSKALDSUFOREST",
            "DevProductivity_KruskalDsuForest",
            20,
            2,
            1.75,
            96.0,
            "KruskalDsuForestZeroDowntime_path_compression_Probe_086"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_087",
            "union_by_rank_staffreview",
            "O_LOG_N_KRUSKALDSUFOREST",
            "RealTimeAds_KruskalDsuForest",
            38,
            3,
            1.9,
            93.6,
            "KruskalDsuForestStaffReview_union_by_rank_Probe_087"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_088",
            "mst_weight_edgeboundary",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "DistributedKV_KruskalDsuForest",
            70,
            4,
            2.05,
            88.9,
            "KruskalDsuForestEdgeBoundary_mst_weight_Probe_088"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_089",
            "second_best_mst_faultrecovery",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "CloudInfra_KruskalDsuForest",
            108,
            5,
            2.2,
            84.2,
            "KruskalDsuForestFaultRecovery_second_best_mst_Probe_089"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_090",
            "offline_connectivity_shardrebalance",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "HyperScaleDB_KruskalDsuForest",
            150,
            1,
            1.0,
            78.3,
            "KruskalDsuForestShardRebalance_offline_connectivity_Probe_090"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_091",
            "path_compression_lockcontention",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "DevProductivity_KruskalDsuForest",
            220,
            2,
            1.15,
            79.4,
            "KruskalDsuForestLockContention_path_compression_Probe_091"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_092",
            "union_by_rank_invariantaudit",
            "O_1_CONST_KRUSKALDSUFOREST",
            "RealTimeAds_KruskalDsuForest",
            50,
            3,
            1.3,
            96.0,
            "KruskalDsuForestInvariantAudit_union_by_rank_Probe_092"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_093",
            "mst_weight_failoverdrill",
            "O_LOG_N_KRUSKALDSUFOREST",
            "DistributedKV_KruskalDsuForest",
            68,
            4,
            1.45,
            95.0,
            "KruskalDsuForestFailoverDrill_mst_weight_Probe_093"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_094",
            "second_best_mst_productiontrace",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "CloudInfra_KruskalDsuForest",
            100,
            5,
            1.6,
            90.3,
            "KruskalDsuForestProductionTrace_second_best_mst_Probe_094"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_095",
            "offline_connectivity_baseline",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "HyperScaleDB_KruskalDsuForest",
            138,
            1,
            1.75,
            85.6,
            "KruskalDsuForestBaseline_offline_connectivity_Probe_095"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_096",
            "path_compression_streamingload",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "DevProductivity_KruskalDsuForest",
            180,
            2,
            1.9,
            79.7,
            "KruskalDsuForestStreamingLoad_path_compression_Probe_096"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_097",
            "union_by_rank_scaleout",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "RealTimeAds_KruskalDsuForest",
            250,
            3,
            2.05,
            71.0,
            "KruskalDsuForestScaleOut_union_by_rank_Probe_097"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_098",
            "mst_weight_latencybudget",
            "O_1_CONST_KRUSKALDSUFOREST",
            "DistributedKV_KruskalDsuForest",
            80,
            4,
            2.2,
            96.0,
            "KruskalDsuForestLatencyBudget_mst_weight_Probe_098"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_099",
            "second_best_mst_memoryceiling",
            "O_LOG_N_KRUSKALDSUFOREST",
            "CloudInfra_KruskalDsuForest",
            98,
            5,
            1.0,
            96.0,
            "KruskalDsuForestMemoryCeiling_second_best_mst_Probe_099"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_100",
            "offline_connectivity_regressioncheck",
            "O_N_LINEAR_KRUSKALDSUFOREST",
            "HyperScaleDB_KruskalDsuForest",
            130,
            1,
            1.15,
            91.7,
            "KruskalDsuForestRegressionCheck_offline_connectivity_Probe_100"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_path_compression_101",
            "path_compression_zerodowntime",
            "O_N_LOG_N_KRUSKALDSUFOREST",
            "DevProductivity_KruskalDsuForest",
            168,
            2,
            1.3,
            87.0,
            "KruskalDsuForestZeroDowntime_path_compression_Probe_101"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_union_by_rank_102",
            "union_by_rank_staffreview",
            "O_N_SQRT_N_KRUSKALDSUFOREST",
            "RealTimeAds_KruskalDsuForest",
            125,
            3,
            1.45,
            81.1,
            "KruskalDsuForestStaffReview_union_by_rank_Probe_102"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_mst_weight_103",
            "mst_weight_edgeboundary",
            "O_N_2_QUAD_KRUSKALDSUFOREST",
            "DistributedKV_KruskalDsuForest",
            195,
            4,
            1.6,
            72.4,
            "KruskalDsuForestEdgeBoundary_mst_weight_Probe_103"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_second_best_mst_104",
            "second_best_mst_faultrecovery",
            "O_1_CONST_KRUSKALDSUFOREST",
            "CloudInfra_KruskalDsuForest",
            25,
            5,
            1.75,
            91.0,
            "KruskalDsuForestFaultRecovery_second_best_mst_Probe_104"
        ));
        batch.add(new KruskalDsuForestScenarioSpec(
            "kruskal_dsu_forest_offline_connectivity_105",
            "offline_connectivity_shardrebalance",
            "O_LOG_N_KRUSKALDSUFOREST",
            "HyperScaleDB_KruskalDsuForest",
            43,
            1,
            1.9,
            96.0,
            "KruskalDsuForestShardRebalance_offline_connectivity_Probe_105"
        ));
        return batch;
    }

    public double computeKruskalDsuForestPathCompressionMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KruskalDsuForest.path_compression");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKruskalDsuForestUnionByRankMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KruskalDsuForest.union_by_rank");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKruskalDsuForestMstWeightMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KruskalDsuForest.mst_weight");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKruskalDsuForestSecondBestMstMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KruskalDsuForest.second_best_mst");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKruskalDsuForestOfflineConnectivityMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KruskalDsuForest.offline_connectivity");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
