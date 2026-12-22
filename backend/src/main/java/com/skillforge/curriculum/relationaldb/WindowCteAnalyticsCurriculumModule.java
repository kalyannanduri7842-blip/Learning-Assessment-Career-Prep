package com.skillforge.curriculum.relationaldb;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class WindowCteAnalyticsCurriculumModule {

    public record WindowCteAnalyticsScenarioSpec(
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

    public record WindowCteAnalyticsEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<WindowCteAnalyticsScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, WindowCteAnalyticsScenarioSpec> registryIndex = new LinkedHashMap<>();

    public WindowCteAnalyticsCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<WindowCteAnalyticsScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public WindowCteAnalyticsEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<WindowCteAnalyticsScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new WindowCteAnalyticsEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<WindowCteAnalyticsScenarioSpec> loadPhaseOneEntries() {
        List<WindowCteAnalyticsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_001",
            "dense_rank_frame_edgeboundary",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "CloudInfra_WindowCteAnalytics",
            33,
            2,
            1.15,
            96.0,
            "WindowCteAnalyticsEdgeBoundary_dense_rank_frame_Probe_001"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_002",
            "recursive_bom_cte_faultrecovery",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "HyperScaleDB_WindowCteAnalytics",
            65,
            3,
            1.3,
            91.7,
            "WindowCteAnalyticsFaultRecovery_recursive_bom_cte_Probe_002"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_003",
            "gaps_and_islands_shardrebalance",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "DevProductivity_WindowCteAnalytics",
            103,
            4,
            1.45,
            87.0,
            "WindowCteAnalyticsShardRebalance_gaps_and_islands_Probe_003"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_004",
            "rolling_median_lockcontention",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "RealTimeAds_WindowCteAnalytics",
            145,
            5,
            1.6,
            81.1,
            "WindowCteAnalyticsLockContention_rolling_median_Probe_004"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_005",
            "lateral_cross_invariantaudit",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "DistributedKV_WindowCteAnalytics",
            215,
            1,
            1.75,
            72.4,
            "WindowCteAnalyticsInvariantAudit_lateral_cross_Probe_005"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_006",
            "dense_rank_frame_failoverdrill",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "CloudInfra_WindowCteAnalytics",
            45,
            2,
            1.9,
            91.0,
            "WindowCteAnalyticsFailoverDrill_dense_rank_frame_Probe_006"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_007",
            "recursive_bom_cte_productiontrace",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "HyperScaleDB_WindowCteAnalytics",
            63,
            3,
            2.05,
            96.0,
            "WindowCteAnalyticsProductionTrace_recursive_bom_cte_Probe_007"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_008",
            "gaps_and_islands_baseline",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "DevProductivity_WindowCteAnalytics",
            95,
            4,
            2.2,
            93.1,
            "WindowCteAnalyticsBaseline_gaps_and_islands_Probe_008"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_009",
            "rolling_median_streamingload",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "RealTimeAds_WindowCteAnalytics",
            133,
            5,
            1.0,
            88.4,
            "WindowCteAnalyticsStreamingLoad_rolling_median_Probe_009"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_010",
            "lateral_cross_scaleout",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "DistributedKV_WindowCteAnalytics",
            175,
            1,
            1.15,
            82.5,
            "WindowCteAnalyticsScaleOut_lateral_cross_Probe_010"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_011",
            "dense_rank_frame_latencybudget",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "CloudInfra_WindowCteAnalytics",
            245,
            2,
            1.3,
            73.8,
            "WindowCteAnalyticsLatencyBudget_dense_rank_frame_Probe_011"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_012",
            "recursive_bom_cte_memoryceiling",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "HyperScaleDB_WindowCteAnalytics",
            75,
            3,
            1.45,
            92.4,
            "WindowCteAnalyticsMemoryCeiling_recursive_bom_cte_Probe_012"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_013",
            "gaps_and_islands_regressioncheck",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "DevProductivity_WindowCteAnalytics",
            93,
            4,
            1.6,
            89.4,
            "WindowCteAnalyticsRegressionCheck_gaps_and_islands_Probe_013"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_014",
            "rolling_median_zerodowntime",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "RealTimeAds_WindowCteAnalytics",
            125,
            5,
            1.75,
            94.5,
            "WindowCteAnalyticsZeroDowntime_rolling_median_Probe_014"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_015",
            "lateral_cross_staffreview",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "DistributedKV_WindowCteAnalytics",
            163,
            1,
            1.9,
            89.8,
            "WindowCteAnalyticsStaffReview_lateral_cross_Probe_015"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_016",
            "dense_rank_frame_edgeboundary",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "CloudInfra_WindowCteAnalytics",
            205,
            2,
            2.05,
            83.9,
            "WindowCteAnalyticsEdgeBoundary_dense_rank_frame_Probe_016"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_017",
            "recursive_bom_cte_faultrecovery",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "HyperScaleDB_WindowCteAnalytics",
            190,
            3,
            2.2,
            75.2,
            "WindowCteAnalyticsFaultRecovery_recursive_bom_cte_Probe_017"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_018",
            "gaps_and_islands_shardrebalance",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "DevProductivity_WindowCteAnalytics",
            20,
            4,
            1.0,
            93.8,
            "WindowCteAnalyticsShardRebalance_gaps_and_islands_Probe_018"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_019",
            "rolling_median_lockcontention",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "RealTimeAds_WindowCteAnalytics",
            38,
            5,
            1.15,
            90.8,
            "WindowCteAnalyticsLockContention_rolling_median_Probe_019"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_020",
            "lateral_cross_invariantaudit",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "DistributedKV_WindowCteAnalytics",
            70,
            1,
            1.3,
            86.1,
            "WindowCteAnalyticsInvariantAudit_lateral_cross_Probe_020"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_021",
            "dense_rank_frame_failoverdrill",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "CloudInfra_WindowCteAnalytics",
            108,
            2,
            1.45,
            91.2,
            "WindowCteAnalyticsFailoverDrill_dense_rank_frame_Probe_021"
        ));
        return batch;
    }

    private static List<WindowCteAnalyticsScenarioSpec> loadPhaseTwoEntries() {
        List<WindowCteAnalyticsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_022",
            "recursive_bom_cte_lockcontention",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "FinTechLedger_WindowCteAnalytics",
            215,
            3,
            1.6,
            78.0,
            "WindowCteAnalyticsLockContention_recursive_bom_cte_Probe_022"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_023",
            "gaps_and_islands_invariantaudit",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "EdgeSecurity_WindowCteAnalytics",
            45,
            4,
            1.75,
            96.0,
            "WindowCteAnalyticsInvariantAudit_gaps_and_islands_Probe_023"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_024",
            "rolling_median_failoverdrill",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "CorePlatform_WindowCteAnalytics",
            63,
            5,
            1.9,
            93.6,
            "WindowCteAnalyticsFailoverDrill_rolling_median_Probe_024"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_025",
            "lateral_cross_productiontrace",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "AutonomousML_WindowCteAnalytics",
            95,
            1,
            2.05,
            88.9,
            "WindowCteAnalyticsProductionTrace_lateral_cross_Probe_025"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_026",
            "dense_rank_frame_baseline",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "StreamIngest_WindowCteAnalytics",
            133,
            2,
            2.2,
            84.2,
            "WindowCteAnalyticsBaseline_dense_rank_frame_Probe_026"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_027",
            "recursive_bom_cte_streamingload",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "FinTechLedger_WindowCteAnalytics",
            175,
            3,
            1.0,
            78.3,
            "WindowCteAnalyticsStreamingLoad_recursive_bom_cte_Probe_027"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_028",
            "gaps_and_islands_scaleout",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "EdgeSecurity_WindowCteAnalytics",
            245,
            4,
            1.15,
            79.4,
            "WindowCteAnalyticsScaleOut_gaps_and_islands_Probe_028"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_029",
            "rolling_median_latencybudget",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "CorePlatform_WindowCteAnalytics",
            75,
            5,
            1.3,
            96.0,
            "WindowCteAnalyticsLatencyBudget_rolling_median_Probe_029"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_030",
            "lateral_cross_memoryceiling",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "AutonomousML_WindowCteAnalytics",
            93,
            1,
            1.45,
            95.0,
            "WindowCteAnalyticsMemoryCeiling_lateral_cross_Probe_030"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_031",
            "dense_rank_frame_regressioncheck",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "StreamIngest_WindowCteAnalytics",
            125,
            2,
            1.6,
            90.3,
            "WindowCteAnalyticsRegressionCheck_dense_rank_frame_Probe_031"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_032",
            "recursive_bom_cte_zerodowntime",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "FinTechLedger_WindowCteAnalytics",
            163,
            3,
            1.75,
            85.6,
            "WindowCteAnalyticsZeroDowntime_recursive_bom_cte_Probe_032"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_033",
            "gaps_and_islands_staffreview",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "EdgeSecurity_WindowCteAnalytics",
            205,
            4,
            1.9,
            79.7,
            "WindowCteAnalyticsStaffReview_gaps_and_islands_Probe_033"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_034",
            "rolling_median_edgeboundary",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "CorePlatform_WindowCteAnalytics",
            190,
            5,
            2.05,
            71.0,
            "WindowCteAnalyticsEdgeBoundary_rolling_median_Probe_034"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_035",
            "lateral_cross_faultrecovery",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "AutonomousML_WindowCteAnalytics",
            20,
            1,
            2.2,
            96.0,
            "WindowCteAnalyticsFaultRecovery_lateral_cross_Probe_035"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_036",
            "dense_rank_frame_shardrebalance",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "StreamIngest_WindowCteAnalytics",
            38,
            2,
            1.0,
            96.0,
            "WindowCteAnalyticsShardRebalance_dense_rank_frame_Probe_036"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_037",
            "recursive_bom_cte_lockcontention",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "FinTechLedger_WindowCteAnalytics",
            70,
            3,
            1.15,
            91.7,
            "WindowCteAnalyticsLockContention_recursive_bom_cte_Probe_037"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_038",
            "gaps_and_islands_invariantaudit",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "EdgeSecurity_WindowCteAnalytics",
            108,
            4,
            1.3,
            87.0,
            "WindowCteAnalyticsInvariantAudit_gaps_and_islands_Probe_038"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_039",
            "rolling_median_failoverdrill",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "CorePlatform_WindowCteAnalytics",
            150,
            5,
            1.45,
            81.1,
            "WindowCteAnalyticsFailoverDrill_rolling_median_Probe_039"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_040",
            "lateral_cross_productiontrace",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "AutonomousML_WindowCteAnalytics",
            220,
            1,
            1.6,
            72.4,
            "WindowCteAnalyticsProductionTrace_lateral_cross_Probe_040"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_041",
            "dense_rank_frame_baseline",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "StreamIngest_WindowCteAnalytics",
            50,
            2,
            1.75,
            91.0,
            "WindowCteAnalyticsBaseline_dense_rank_frame_Probe_041"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_042",
            "recursive_bom_cte_streamingload",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "FinTechLedger_WindowCteAnalytics",
            68,
            3,
            1.9,
            96.0,
            "WindowCteAnalyticsStreamingLoad_recursive_bom_cte_Probe_042"
        ));
        return batch;
    }

    private static List<WindowCteAnalyticsScenarioSpec> loadPhaseThreeEntries() {
        List<WindowCteAnalyticsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_043",
            "gaps_and_islands_productiontrace",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "RealTimeAds_WindowCteAnalytics",
            133,
            4,
            2.05,
            89.8,
            "WindowCteAnalyticsProductionTrace_gaps_and_islands_Probe_043"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_044",
            "rolling_median_baseline",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "DistributedKV_WindowCteAnalytics",
            175,
            5,
            2.2,
            83.9,
            "WindowCteAnalyticsBaseline_rolling_median_Probe_044"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_045",
            "lateral_cross_streamingload",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "CloudInfra_WindowCteAnalytics",
            245,
            1,
            1.0,
            75.2,
            "WindowCteAnalyticsStreamingLoad_lateral_cross_Probe_045"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_046",
            "dense_rank_frame_scaleout",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "HyperScaleDB_WindowCteAnalytics",
            75,
            2,
            1.15,
            93.8,
            "WindowCteAnalyticsScaleOut_dense_rank_frame_Probe_046"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_047",
            "recursive_bom_cte_latencybudget",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "DevProductivity_WindowCteAnalytics",
            93,
            3,
            1.3,
            90.8,
            "WindowCteAnalyticsLatencyBudget_recursive_bom_cte_Probe_047"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_048",
            "gaps_and_islands_memoryceiling",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "RealTimeAds_WindowCteAnalytics",
            125,
            4,
            1.45,
            86.1,
            "WindowCteAnalyticsMemoryCeiling_gaps_and_islands_Probe_048"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_049",
            "rolling_median_regressioncheck",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "DistributedKV_WindowCteAnalytics",
            163,
            5,
            1.6,
            91.2,
            "WindowCteAnalyticsRegressionCheck_rolling_median_Probe_049"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_050",
            "lateral_cross_zerodowntime",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "CloudInfra_WindowCteAnalytics",
            205,
            1,
            1.75,
            85.3,
            "WindowCteAnalyticsZeroDowntime_lateral_cross_Probe_050"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_051",
            "dense_rank_frame_staffreview",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "HyperScaleDB_WindowCteAnalytics",
            190,
            2,
            1.9,
            76.6,
            "WindowCteAnalyticsStaffReview_dense_rank_frame_Probe_051"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_052",
            "recursive_bom_cte_edgeboundary",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "DevProductivity_WindowCteAnalytics",
            20,
            3,
            2.05,
            95.2,
            "WindowCteAnalyticsEdgeBoundary_recursive_bom_cte_Probe_052"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_053",
            "gaps_and_islands_faultrecovery",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "RealTimeAds_WindowCteAnalytics",
            38,
            4,
            2.2,
            92.2,
            "WindowCteAnalyticsFaultRecovery_gaps_and_islands_Probe_053"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_054",
            "rolling_median_shardrebalance",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "DistributedKV_WindowCteAnalytics",
            70,
            5,
            1.0,
            87.5,
            "WindowCteAnalyticsShardRebalance_rolling_median_Probe_054"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_055",
            "lateral_cross_lockcontention",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "CloudInfra_WindowCteAnalytics",
            108,
            1,
            1.15,
            82.8,
            "WindowCteAnalyticsLockContention_lateral_cross_Probe_055"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_056",
            "dense_rank_frame_invariantaudit",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "HyperScaleDB_WindowCteAnalytics",
            150,
            2,
            1.3,
            86.7,
            "WindowCteAnalyticsInvariantAudit_dense_rank_frame_Probe_056"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_057",
            "recursive_bom_cte_failoverdrill",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "DevProductivity_WindowCteAnalytics",
            220,
            3,
            1.45,
            78.0,
            "WindowCteAnalyticsFailoverDrill_recursive_bom_cte_Probe_057"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_058",
            "gaps_and_islands_productiontrace",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "RealTimeAds_WindowCteAnalytics",
            50,
            4,
            1.6,
            96.0,
            "WindowCteAnalyticsProductionTrace_gaps_and_islands_Probe_058"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_059",
            "rolling_median_baseline",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "DistributedKV_WindowCteAnalytics",
            68,
            5,
            1.75,
            93.6,
            "WindowCteAnalyticsBaseline_rolling_median_Probe_059"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_060",
            "lateral_cross_streamingload",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "CloudInfra_WindowCteAnalytics",
            100,
            1,
            1.9,
            88.9,
            "WindowCteAnalyticsStreamingLoad_lateral_cross_Probe_060"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_061",
            "dense_rank_frame_scaleout",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "HyperScaleDB_WindowCteAnalytics",
            138,
            2,
            2.05,
            84.2,
            "WindowCteAnalyticsScaleOut_dense_rank_frame_Probe_061"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_062",
            "recursive_bom_cte_latencybudget",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "DevProductivity_WindowCteAnalytics",
            180,
            3,
            2.2,
            78.3,
            "WindowCteAnalyticsLatencyBudget_recursive_bom_cte_Probe_062"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_063",
            "gaps_and_islands_memoryceiling",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "RealTimeAds_WindowCteAnalytics",
            250,
            4,
            1.0,
            79.4,
            "WindowCteAnalyticsMemoryCeiling_gaps_and_islands_Probe_063"
        ));
        return batch;
    }

    private static List<WindowCteAnalyticsScenarioSpec> loadPhaseFourEntries() {
        List<WindowCteAnalyticsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_064",
            "rolling_median_scaleout",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "AutonomousML_WindowCteAnalytics",
            93,
            5,
            1.15,
            96.0,
            "WindowCteAnalyticsScaleOut_rolling_median_Probe_064"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_065",
            "lateral_cross_latencybudget",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "StreamIngest_WindowCteAnalytics",
            125,
            1,
            1.3,
            91.7,
            "WindowCteAnalyticsLatencyBudget_lateral_cross_Probe_065"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_066",
            "dense_rank_frame_memoryceiling",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "FinTechLedger_WindowCteAnalytics",
            163,
            2,
            1.45,
            87.0,
            "WindowCteAnalyticsMemoryCeiling_dense_rank_frame_Probe_066"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_067",
            "recursive_bom_cte_regressioncheck",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "EdgeSecurity_WindowCteAnalytics",
            205,
            3,
            1.6,
            81.1,
            "WindowCteAnalyticsRegressionCheck_recursive_bom_cte_Probe_067"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_068",
            "gaps_and_islands_zerodowntime",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "CorePlatform_WindowCteAnalytics",
            190,
            4,
            1.75,
            72.4,
            "WindowCteAnalyticsZeroDowntime_gaps_and_islands_Probe_068"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_069",
            "rolling_median_staffreview",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "AutonomousML_WindowCteAnalytics",
            20,
            5,
            1.9,
            91.0,
            "WindowCteAnalyticsStaffReview_rolling_median_Probe_069"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_070",
            "lateral_cross_edgeboundary",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "StreamIngest_WindowCteAnalytics",
            38,
            1,
            2.05,
            96.0,
            "WindowCteAnalyticsEdgeBoundary_lateral_cross_Probe_070"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_071",
            "dense_rank_frame_faultrecovery",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "FinTechLedger_WindowCteAnalytics",
            70,
            2,
            2.2,
            93.1,
            "WindowCteAnalyticsFaultRecovery_dense_rank_frame_Probe_071"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_072",
            "recursive_bom_cte_shardrebalance",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "EdgeSecurity_WindowCteAnalytics",
            108,
            3,
            1.0,
            88.4,
            "WindowCteAnalyticsShardRebalance_recursive_bom_cte_Probe_072"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_073",
            "gaps_and_islands_lockcontention",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "CorePlatform_WindowCteAnalytics",
            150,
            4,
            1.15,
            82.5,
            "WindowCteAnalyticsLockContention_gaps_and_islands_Probe_073"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_074",
            "rolling_median_invariantaudit",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "AutonomousML_WindowCteAnalytics",
            220,
            5,
            1.3,
            73.8,
            "WindowCteAnalyticsInvariantAudit_rolling_median_Probe_074"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_075",
            "lateral_cross_failoverdrill",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "StreamIngest_WindowCteAnalytics",
            50,
            1,
            1.45,
            92.4,
            "WindowCteAnalyticsFailoverDrill_lateral_cross_Probe_075"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_076",
            "dense_rank_frame_productiontrace",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "FinTechLedger_WindowCteAnalytics",
            68,
            2,
            1.6,
            89.4,
            "WindowCteAnalyticsProductionTrace_dense_rank_frame_Probe_076"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_077",
            "recursive_bom_cte_baseline",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "EdgeSecurity_WindowCteAnalytics",
            100,
            3,
            1.75,
            94.5,
            "WindowCteAnalyticsBaseline_recursive_bom_cte_Probe_077"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_078",
            "gaps_and_islands_streamingload",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "CorePlatform_WindowCteAnalytics",
            138,
            4,
            1.9,
            89.8,
            "WindowCteAnalyticsStreamingLoad_gaps_and_islands_Probe_078"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_079",
            "rolling_median_scaleout",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "AutonomousML_WindowCteAnalytics",
            180,
            5,
            2.05,
            83.9,
            "WindowCteAnalyticsScaleOut_rolling_median_Probe_079"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_080",
            "lateral_cross_latencybudget",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "StreamIngest_WindowCteAnalytics",
            250,
            1,
            2.2,
            75.2,
            "WindowCteAnalyticsLatencyBudget_lateral_cross_Probe_080"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_081",
            "dense_rank_frame_memoryceiling",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "FinTechLedger_WindowCteAnalytics",
            80,
            2,
            1.0,
            93.8,
            "WindowCteAnalyticsMemoryCeiling_dense_rank_frame_Probe_081"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_082",
            "recursive_bom_cte_regressioncheck",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "EdgeSecurity_WindowCteAnalytics",
            98,
            3,
            1.15,
            90.8,
            "WindowCteAnalyticsRegressionCheck_recursive_bom_cte_Probe_082"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_083",
            "gaps_and_islands_zerodowntime",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "CorePlatform_WindowCteAnalytics",
            130,
            4,
            1.3,
            86.1,
            "WindowCteAnalyticsZeroDowntime_gaps_and_islands_Probe_083"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_084",
            "rolling_median_staffreview",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "AutonomousML_WindowCteAnalytics",
            168,
            5,
            1.45,
            91.2,
            "WindowCteAnalyticsStaffReview_rolling_median_Probe_084"
        ));
        return batch;
    }

    private static List<WindowCteAnalyticsScenarioSpec> loadPhaseFiveEntries() {
        List<WindowCteAnalyticsScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_085",
            "lateral_cross_regressioncheck",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "HyperScaleDB_WindowCteAnalytics",
            190,
            1,
            1.6,
            78.0,
            "WindowCteAnalyticsRegressionCheck_lateral_cross_Probe_085"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_086",
            "dense_rank_frame_zerodowntime",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "DevProductivity_WindowCteAnalytics",
            20,
            2,
            1.75,
            96.0,
            "WindowCteAnalyticsZeroDowntime_dense_rank_frame_Probe_086"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_087",
            "recursive_bom_cte_staffreview",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "RealTimeAds_WindowCteAnalytics",
            38,
            3,
            1.9,
            93.6,
            "WindowCteAnalyticsStaffReview_recursive_bom_cte_Probe_087"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_088",
            "gaps_and_islands_edgeboundary",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "DistributedKV_WindowCteAnalytics",
            70,
            4,
            2.05,
            88.9,
            "WindowCteAnalyticsEdgeBoundary_gaps_and_islands_Probe_088"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_089",
            "rolling_median_faultrecovery",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "CloudInfra_WindowCteAnalytics",
            108,
            5,
            2.2,
            84.2,
            "WindowCteAnalyticsFaultRecovery_rolling_median_Probe_089"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_090",
            "lateral_cross_shardrebalance",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "HyperScaleDB_WindowCteAnalytics",
            150,
            1,
            1.0,
            78.3,
            "WindowCteAnalyticsShardRebalance_lateral_cross_Probe_090"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_091",
            "dense_rank_frame_lockcontention",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "DevProductivity_WindowCteAnalytics",
            220,
            2,
            1.15,
            79.4,
            "WindowCteAnalyticsLockContention_dense_rank_frame_Probe_091"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_092",
            "recursive_bom_cte_invariantaudit",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "RealTimeAds_WindowCteAnalytics",
            50,
            3,
            1.3,
            96.0,
            "WindowCteAnalyticsInvariantAudit_recursive_bom_cte_Probe_092"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_093",
            "gaps_and_islands_failoverdrill",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "DistributedKV_WindowCteAnalytics",
            68,
            4,
            1.45,
            95.0,
            "WindowCteAnalyticsFailoverDrill_gaps_and_islands_Probe_093"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_094",
            "rolling_median_productiontrace",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "CloudInfra_WindowCteAnalytics",
            100,
            5,
            1.6,
            90.3,
            "WindowCteAnalyticsProductionTrace_rolling_median_Probe_094"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_095",
            "lateral_cross_baseline",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "HyperScaleDB_WindowCteAnalytics",
            138,
            1,
            1.75,
            85.6,
            "WindowCteAnalyticsBaseline_lateral_cross_Probe_095"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_096",
            "dense_rank_frame_streamingload",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "DevProductivity_WindowCteAnalytics",
            180,
            2,
            1.9,
            79.7,
            "WindowCteAnalyticsStreamingLoad_dense_rank_frame_Probe_096"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_097",
            "recursive_bom_cte_scaleout",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "RealTimeAds_WindowCteAnalytics",
            250,
            3,
            2.05,
            71.0,
            "WindowCteAnalyticsScaleOut_recursive_bom_cte_Probe_097"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_098",
            "gaps_and_islands_latencybudget",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "DistributedKV_WindowCteAnalytics",
            80,
            4,
            2.2,
            96.0,
            "WindowCteAnalyticsLatencyBudget_gaps_and_islands_Probe_098"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_099",
            "rolling_median_memoryceiling",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "CloudInfra_WindowCteAnalytics",
            98,
            5,
            1.0,
            96.0,
            "WindowCteAnalyticsMemoryCeiling_rolling_median_Probe_099"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_100",
            "lateral_cross_regressioncheck",
            "O_N_LINEAR_WINDOWCTEANALYTICS",
            "HyperScaleDB_WindowCteAnalytics",
            130,
            1,
            1.15,
            91.7,
            "WindowCteAnalyticsRegressionCheck_lateral_cross_Probe_100"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_dense_rank_frame_101",
            "dense_rank_frame_zerodowntime",
            "O_N_LOG_N_WINDOWCTEANALYTICS",
            "DevProductivity_WindowCteAnalytics",
            168,
            2,
            1.3,
            87.0,
            "WindowCteAnalyticsZeroDowntime_dense_rank_frame_Probe_101"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_recursive_bom_cte_102",
            "recursive_bom_cte_staffreview",
            "O_N_SQRT_N_WINDOWCTEANALYTICS",
            "RealTimeAds_WindowCteAnalytics",
            125,
            3,
            1.45,
            81.1,
            "WindowCteAnalyticsStaffReview_recursive_bom_cte_Probe_102"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_gaps_and_islands_103",
            "gaps_and_islands_edgeboundary",
            "O_N_2_QUAD_WINDOWCTEANALYTICS",
            "DistributedKV_WindowCteAnalytics",
            195,
            4,
            1.6,
            72.4,
            "WindowCteAnalyticsEdgeBoundary_gaps_and_islands_Probe_103"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_rolling_median_104",
            "rolling_median_faultrecovery",
            "O_1_CONST_WINDOWCTEANALYTICS",
            "CloudInfra_WindowCteAnalytics",
            25,
            5,
            1.75,
            91.0,
            "WindowCteAnalyticsFaultRecovery_rolling_median_Probe_104"
        ));
        batch.add(new WindowCteAnalyticsScenarioSpec(
            "window_cte_analytics_lateral_cross_105",
            "lateral_cross_shardrebalance",
            "O_LOG_N_WINDOWCTEANALYTICS",
            "HyperScaleDB_WindowCteAnalytics",
            43,
            1,
            1.9,
            96.0,
            "WindowCteAnalyticsShardRebalance_lateral_cross_Probe_105"
        ));
        return batch;
    }

    public double computeWindowCteAnalyticsDenseRankFrameMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for WindowCteAnalytics.dense_rank_frame");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeWindowCteAnalyticsRecursiveBomCteMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for WindowCteAnalytics.recursive_bom_cte");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeWindowCteAnalyticsGapsAndIslandsMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for WindowCteAnalytics.gaps_and_islands");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeWindowCteAnalyticsRollingMedianMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for WindowCteAnalytics.rolling_median");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeWindowCteAnalyticsLateralCrossMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for WindowCteAnalytics.lateral_cross");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
