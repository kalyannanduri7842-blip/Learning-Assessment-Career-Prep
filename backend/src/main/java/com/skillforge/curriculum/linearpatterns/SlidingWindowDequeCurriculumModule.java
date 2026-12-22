package com.skillforge.curriculum.linearpatterns;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SlidingWindowDequeCurriculumModule {

    public record SlidingWindowDequeScenarioSpec(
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

    public record SlidingWindowDequeEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<SlidingWindowDequeScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, SlidingWindowDequeScenarioSpec> registryIndex = new LinkedHashMap<>();

    public SlidingWindowDequeCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<SlidingWindowDequeScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public SlidingWindowDequeEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<SlidingWindowDequeScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new SlidingWindowDequeEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<SlidingWindowDequeScenarioSpec> loadPhaseOneEntries() {
        List<SlidingWindowDequeScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_001",
            "deque_max_edgeboundary",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "CloudInfra_SlidingWindowDeque",
            33,
            2,
            1.15,
            96.0,
            "SlidingWindowDequeEdgeBoundary_deque_max_Probe_001"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_002",
            "at_most_k_distinct_faultrecovery",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "HyperScaleDB_SlidingWindowDeque",
            65,
            3,
            1.3,
            91.7,
            "SlidingWindowDequeFaultRecovery_at_most_k_distinct_Probe_002"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_003",
            "min_window_substr_shardrebalance",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "DevProductivity_SlidingWindowDeque",
            103,
            4,
            1.45,
            87.0,
            "SlidingWindowDequeShardRebalance_min_window_substr_Probe_003"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_004",
            "longest_no_repeat_lockcontention",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "RealTimeAds_SlidingWindowDeque",
            145,
            5,
            1.6,
            81.1,
            "SlidingWindowDequeLockContention_longest_no_repeat_Probe_004"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_005",
            "prefix_shrink_invariantaudit",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "DistributedKV_SlidingWindowDeque",
            215,
            1,
            1.75,
            72.4,
            "SlidingWindowDequeInvariantAudit_prefix_shrink_Probe_005"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_006",
            "deque_max_failoverdrill",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "CloudInfra_SlidingWindowDeque",
            45,
            2,
            1.9,
            91.0,
            "SlidingWindowDequeFailoverDrill_deque_max_Probe_006"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_007",
            "at_most_k_distinct_productiontrace",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "HyperScaleDB_SlidingWindowDeque",
            63,
            3,
            2.05,
            96.0,
            "SlidingWindowDequeProductionTrace_at_most_k_distinct_Probe_007"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_008",
            "min_window_substr_baseline",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "DevProductivity_SlidingWindowDeque",
            95,
            4,
            2.2,
            93.1,
            "SlidingWindowDequeBaseline_min_window_substr_Probe_008"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_009",
            "longest_no_repeat_streamingload",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "RealTimeAds_SlidingWindowDeque",
            133,
            5,
            1.0,
            88.4,
            "SlidingWindowDequeStreamingLoad_longest_no_repeat_Probe_009"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_010",
            "prefix_shrink_scaleout",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "DistributedKV_SlidingWindowDeque",
            175,
            1,
            1.15,
            82.5,
            "SlidingWindowDequeScaleOut_prefix_shrink_Probe_010"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_011",
            "deque_max_latencybudget",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "CloudInfra_SlidingWindowDeque",
            245,
            2,
            1.3,
            73.8,
            "SlidingWindowDequeLatencyBudget_deque_max_Probe_011"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_012",
            "at_most_k_distinct_memoryceiling",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "HyperScaleDB_SlidingWindowDeque",
            75,
            3,
            1.45,
            92.4,
            "SlidingWindowDequeMemoryCeiling_at_most_k_distinct_Probe_012"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_013",
            "min_window_substr_regressioncheck",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "DevProductivity_SlidingWindowDeque",
            93,
            4,
            1.6,
            89.4,
            "SlidingWindowDequeRegressionCheck_min_window_substr_Probe_013"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_014",
            "longest_no_repeat_zerodowntime",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "RealTimeAds_SlidingWindowDeque",
            125,
            5,
            1.75,
            94.5,
            "SlidingWindowDequeZeroDowntime_longest_no_repeat_Probe_014"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_015",
            "prefix_shrink_staffreview",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "DistributedKV_SlidingWindowDeque",
            163,
            1,
            1.9,
            89.8,
            "SlidingWindowDequeStaffReview_prefix_shrink_Probe_015"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_016",
            "deque_max_edgeboundary",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "CloudInfra_SlidingWindowDeque",
            205,
            2,
            2.05,
            83.9,
            "SlidingWindowDequeEdgeBoundary_deque_max_Probe_016"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_017",
            "at_most_k_distinct_faultrecovery",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "HyperScaleDB_SlidingWindowDeque",
            190,
            3,
            2.2,
            75.2,
            "SlidingWindowDequeFaultRecovery_at_most_k_distinct_Probe_017"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_018",
            "min_window_substr_shardrebalance",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "DevProductivity_SlidingWindowDeque",
            20,
            4,
            1.0,
            93.8,
            "SlidingWindowDequeShardRebalance_min_window_substr_Probe_018"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_019",
            "longest_no_repeat_lockcontention",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "RealTimeAds_SlidingWindowDeque",
            38,
            5,
            1.15,
            90.8,
            "SlidingWindowDequeLockContention_longest_no_repeat_Probe_019"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_020",
            "prefix_shrink_invariantaudit",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "DistributedKV_SlidingWindowDeque",
            70,
            1,
            1.3,
            86.1,
            "SlidingWindowDequeInvariantAudit_prefix_shrink_Probe_020"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_021",
            "deque_max_failoverdrill",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "CloudInfra_SlidingWindowDeque",
            108,
            2,
            1.45,
            91.2,
            "SlidingWindowDequeFailoverDrill_deque_max_Probe_021"
        ));
        return batch;
    }

    private static List<SlidingWindowDequeScenarioSpec> loadPhaseTwoEntries() {
        List<SlidingWindowDequeScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_022",
            "at_most_k_distinct_lockcontention",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "FinTechLedger_SlidingWindowDeque",
            215,
            3,
            1.6,
            78.0,
            "SlidingWindowDequeLockContention_at_most_k_distinct_Probe_022"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_023",
            "min_window_substr_invariantaudit",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "EdgeSecurity_SlidingWindowDeque",
            45,
            4,
            1.75,
            96.0,
            "SlidingWindowDequeInvariantAudit_min_window_substr_Probe_023"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_024",
            "longest_no_repeat_failoverdrill",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "CorePlatform_SlidingWindowDeque",
            63,
            5,
            1.9,
            93.6,
            "SlidingWindowDequeFailoverDrill_longest_no_repeat_Probe_024"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_025",
            "prefix_shrink_productiontrace",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "AutonomousML_SlidingWindowDeque",
            95,
            1,
            2.05,
            88.9,
            "SlidingWindowDequeProductionTrace_prefix_shrink_Probe_025"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_026",
            "deque_max_baseline",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "StreamIngest_SlidingWindowDeque",
            133,
            2,
            2.2,
            84.2,
            "SlidingWindowDequeBaseline_deque_max_Probe_026"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_027",
            "at_most_k_distinct_streamingload",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "FinTechLedger_SlidingWindowDeque",
            175,
            3,
            1.0,
            78.3,
            "SlidingWindowDequeStreamingLoad_at_most_k_distinct_Probe_027"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_028",
            "min_window_substr_scaleout",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "EdgeSecurity_SlidingWindowDeque",
            245,
            4,
            1.15,
            79.4,
            "SlidingWindowDequeScaleOut_min_window_substr_Probe_028"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_029",
            "longest_no_repeat_latencybudget",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "CorePlatform_SlidingWindowDeque",
            75,
            5,
            1.3,
            96.0,
            "SlidingWindowDequeLatencyBudget_longest_no_repeat_Probe_029"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_030",
            "prefix_shrink_memoryceiling",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "AutonomousML_SlidingWindowDeque",
            93,
            1,
            1.45,
            95.0,
            "SlidingWindowDequeMemoryCeiling_prefix_shrink_Probe_030"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_031",
            "deque_max_regressioncheck",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "StreamIngest_SlidingWindowDeque",
            125,
            2,
            1.6,
            90.3,
            "SlidingWindowDequeRegressionCheck_deque_max_Probe_031"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_032",
            "at_most_k_distinct_zerodowntime",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "FinTechLedger_SlidingWindowDeque",
            163,
            3,
            1.75,
            85.6,
            "SlidingWindowDequeZeroDowntime_at_most_k_distinct_Probe_032"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_033",
            "min_window_substr_staffreview",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "EdgeSecurity_SlidingWindowDeque",
            205,
            4,
            1.9,
            79.7,
            "SlidingWindowDequeStaffReview_min_window_substr_Probe_033"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_034",
            "longest_no_repeat_edgeboundary",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "CorePlatform_SlidingWindowDeque",
            190,
            5,
            2.05,
            71.0,
            "SlidingWindowDequeEdgeBoundary_longest_no_repeat_Probe_034"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_035",
            "prefix_shrink_faultrecovery",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "AutonomousML_SlidingWindowDeque",
            20,
            1,
            2.2,
            96.0,
            "SlidingWindowDequeFaultRecovery_prefix_shrink_Probe_035"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_036",
            "deque_max_shardrebalance",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "StreamIngest_SlidingWindowDeque",
            38,
            2,
            1.0,
            96.0,
            "SlidingWindowDequeShardRebalance_deque_max_Probe_036"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_037",
            "at_most_k_distinct_lockcontention",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "FinTechLedger_SlidingWindowDeque",
            70,
            3,
            1.15,
            91.7,
            "SlidingWindowDequeLockContention_at_most_k_distinct_Probe_037"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_038",
            "min_window_substr_invariantaudit",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "EdgeSecurity_SlidingWindowDeque",
            108,
            4,
            1.3,
            87.0,
            "SlidingWindowDequeInvariantAudit_min_window_substr_Probe_038"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_039",
            "longest_no_repeat_failoverdrill",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "CorePlatform_SlidingWindowDeque",
            150,
            5,
            1.45,
            81.1,
            "SlidingWindowDequeFailoverDrill_longest_no_repeat_Probe_039"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_040",
            "prefix_shrink_productiontrace",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "AutonomousML_SlidingWindowDeque",
            220,
            1,
            1.6,
            72.4,
            "SlidingWindowDequeProductionTrace_prefix_shrink_Probe_040"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_041",
            "deque_max_baseline",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "StreamIngest_SlidingWindowDeque",
            50,
            2,
            1.75,
            91.0,
            "SlidingWindowDequeBaseline_deque_max_Probe_041"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_042",
            "at_most_k_distinct_streamingload",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "FinTechLedger_SlidingWindowDeque",
            68,
            3,
            1.9,
            96.0,
            "SlidingWindowDequeStreamingLoad_at_most_k_distinct_Probe_042"
        ));
        return batch;
    }

    private static List<SlidingWindowDequeScenarioSpec> loadPhaseThreeEntries() {
        List<SlidingWindowDequeScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_043",
            "min_window_substr_productiontrace",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "RealTimeAds_SlidingWindowDeque",
            133,
            4,
            2.05,
            89.8,
            "SlidingWindowDequeProductionTrace_min_window_substr_Probe_043"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_044",
            "longest_no_repeat_baseline",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "DistributedKV_SlidingWindowDeque",
            175,
            5,
            2.2,
            83.9,
            "SlidingWindowDequeBaseline_longest_no_repeat_Probe_044"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_045",
            "prefix_shrink_streamingload",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "CloudInfra_SlidingWindowDeque",
            245,
            1,
            1.0,
            75.2,
            "SlidingWindowDequeStreamingLoad_prefix_shrink_Probe_045"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_046",
            "deque_max_scaleout",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "HyperScaleDB_SlidingWindowDeque",
            75,
            2,
            1.15,
            93.8,
            "SlidingWindowDequeScaleOut_deque_max_Probe_046"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_047",
            "at_most_k_distinct_latencybudget",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "DevProductivity_SlidingWindowDeque",
            93,
            3,
            1.3,
            90.8,
            "SlidingWindowDequeLatencyBudget_at_most_k_distinct_Probe_047"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_048",
            "min_window_substr_memoryceiling",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "RealTimeAds_SlidingWindowDeque",
            125,
            4,
            1.45,
            86.1,
            "SlidingWindowDequeMemoryCeiling_min_window_substr_Probe_048"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_049",
            "longest_no_repeat_regressioncheck",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "DistributedKV_SlidingWindowDeque",
            163,
            5,
            1.6,
            91.2,
            "SlidingWindowDequeRegressionCheck_longest_no_repeat_Probe_049"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_050",
            "prefix_shrink_zerodowntime",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "CloudInfra_SlidingWindowDeque",
            205,
            1,
            1.75,
            85.3,
            "SlidingWindowDequeZeroDowntime_prefix_shrink_Probe_050"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_051",
            "deque_max_staffreview",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "HyperScaleDB_SlidingWindowDeque",
            190,
            2,
            1.9,
            76.6,
            "SlidingWindowDequeStaffReview_deque_max_Probe_051"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_052",
            "at_most_k_distinct_edgeboundary",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "DevProductivity_SlidingWindowDeque",
            20,
            3,
            2.05,
            95.2,
            "SlidingWindowDequeEdgeBoundary_at_most_k_distinct_Probe_052"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_053",
            "min_window_substr_faultrecovery",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "RealTimeAds_SlidingWindowDeque",
            38,
            4,
            2.2,
            92.2,
            "SlidingWindowDequeFaultRecovery_min_window_substr_Probe_053"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_054",
            "longest_no_repeat_shardrebalance",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "DistributedKV_SlidingWindowDeque",
            70,
            5,
            1.0,
            87.5,
            "SlidingWindowDequeShardRebalance_longest_no_repeat_Probe_054"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_055",
            "prefix_shrink_lockcontention",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "CloudInfra_SlidingWindowDeque",
            108,
            1,
            1.15,
            82.8,
            "SlidingWindowDequeLockContention_prefix_shrink_Probe_055"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_056",
            "deque_max_invariantaudit",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "HyperScaleDB_SlidingWindowDeque",
            150,
            2,
            1.3,
            86.7,
            "SlidingWindowDequeInvariantAudit_deque_max_Probe_056"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_057",
            "at_most_k_distinct_failoverdrill",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "DevProductivity_SlidingWindowDeque",
            220,
            3,
            1.45,
            78.0,
            "SlidingWindowDequeFailoverDrill_at_most_k_distinct_Probe_057"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_058",
            "min_window_substr_productiontrace",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "RealTimeAds_SlidingWindowDeque",
            50,
            4,
            1.6,
            96.0,
            "SlidingWindowDequeProductionTrace_min_window_substr_Probe_058"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_059",
            "longest_no_repeat_baseline",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "DistributedKV_SlidingWindowDeque",
            68,
            5,
            1.75,
            93.6,
            "SlidingWindowDequeBaseline_longest_no_repeat_Probe_059"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_060",
            "prefix_shrink_streamingload",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "CloudInfra_SlidingWindowDeque",
            100,
            1,
            1.9,
            88.9,
            "SlidingWindowDequeStreamingLoad_prefix_shrink_Probe_060"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_061",
            "deque_max_scaleout",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "HyperScaleDB_SlidingWindowDeque",
            138,
            2,
            2.05,
            84.2,
            "SlidingWindowDequeScaleOut_deque_max_Probe_061"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_062",
            "at_most_k_distinct_latencybudget",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "DevProductivity_SlidingWindowDeque",
            180,
            3,
            2.2,
            78.3,
            "SlidingWindowDequeLatencyBudget_at_most_k_distinct_Probe_062"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_063",
            "min_window_substr_memoryceiling",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "RealTimeAds_SlidingWindowDeque",
            250,
            4,
            1.0,
            79.4,
            "SlidingWindowDequeMemoryCeiling_min_window_substr_Probe_063"
        ));
        return batch;
    }

    private static List<SlidingWindowDequeScenarioSpec> loadPhaseFourEntries() {
        List<SlidingWindowDequeScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_064",
            "longest_no_repeat_scaleout",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "AutonomousML_SlidingWindowDeque",
            93,
            5,
            1.15,
            96.0,
            "SlidingWindowDequeScaleOut_longest_no_repeat_Probe_064"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_065",
            "prefix_shrink_latencybudget",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "StreamIngest_SlidingWindowDeque",
            125,
            1,
            1.3,
            91.7,
            "SlidingWindowDequeLatencyBudget_prefix_shrink_Probe_065"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_066",
            "deque_max_memoryceiling",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "FinTechLedger_SlidingWindowDeque",
            163,
            2,
            1.45,
            87.0,
            "SlidingWindowDequeMemoryCeiling_deque_max_Probe_066"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_067",
            "at_most_k_distinct_regressioncheck",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "EdgeSecurity_SlidingWindowDeque",
            205,
            3,
            1.6,
            81.1,
            "SlidingWindowDequeRegressionCheck_at_most_k_distinct_Probe_067"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_068",
            "min_window_substr_zerodowntime",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "CorePlatform_SlidingWindowDeque",
            190,
            4,
            1.75,
            72.4,
            "SlidingWindowDequeZeroDowntime_min_window_substr_Probe_068"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_069",
            "longest_no_repeat_staffreview",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "AutonomousML_SlidingWindowDeque",
            20,
            5,
            1.9,
            91.0,
            "SlidingWindowDequeStaffReview_longest_no_repeat_Probe_069"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_070",
            "prefix_shrink_edgeboundary",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "StreamIngest_SlidingWindowDeque",
            38,
            1,
            2.05,
            96.0,
            "SlidingWindowDequeEdgeBoundary_prefix_shrink_Probe_070"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_071",
            "deque_max_faultrecovery",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "FinTechLedger_SlidingWindowDeque",
            70,
            2,
            2.2,
            93.1,
            "SlidingWindowDequeFaultRecovery_deque_max_Probe_071"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_072",
            "at_most_k_distinct_shardrebalance",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "EdgeSecurity_SlidingWindowDeque",
            108,
            3,
            1.0,
            88.4,
            "SlidingWindowDequeShardRebalance_at_most_k_distinct_Probe_072"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_073",
            "min_window_substr_lockcontention",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "CorePlatform_SlidingWindowDeque",
            150,
            4,
            1.15,
            82.5,
            "SlidingWindowDequeLockContention_min_window_substr_Probe_073"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_074",
            "longest_no_repeat_invariantaudit",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "AutonomousML_SlidingWindowDeque",
            220,
            5,
            1.3,
            73.8,
            "SlidingWindowDequeInvariantAudit_longest_no_repeat_Probe_074"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_075",
            "prefix_shrink_failoverdrill",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "StreamIngest_SlidingWindowDeque",
            50,
            1,
            1.45,
            92.4,
            "SlidingWindowDequeFailoverDrill_prefix_shrink_Probe_075"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_076",
            "deque_max_productiontrace",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "FinTechLedger_SlidingWindowDeque",
            68,
            2,
            1.6,
            89.4,
            "SlidingWindowDequeProductionTrace_deque_max_Probe_076"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_077",
            "at_most_k_distinct_baseline",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "EdgeSecurity_SlidingWindowDeque",
            100,
            3,
            1.75,
            94.5,
            "SlidingWindowDequeBaseline_at_most_k_distinct_Probe_077"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_078",
            "min_window_substr_streamingload",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "CorePlatform_SlidingWindowDeque",
            138,
            4,
            1.9,
            89.8,
            "SlidingWindowDequeStreamingLoad_min_window_substr_Probe_078"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_079",
            "longest_no_repeat_scaleout",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "AutonomousML_SlidingWindowDeque",
            180,
            5,
            2.05,
            83.9,
            "SlidingWindowDequeScaleOut_longest_no_repeat_Probe_079"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_080",
            "prefix_shrink_latencybudget",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "StreamIngest_SlidingWindowDeque",
            250,
            1,
            2.2,
            75.2,
            "SlidingWindowDequeLatencyBudget_prefix_shrink_Probe_080"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_081",
            "deque_max_memoryceiling",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "FinTechLedger_SlidingWindowDeque",
            80,
            2,
            1.0,
            93.8,
            "SlidingWindowDequeMemoryCeiling_deque_max_Probe_081"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_082",
            "at_most_k_distinct_regressioncheck",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "EdgeSecurity_SlidingWindowDeque",
            98,
            3,
            1.15,
            90.8,
            "SlidingWindowDequeRegressionCheck_at_most_k_distinct_Probe_082"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_083",
            "min_window_substr_zerodowntime",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "CorePlatform_SlidingWindowDeque",
            130,
            4,
            1.3,
            86.1,
            "SlidingWindowDequeZeroDowntime_min_window_substr_Probe_083"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_084",
            "longest_no_repeat_staffreview",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "AutonomousML_SlidingWindowDeque",
            168,
            5,
            1.45,
            91.2,
            "SlidingWindowDequeStaffReview_longest_no_repeat_Probe_084"
        ));
        return batch;
    }

    private static List<SlidingWindowDequeScenarioSpec> loadPhaseFiveEntries() {
        List<SlidingWindowDequeScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_085",
            "prefix_shrink_regressioncheck",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "HyperScaleDB_SlidingWindowDeque",
            190,
            1,
            1.6,
            78.0,
            "SlidingWindowDequeRegressionCheck_prefix_shrink_Probe_085"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_086",
            "deque_max_zerodowntime",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "DevProductivity_SlidingWindowDeque",
            20,
            2,
            1.75,
            96.0,
            "SlidingWindowDequeZeroDowntime_deque_max_Probe_086"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_087",
            "at_most_k_distinct_staffreview",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "RealTimeAds_SlidingWindowDeque",
            38,
            3,
            1.9,
            93.6,
            "SlidingWindowDequeStaffReview_at_most_k_distinct_Probe_087"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_088",
            "min_window_substr_edgeboundary",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "DistributedKV_SlidingWindowDeque",
            70,
            4,
            2.05,
            88.9,
            "SlidingWindowDequeEdgeBoundary_min_window_substr_Probe_088"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_089",
            "longest_no_repeat_faultrecovery",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "CloudInfra_SlidingWindowDeque",
            108,
            5,
            2.2,
            84.2,
            "SlidingWindowDequeFaultRecovery_longest_no_repeat_Probe_089"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_090",
            "prefix_shrink_shardrebalance",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "HyperScaleDB_SlidingWindowDeque",
            150,
            1,
            1.0,
            78.3,
            "SlidingWindowDequeShardRebalance_prefix_shrink_Probe_090"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_091",
            "deque_max_lockcontention",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "DevProductivity_SlidingWindowDeque",
            220,
            2,
            1.15,
            79.4,
            "SlidingWindowDequeLockContention_deque_max_Probe_091"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_092",
            "at_most_k_distinct_invariantaudit",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "RealTimeAds_SlidingWindowDeque",
            50,
            3,
            1.3,
            96.0,
            "SlidingWindowDequeInvariantAudit_at_most_k_distinct_Probe_092"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_093",
            "min_window_substr_failoverdrill",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "DistributedKV_SlidingWindowDeque",
            68,
            4,
            1.45,
            95.0,
            "SlidingWindowDequeFailoverDrill_min_window_substr_Probe_093"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_094",
            "longest_no_repeat_productiontrace",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "CloudInfra_SlidingWindowDeque",
            100,
            5,
            1.6,
            90.3,
            "SlidingWindowDequeProductionTrace_longest_no_repeat_Probe_094"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_095",
            "prefix_shrink_baseline",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "HyperScaleDB_SlidingWindowDeque",
            138,
            1,
            1.75,
            85.6,
            "SlidingWindowDequeBaseline_prefix_shrink_Probe_095"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_096",
            "deque_max_streamingload",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "DevProductivity_SlidingWindowDeque",
            180,
            2,
            1.9,
            79.7,
            "SlidingWindowDequeStreamingLoad_deque_max_Probe_096"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_097",
            "at_most_k_distinct_scaleout",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "RealTimeAds_SlidingWindowDeque",
            250,
            3,
            2.05,
            71.0,
            "SlidingWindowDequeScaleOut_at_most_k_distinct_Probe_097"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_098",
            "min_window_substr_latencybudget",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "DistributedKV_SlidingWindowDeque",
            80,
            4,
            2.2,
            96.0,
            "SlidingWindowDequeLatencyBudget_min_window_substr_Probe_098"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_099",
            "longest_no_repeat_memoryceiling",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "CloudInfra_SlidingWindowDeque",
            98,
            5,
            1.0,
            96.0,
            "SlidingWindowDequeMemoryCeiling_longest_no_repeat_Probe_099"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_100",
            "prefix_shrink_regressioncheck",
            "O_N_LINEAR_SLIDINGWINDOWDEQUE",
            "HyperScaleDB_SlidingWindowDeque",
            130,
            1,
            1.15,
            91.7,
            "SlidingWindowDequeRegressionCheck_prefix_shrink_Probe_100"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_deque_max_101",
            "deque_max_zerodowntime",
            "O_N_LOG_N_SLIDINGWINDOWDEQUE",
            "DevProductivity_SlidingWindowDeque",
            168,
            2,
            1.3,
            87.0,
            "SlidingWindowDequeZeroDowntime_deque_max_Probe_101"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_at_most_k_distinct_102",
            "at_most_k_distinct_staffreview",
            "O_N_SQRT_N_SLIDINGWINDOWDEQUE",
            "RealTimeAds_SlidingWindowDeque",
            125,
            3,
            1.45,
            81.1,
            "SlidingWindowDequeStaffReview_at_most_k_distinct_Probe_102"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_min_window_substr_103",
            "min_window_substr_edgeboundary",
            "O_N_2_QUAD_SLIDINGWINDOWDEQUE",
            "DistributedKV_SlidingWindowDeque",
            195,
            4,
            1.6,
            72.4,
            "SlidingWindowDequeEdgeBoundary_min_window_substr_Probe_103"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_longest_no_repeat_104",
            "longest_no_repeat_faultrecovery",
            "O_1_CONST_SLIDINGWINDOWDEQUE",
            "CloudInfra_SlidingWindowDeque",
            25,
            5,
            1.75,
            91.0,
            "SlidingWindowDequeFaultRecovery_longest_no_repeat_Probe_104"
        ));
        batch.add(new SlidingWindowDequeScenarioSpec(
            "sliding_window_deque_prefix_shrink_105",
            "prefix_shrink_shardrebalance",
            "O_LOG_N_SLIDINGWINDOWDEQUE",
            "HyperScaleDB_SlidingWindowDeque",
            43,
            1,
            1.9,
            96.0,
            "SlidingWindowDequeShardRebalance_prefix_shrink_Probe_105"
        ));
        return batch;
    }

    public double computeSlidingWindowDequeDequeMaxMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SlidingWindowDeque.deque_max");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSlidingWindowDequeAtMostKDistinctMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SlidingWindowDeque.at_most_k_distinct");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSlidingWindowDequeMinWindowSubstrMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SlidingWindowDeque.min_window_substr");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSlidingWindowDequeLongestNoRepeatMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SlidingWindowDeque.longest_no_repeat");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSlidingWindowDequePrefixShrinkMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SlidingWindowDeque.prefix_shrink");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
