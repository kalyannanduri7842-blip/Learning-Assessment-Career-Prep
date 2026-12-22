package com.skillforge.curriculum.linearpatterns;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class MonotonicStackSpanCurriculumModule {

    public record MonotonicStackSpanScenarioSpec(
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

    public record MonotonicStackSpanEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<MonotonicStackSpanScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, MonotonicStackSpanScenarioSpec> registryIndex = new LinkedHashMap<>();

    public MonotonicStackSpanCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<MonotonicStackSpanScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public MonotonicStackSpanEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<MonotonicStackSpanScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new MonotonicStackSpanEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<MonotonicStackSpanScenarioSpec> loadPhaseOneEntries() {
        List<MonotonicStackSpanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_001",
            "next_greater_edgeboundary",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "CloudInfra_MonotonicStackSpan",
            33,
            2,
            1.15,
            96.0,
            "MonotonicStackSpanEdgeBoundary_next_greater_Probe_001"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_002",
            "histogram_area_faultrecovery",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "HyperScaleDB_MonotonicStackSpan",
            65,
            3,
            1.3,
            91.7,
            "MonotonicStackSpanFaultRecovery_histogram_area_Probe_002"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_003",
            "trapping_rain_shardrebalance",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "DevProductivity_MonotonicStackSpan",
            103,
            4,
            1.45,
            87.0,
            "MonotonicStackSpanShardRebalance_trapping_rain_Probe_003"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_004",
            "subarray_min_sum_lockcontention",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "RealTimeAds_MonotonicStackSpan",
            145,
            5,
            1.6,
            81.1,
            "MonotonicStackSpanLockContention_subarray_min_sum_Probe_004"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_005",
            "stock_span_invariantaudit",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "DistributedKV_MonotonicStackSpan",
            215,
            1,
            1.75,
            72.4,
            "MonotonicStackSpanInvariantAudit_stock_span_Probe_005"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_006",
            "next_greater_failoverdrill",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "CloudInfra_MonotonicStackSpan",
            45,
            2,
            1.9,
            91.0,
            "MonotonicStackSpanFailoverDrill_next_greater_Probe_006"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_007",
            "histogram_area_productiontrace",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "HyperScaleDB_MonotonicStackSpan",
            63,
            3,
            2.05,
            96.0,
            "MonotonicStackSpanProductionTrace_histogram_area_Probe_007"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_008",
            "trapping_rain_baseline",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "DevProductivity_MonotonicStackSpan",
            95,
            4,
            2.2,
            93.1,
            "MonotonicStackSpanBaseline_trapping_rain_Probe_008"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_009",
            "subarray_min_sum_streamingload",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "RealTimeAds_MonotonicStackSpan",
            133,
            5,
            1.0,
            88.4,
            "MonotonicStackSpanStreamingLoad_subarray_min_sum_Probe_009"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_010",
            "stock_span_scaleout",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "DistributedKV_MonotonicStackSpan",
            175,
            1,
            1.15,
            82.5,
            "MonotonicStackSpanScaleOut_stock_span_Probe_010"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_011",
            "next_greater_latencybudget",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "CloudInfra_MonotonicStackSpan",
            245,
            2,
            1.3,
            73.8,
            "MonotonicStackSpanLatencyBudget_next_greater_Probe_011"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_012",
            "histogram_area_memoryceiling",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "HyperScaleDB_MonotonicStackSpan",
            75,
            3,
            1.45,
            92.4,
            "MonotonicStackSpanMemoryCeiling_histogram_area_Probe_012"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_013",
            "trapping_rain_regressioncheck",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "DevProductivity_MonotonicStackSpan",
            93,
            4,
            1.6,
            89.4,
            "MonotonicStackSpanRegressionCheck_trapping_rain_Probe_013"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_014",
            "subarray_min_sum_zerodowntime",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "RealTimeAds_MonotonicStackSpan",
            125,
            5,
            1.75,
            94.5,
            "MonotonicStackSpanZeroDowntime_subarray_min_sum_Probe_014"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_015",
            "stock_span_staffreview",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "DistributedKV_MonotonicStackSpan",
            163,
            1,
            1.9,
            89.8,
            "MonotonicStackSpanStaffReview_stock_span_Probe_015"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_016",
            "next_greater_edgeboundary",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "CloudInfra_MonotonicStackSpan",
            205,
            2,
            2.05,
            83.9,
            "MonotonicStackSpanEdgeBoundary_next_greater_Probe_016"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_017",
            "histogram_area_faultrecovery",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "HyperScaleDB_MonotonicStackSpan",
            190,
            3,
            2.2,
            75.2,
            "MonotonicStackSpanFaultRecovery_histogram_area_Probe_017"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_018",
            "trapping_rain_shardrebalance",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "DevProductivity_MonotonicStackSpan",
            20,
            4,
            1.0,
            93.8,
            "MonotonicStackSpanShardRebalance_trapping_rain_Probe_018"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_019",
            "subarray_min_sum_lockcontention",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "RealTimeAds_MonotonicStackSpan",
            38,
            5,
            1.15,
            90.8,
            "MonotonicStackSpanLockContention_subarray_min_sum_Probe_019"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_020",
            "stock_span_invariantaudit",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "DistributedKV_MonotonicStackSpan",
            70,
            1,
            1.3,
            86.1,
            "MonotonicStackSpanInvariantAudit_stock_span_Probe_020"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_021",
            "next_greater_failoverdrill",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "CloudInfra_MonotonicStackSpan",
            108,
            2,
            1.45,
            91.2,
            "MonotonicStackSpanFailoverDrill_next_greater_Probe_021"
        ));
        return batch;
    }

    private static List<MonotonicStackSpanScenarioSpec> loadPhaseTwoEntries() {
        List<MonotonicStackSpanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_022",
            "histogram_area_lockcontention",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "FinTechLedger_MonotonicStackSpan",
            215,
            3,
            1.6,
            78.0,
            "MonotonicStackSpanLockContention_histogram_area_Probe_022"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_023",
            "trapping_rain_invariantaudit",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "EdgeSecurity_MonotonicStackSpan",
            45,
            4,
            1.75,
            96.0,
            "MonotonicStackSpanInvariantAudit_trapping_rain_Probe_023"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_024",
            "subarray_min_sum_failoverdrill",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "CorePlatform_MonotonicStackSpan",
            63,
            5,
            1.9,
            93.6,
            "MonotonicStackSpanFailoverDrill_subarray_min_sum_Probe_024"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_025",
            "stock_span_productiontrace",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "AutonomousML_MonotonicStackSpan",
            95,
            1,
            2.05,
            88.9,
            "MonotonicStackSpanProductionTrace_stock_span_Probe_025"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_026",
            "next_greater_baseline",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "StreamIngest_MonotonicStackSpan",
            133,
            2,
            2.2,
            84.2,
            "MonotonicStackSpanBaseline_next_greater_Probe_026"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_027",
            "histogram_area_streamingload",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "FinTechLedger_MonotonicStackSpan",
            175,
            3,
            1.0,
            78.3,
            "MonotonicStackSpanStreamingLoad_histogram_area_Probe_027"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_028",
            "trapping_rain_scaleout",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "EdgeSecurity_MonotonicStackSpan",
            245,
            4,
            1.15,
            79.4,
            "MonotonicStackSpanScaleOut_trapping_rain_Probe_028"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_029",
            "subarray_min_sum_latencybudget",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "CorePlatform_MonotonicStackSpan",
            75,
            5,
            1.3,
            96.0,
            "MonotonicStackSpanLatencyBudget_subarray_min_sum_Probe_029"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_030",
            "stock_span_memoryceiling",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "AutonomousML_MonotonicStackSpan",
            93,
            1,
            1.45,
            95.0,
            "MonotonicStackSpanMemoryCeiling_stock_span_Probe_030"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_031",
            "next_greater_regressioncheck",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "StreamIngest_MonotonicStackSpan",
            125,
            2,
            1.6,
            90.3,
            "MonotonicStackSpanRegressionCheck_next_greater_Probe_031"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_032",
            "histogram_area_zerodowntime",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "FinTechLedger_MonotonicStackSpan",
            163,
            3,
            1.75,
            85.6,
            "MonotonicStackSpanZeroDowntime_histogram_area_Probe_032"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_033",
            "trapping_rain_staffreview",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "EdgeSecurity_MonotonicStackSpan",
            205,
            4,
            1.9,
            79.7,
            "MonotonicStackSpanStaffReview_trapping_rain_Probe_033"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_034",
            "subarray_min_sum_edgeboundary",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "CorePlatform_MonotonicStackSpan",
            190,
            5,
            2.05,
            71.0,
            "MonotonicStackSpanEdgeBoundary_subarray_min_sum_Probe_034"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_035",
            "stock_span_faultrecovery",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "AutonomousML_MonotonicStackSpan",
            20,
            1,
            2.2,
            96.0,
            "MonotonicStackSpanFaultRecovery_stock_span_Probe_035"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_036",
            "next_greater_shardrebalance",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "StreamIngest_MonotonicStackSpan",
            38,
            2,
            1.0,
            96.0,
            "MonotonicStackSpanShardRebalance_next_greater_Probe_036"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_037",
            "histogram_area_lockcontention",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "FinTechLedger_MonotonicStackSpan",
            70,
            3,
            1.15,
            91.7,
            "MonotonicStackSpanLockContention_histogram_area_Probe_037"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_038",
            "trapping_rain_invariantaudit",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "EdgeSecurity_MonotonicStackSpan",
            108,
            4,
            1.3,
            87.0,
            "MonotonicStackSpanInvariantAudit_trapping_rain_Probe_038"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_039",
            "subarray_min_sum_failoverdrill",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "CorePlatform_MonotonicStackSpan",
            150,
            5,
            1.45,
            81.1,
            "MonotonicStackSpanFailoverDrill_subarray_min_sum_Probe_039"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_040",
            "stock_span_productiontrace",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "AutonomousML_MonotonicStackSpan",
            220,
            1,
            1.6,
            72.4,
            "MonotonicStackSpanProductionTrace_stock_span_Probe_040"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_041",
            "next_greater_baseline",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "StreamIngest_MonotonicStackSpan",
            50,
            2,
            1.75,
            91.0,
            "MonotonicStackSpanBaseline_next_greater_Probe_041"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_042",
            "histogram_area_streamingload",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "FinTechLedger_MonotonicStackSpan",
            68,
            3,
            1.9,
            96.0,
            "MonotonicStackSpanStreamingLoad_histogram_area_Probe_042"
        ));
        return batch;
    }

    private static List<MonotonicStackSpanScenarioSpec> loadPhaseThreeEntries() {
        List<MonotonicStackSpanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_043",
            "trapping_rain_productiontrace",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "RealTimeAds_MonotonicStackSpan",
            133,
            4,
            2.05,
            89.8,
            "MonotonicStackSpanProductionTrace_trapping_rain_Probe_043"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_044",
            "subarray_min_sum_baseline",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "DistributedKV_MonotonicStackSpan",
            175,
            5,
            2.2,
            83.9,
            "MonotonicStackSpanBaseline_subarray_min_sum_Probe_044"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_045",
            "stock_span_streamingload",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "CloudInfra_MonotonicStackSpan",
            245,
            1,
            1.0,
            75.2,
            "MonotonicStackSpanStreamingLoad_stock_span_Probe_045"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_046",
            "next_greater_scaleout",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "HyperScaleDB_MonotonicStackSpan",
            75,
            2,
            1.15,
            93.8,
            "MonotonicStackSpanScaleOut_next_greater_Probe_046"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_047",
            "histogram_area_latencybudget",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "DevProductivity_MonotonicStackSpan",
            93,
            3,
            1.3,
            90.8,
            "MonotonicStackSpanLatencyBudget_histogram_area_Probe_047"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_048",
            "trapping_rain_memoryceiling",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "RealTimeAds_MonotonicStackSpan",
            125,
            4,
            1.45,
            86.1,
            "MonotonicStackSpanMemoryCeiling_trapping_rain_Probe_048"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_049",
            "subarray_min_sum_regressioncheck",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "DistributedKV_MonotonicStackSpan",
            163,
            5,
            1.6,
            91.2,
            "MonotonicStackSpanRegressionCheck_subarray_min_sum_Probe_049"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_050",
            "stock_span_zerodowntime",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "CloudInfra_MonotonicStackSpan",
            205,
            1,
            1.75,
            85.3,
            "MonotonicStackSpanZeroDowntime_stock_span_Probe_050"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_051",
            "next_greater_staffreview",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "HyperScaleDB_MonotonicStackSpan",
            190,
            2,
            1.9,
            76.6,
            "MonotonicStackSpanStaffReview_next_greater_Probe_051"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_052",
            "histogram_area_edgeboundary",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "DevProductivity_MonotonicStackSpan",
            20,
            3,
            2.05,
            95.2,
            "MonotonicStackSpanEdgeBoundary_histogram_area_Probe_052"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_053",
            "trapping_rain_faultrecovery",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "RealTimeAds_MonotonicStackSpan",
            38,
            4,
            2.2,
            92.2,
            "MonotonicStackSpanFaultRecovery_trapping_rain_Probe_053"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_054",
            "subarray_min_sum_shardrebalance",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "DistributedKV_MonotonicStackSpan",
            70,
            5,
            1.0,
            87.5,
            "MonotonicStackSpanShardRebalance_subarray_min_sum_Probe_054"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_055",
            "stock_span_lockcontention",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "CloudInfra_MonotonicStackSpan",
            108,
            1,
            1.15,
            82.8,
            "MonotonicStackSpanLockContention_stock_span_Probe_055"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_056",
            "next_greater_invariantaudit",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "HyperScaleDB_MonotonicStackSpan",
            150,
            2,
            1.3,
            86.7,
            "MonotonicStackSpanInvariantAudit_next_greater_Probe_056"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_057",
            "histogram_area_failoverdrill",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "DevProductivity_MonotonicStackSpan",
            220,
            3,
            1.45,
            78.0,
            "MonotonicStackSpanFailoverDrill_histogram_area_Probe_057"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_058",
            "trapping_rain_productiontrace",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "RealTimeAds_MonotonicStackSpan",
            50,
            4,
            1.6,
            96.0,
            "MonotonicStackSpanProductionTrace_trapping_rain_Probe_058"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_059",
            "subarray_min_sum_baseline",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "DistributedKV_MonotonicStackSpan",
            68,
            5,
            1.75,
            93.6,
            "MonotonicStackSpanBaseline_subarray_min_sum_Probe_059"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_060",
            "stock_span_streamingload",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "CloudInfra_MonotonicStackSpan",
            100,
            1,
            1.9,
            88.9,
            "MonotonicStackSpanStreamingLoad_stock_span_Probe_060"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_061",
            "next_greater_scaleout",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "HyperScaleDB_MonotonicStackSpan",
            138,
            2,
            2.05,
            84.2,
            "MonotonicStackSpanScaleOut_next_greater_Probe_061"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_062",
            "histogram_area_latencybudget",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "DevProductivity_MonotonicStackSpan",
            180,
            3,
            2.2,
            78.3,
            "MonotonicStackSpanLatencyBudget_histogram_area_Probe_062"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_063",
            "trapping_rain_memoryceiling",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "RealTimeAds_MonotonicStackSpan",
            250,
            4,
            1.0,
            79.4,
            "MonotonicStackSpanMemoryCeiling_trapping_rain_Probe_063"
        ));
        return batch;
    }

    private static List<MonotonicStackSpanScenarioSpec> loadPhaseFourEntries() {
        List<MonotonicStackSpanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_064",
            "subarray_min_sum_scaleout",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "AutonomousML_MonotonicStackSpan",
            93,
            5,
            1.15,
            96.0,
            "MonotonicStackSpanScaleOut_subarray_min_sum_Probe_064"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_065",
            "stock_span_latencybudget",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "StreamIngest_MonotonicStackSpan",
            125,
            1,
            1.3,
            91.7,
            "MonotonicStackSpanLatencyBudget_stock_span_Probe_065"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_066",
            "next_greater_memoryceiling",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "FinTechLedger_MonotonicStackSpan",
            163,
            2,
            1.45,
            87.0,
            "MonotonicStackSpanMemoryCeiling_next_greater_Probe_066"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_067",
            "histogram_area_regressioncheck",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "EdgeSecurity_MonotonicStackSpan",
            205,
            3,
            1.6,
            81.1,
            "MonotonicStackSpanRegressionCheck_histogram_area_Probe_067"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_068",
            "trapping_rain_zerodowntime",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "CorePlatform_MonotonicStackSpan",
            190,
            4,
            1.75,
            72.4,
            "MonotonicStackSpanZeroDowntime_trapping_rain_Probe_068"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_069",
            "subarray_min_sum_staffreview",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "AutonomousML_MonotonicStackSpan",
            20,
            5,
            1.9,
            91.0,
            "MonotonicStackSpanStaffReview_subarray_min_sum_Probe_069"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_070",
            "stock_span_edgeboundary",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "StreamIngest_MonotonicStackSpan",
            38,
            1,
            2.05,
            96.0,
            "MonotonicStackSpanEdgeBoundary_stock_span_Probe_070"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_071",
            "next_greater_faultrecovery",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "FinTechLedger_MonotonicStackSpan",
            70,
            2,
            2.2,
            93.1,
            "MonotonicStackSpanFaultRecovery_next_greater_Probe_071"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_072",
            "histogram_area_shardrebalance",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "EdgeSecurity_MonotonicStackSpan",
            108,
            3,
            1.0,
            88.4,
            "MonotonicStackSpanShardRebalance_histogram_area_Probe_072"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_073",
            "trapping_rain_lockcontention",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "CorePlatform_MonotonicStackSpan",
            150,
            4,
            1.15,
            82.5,
            "MonotonicStackSpanLockContention_trapping_rain_Probe_073"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_074",
            "subarray_min_sum_invariantaudit",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "AutonomousML_MonotonicStackSpan",
            220,
            5,
            1.3,
            73.8,
            "MonotonicStackSpanInvariantAudit_subarray_min_sum_Probe_074"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_075",
            "stock_span_failoverdrill",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "StreamIngest_MonotonicStackSpan",
            50,
            1,
            1.45,
            92.4,
            "MonotonicStackSpanFailoverDrill_stock_span_Probe_075"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_076",
            "next_greater_productiontrace",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "FinTechLedger_MonotonicStackSpan",
            68,
            2,
            1.6,
            89.4,
            "MonotonicStackSpanProductionTrace_next_greater_Probe_076"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_077",
            "histogram_area_baseline",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "EdgeSecurity_MonotonicStackSpan",
            100,
            3,
            1.75,
            94.5,
            "MonotonicStackSpanBaseline_histogram_area_Probe_077"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_078",
            "trapping_rain_streamingload",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "CorePlatform_MonotonicStackSpan",
            138,
            4,
            1.9,
            89.8,
            "MonotonicStackSpanStreamingLoad_trapping_rain_Probe_078"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_079",
            "subarray_min_sum_scaleout",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "AutonomousML_MonotonicStackSpan",
            180,
            5,
            2.05,
            83.9,
            "MonotonicStackSpanScaleOut_subarray_min_sum_Probe_079"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_080",
            "stock_span_latencybudget",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "StreamIngest_MonotonicStackSpan",
            250,
            1,
            2.2,
            75.2,
            "MonotonicStackSpanLatencyBudget_stock_span_Probe_080"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_081",
            "next_greater_memoryceiling",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "FinTechLedger_MonotonicStackSpan",
            80,
            2,
            1.0,
            93.8,
            "MonotonicStackSpanMemoryCeiling_next_greater_Probe_081"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_082",
            "histogram_area_regressioncheck",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "EdgeSecurity_MonotonicStackSpan",
            98,
            3,
            1.15,
            90.8,
            "MonotonicStackSpanRegressionCheck_histogram_area_Probe_082"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_083",
            "trapping_rain_zerodowntime",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "CorePlatform_MonotonicStackSpan",
            130,
            4,
            1.3,
            86.1,
            "MonotonicStackSpanZeroDowntime_trapping_rain_Probe_083"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_084",
            "subarray_min_sum_staffreview",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "AutonomousML_MonotonicStackSpan",
            168,
            5,
            1.45,
            91.2,
            "MonotonicStackSpanStaffReview_subarray_min_sum_Probe_084"
        ));
        return batch;
    }

    private static List<MonotonicStackSpanScenarioSpec> loadPhaseFiveEntries() {
        List<MonotonicStackSpanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_085",
            "stock_span_regressioncheck",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "HyperScaleDB_MonotonicStackSpan",
            190,
            1,
            1.6,
            78.0,
            "MonotonicStackSpanRegressionCheck_stock_span_Probe_085"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_086",
            "next_greater_zerodowntime",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "DevProductivity_MonotonicStackSpan",
            20,
            2,
            1.75,
            96.0,
            "MonotonicStackSpanZeroDowntime_next_greater_Probe_086"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_087",
            "histogram_area_staffreview",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "RealTimeAds_MonotonicStackSpan",
            38,
            3,
            1.9,
            93.6,
            "MonotonicStackSpanStaffReview_histogram_area_Probe_087"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_088",
            "trapping_rain_edgeboundary",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "DistributedKV_MonotonicStackSpan",
            70,
            4,
            2.05,
            88.9,
            "MonotonicStackSpanEdgeBoundary_trapping_rain_Probe_088"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_089",
            "subarray_min_sum_faultrecovery",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "CloudInfra_MonotonicStackSpan",
            108,
            5,
            2.2,
            84.2,
            "MonotonicStackSpanFaultRecovery_subarray_min_sum_Probe_089"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_090",
            "stock_span_shardrebalance",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "HyperScaleDB_MonotonicStackSpan",
            150,
            1,
            1.0,
            78.3,
            "MonotonicStackSpanShardRebalance_stock_span_Probe_090"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_091",
            "next_greater_lockcontention",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "DevProductivity_MonotonicStackSpan",
            220,
            2,
            1.15,
            79.4,
            "MonotonicStackSpanLockContention_next_greater_Probe_091"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_092",
            "histogram_area_invariantaudit",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "RealTimeAds_MonotonicStackSpan",
            50,
            3,
            1.3,
            96.0,
            "MonotonicStackSpanInvariantAudit_histogram_area_Probe_092"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_093",
            "trapping_rain_failoverdrill",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "DistributedKV_MonotonicStackSpan",
            68,
            4,
            1.45,
            95.0,
            "MonotonicStackSpanFailoverDrill_trapping_rain_Probe_093"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_094",
            "subarray_min_sum_productiontrace",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "CloudInfra_MonotonicStackSpan",
            100,
            5,
            1.6,
            90.3,
            "MonotonicStackSpanProductionTrace_subarray_min_sum_Probe_094"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_095",
            "stock_span_baseline",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "HyperScaleDB_MonotonicStackSpan",
            138,
            1,
            1.75,
            85.6,
            "MonotonicStackSpanBaseline_stock_span_Probe_095"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_096",
            "next_greater_streamingload",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "DevProductivity_MonotonicStackSpan",
            180,
            2,
            1.9,
            79.7,
            "MonotonicStackSpanStreamingLoad_next_greater_Probe_096"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_097",
            "histogram_area_scaleout",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "RealTimeAds_MonotonicStackSpan",
            250,
            3,
            2.05,
            71.0,
            "MonotonicStackSpanScaleOut_histogram_area_Probe_097"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_098",
            "trapping_rain_latencybudget",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "DistributedKV_MonotonicStackSpan",
            80,
            4,
            2.2,
            96.0,
            "MonotonicStackSpanLatencyBudget_trapping_rain_Probe_098"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_099",
            "subarray_min_sum_memoryceiling",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "CloudInfra_MonotonicStackSpan",
            98,
            5,
            1.0,
            96.0,
            "MonotonicStackSpanMemoryCeiling_subarray_min_sum_Probe_099"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_100",
            "stock_span_regressioncheck",
            "O_N_LINEAR_MONOTONICSTACKSPAN",
            "HyperScaleDB_MonotonicStackSpan",
            130,
            1,
            1.15,
            91.7,
            "MonotonicStackSpanRegressionCheck_stock_span_Probe_100"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_next_greater_101",
            "next_greater_zerodowntime",
            "O_N_LOG_N_MONOTONICSTACKSPAN",
            "DevProductivity_MonotonicStackSpan",
            168,
            2,
            1.3,
            87.0,
            "MonotonicStackSpanZeroDowntime_next_greater_Probe_101"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_histogram_area_102",
            "histogram_area_staffreview",
            "O_N_SQRT_N_MONOTONICSTACKSPAN",
            "RealTimeAds_MonotonicStackSpan",
            125,
            3,
            1.45,
            81.1,
            "MonotonicStackSpanStaffReview_histogram_area_Probe_102"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_trapping_rain_103",
            "trapping_rain_edgeboundary",
            "O_N_2_QUAD_MONOTONICSTACKSPAN",
            "DistributedKV_MonotonicStackSpan",
            195,
            4,
            1.6,
            72.4,
            "MonotonicStackSpanEdgeBoundary_trapping_rain_Probe_103"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_subarray_min_sum_104",
            "subarray_min_sum_faultrecovery",
            "O_1_CONST_MONOTONICSTACKSPAN",
            "CloudInfra_MonotonicStackSpan",
            25,
            5,
            1.75,
            91.0,
            "MonotonicStackSpanFaultRecovery_subarray_min_sum_Probe_104"
        ));
        batch.add(new MonotonicStackSpanScenarioSpec(
            "monotonic_stack_span_stock_span_105",
            "stock_span_shardrebalance",
            "O_LOG_N_MONOTONICSTACKSPAN",
            "HyperScaleDB_MonotonicStackSpan",
            43,
            1,
            1.9,
            96.0,
            "MonotonicStackSpanShardRebalance_stock_span_Probe_105"
        ));
        return batch;
    }

    public double computeMonotonicStackSpanNextGreaterMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MonotonicStackSpan.next_greater");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMonotonicStackSpanHistogramAreaMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MonotonicStackSpan.histogram_area");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMonotonicStackSpanTrappingRainMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MonotonicStackSpan.trapping_rain");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMonotonicStackSpanSubarrayMinSumMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MonotonicStackSpan.subarray_min_sum");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMonotonicStackSpanStockSpanMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MonotonicStackSpan.stock_span");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
