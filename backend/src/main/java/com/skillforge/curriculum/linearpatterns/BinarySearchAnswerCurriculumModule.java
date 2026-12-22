package com.skillforge.curriculum.linearpatterns;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class BinarySearchAnswerCurriculumModule {

    public record BinarySearchAnswerScenarioSpec(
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

    public record BinarySearchAnswerEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<BinarySearchAnswerScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, BinarySearchAnswerScenarioSpec> registryIndex = new LinkedHashMap<>();

    public BinarySearchAnswerCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<BinarySearchAnswerScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public BinarySearchAnswerEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<BinarySearchAnswerScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new BinarySearchAnswerEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<BinarySearchAnswerScenarioSpec> loadPhaseOneEntries() {
        List<BinarySearchAnswerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_001",
            "monotonic_predicate_edgeboundary",
            "O_LOG_N_BINARYSEARCHANSWER",
            "CloudInfra_BinarySearchAnswer",
            33,
            2,
            1.15,
            96.0,
            "BinarySearchAnswerEdgeBoundary_monotonic_predicate_Probe_001"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_002",
            "koko_speed_faultrecovery",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "HyperScaleDB_BinarySearchAnswer",
            65,
            3,
            1.3,
            91.7,
            "BinarySearchAnswerFaultRecovery_koko_speed_Probe_002"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_003",
            "split_array_sum_shardrebalance",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "DevProductivity_BinarySearchAnswer",
            103,
            4,
            1.45,
            87.0,
            "BinarySearchAnswerShardRebalance_split_array_sum_Probe_003"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_004",
            "median_two_sorted_lockcontention",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "RealTimeAds_BinarySearchAnswer",
            145,
            5,
            1.6,
            81.1,
            "BinarySearchAnswerLockContention_median_two_sorted_Probe_004"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_005",
            "precision_eps_invariantaudit",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "DistributedKV_BinarySearchAnswer",
            215,
            1,
            1.75,
            72.4,
            "BinarySearchAnswerInvariantAudit_precision_eps_Probe_005"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_006",
            "monotonic_predicate_failoverdrill",
            "O_1_CONST_BINARYSEARCHANSWER",
            "CloudInfra_BinarySearchAnswer",
            45,
            2,
            1.9,
            91.0,
            "BinarySearchAnswerFailoverDrill_monotonic_predicate_Probe_006"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_007",
            "koko_speed_productiontrace",
            "O_LOG_N_BINARYSEARCHANSWER",
            "HyperScaleDB_BinarySearchAnswer",
            63,
            3,
            2.05,
            96.0,
            "BinarySearchAnswerProductionTrace_koko_speed_Probe_007"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_008",
            "split_array_sum_baseline",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "DevProductivity_BinarySearchAnswer",
            95,
            4,
            2.2,
            93.1,
            "BinarySearchAnswerBaseline_split_array_sum_Probe_008"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_009",
            "median_two_sorted_streamingload",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "RealTimeAds_BinarySearchAnswer",
            133,
            5,
            1.0,
            88.4,
            "BinarySearchAnswerStreamingLoad_median_two_sorted_Probe_009"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_010",
            "precision_eps_scaleout",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "DistributedKV_BinarySearchAnswer",
            175,
            1,
            1.15,
            82.5,
            "BinarySearchAnswerScaleOut_precision_eps_Probe_010"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_011",
            "monotonic_predicate_latencybudget",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "CloudInfra_BinarySearchAnswer",
            245,
            2,
            1.3,
            73.8,
            "BinarySearchAnswerLatencyBudget_monotonic_predicate_Probe_011"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_012",
            "koko_speed_memoryceiling",
            "O_1_CONST_BINARYSEARCHANSWER",
            "HyperScaleDB_BinarySearchAnswer",
            75,
            3,
            1.45,
            92.4,
            "BinarySearchAnswerMemoryCeiling_koko_speed_Probe_012"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_013",
            "split_array_sum_regressioncheck",
            "O_LOG_N_BINARYSEARCHANSWER",
            "DevProductivity_BinarySearchAnswer",
            93,
            4,
            1.6,
            89.4,
            "BinarySearchAnswerRegressionCheck_split_array_sum_Probe_013"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_014",
            "median_two_sorted_zerodowntime",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "RealTimeAds_BinarySearchAnswer",
            125,
            5,
            1.75,
            94.5,
            "BinarySearchAnswerZeroDowntime_median_two_sorted_Probe_014"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_015",
            "precision_eps_staffreview",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "DistributedKV_BinarySearchAnswer",
            163,
            1,
            1.9,
            89.8,
            "BinarySearchAnswerStaffReview_precision_eps_Probe_015"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_016",
            "monotonic_predicate_edgeboundary",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "CloudInfra_BinarySearchAnswer",
            205,
            2,
            2.05,
            83.9,
            "BinarySearchAnswerEdgeBoundary_monotonic_predicate_Probe_016"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_017",
            "koko_speed_faultrecovery",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "HyperScaleDB_BinarySearchAnswer",
            190,
            3,
            2.2,
            75.2,
            "BinarySearchAnswerFaultRecovery_koko_speed_Probe_017"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_018",
            "split_array_sum_shardrebalance",
            "O_1_CONST_BINARYSEARCHANSWER",
            "DevProductivity_BinarySearchAnswer",
            20,
            4,
            1.0,
            93.8,
            "BinarySearchAnswerShardRebalance_split_array_sum_Probe_018"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_019",
            "median_two_sorted_lockcontention",
            "O_LOG_N_BINARYSEARCHANSWER",
            "RealTimeAds_BinarySearchAnswer",
            38,
            5,
            1.15,
            90.8,
            "BinarySearchAnswerLockContention_median_two_sorted_Probe_019"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_020",
            "precision_eps_invariantaudit",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "DistributedKV_BinarySearchAnswer",
            70,
            1,
            1.3,
            86.1,
            "BinarySearchAnswerInvariantAudit_precision_eps_Probe_020"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_021",
            "monotonic_predicate_failoverdrill",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "CloudInfra_BinarySearchAnswer",
            108,
            2,
            1.45,
            91.2,
            "BinarySearchAnswerFailoverDrill_monotonic_predicate_Probe_021"
        ));
        return batch;
    }

    private static List<BinarySearchAnswerScenarioSpec> loadPhaseTwoEntries() {
        List<BinarySearchAnswerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_022",
            "koko_speed_lockcontention",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "FinTechLedger_BinarySearchAnswer",
            215,
            3,
            1.6,
            78.0,
            "BinarySearchAnswerLockContention_koko_speed_Probe_022"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_023",
            "split_array_sum_invariantaudit",
            "O_1_CONST_BINARYSEARCHANSWER",
            "EdgeSecurity_BinarySearchAnswer",
            45,
            4,
            1.75,
            96.0,
            "BinarySearchAnswerInvariantAudit_split_array_sum_Probe_023"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_024",
            "median_two_sorted_failoverdrill",
            "O_LOG_N_BINARYSEARCHANSWER",
            "CorePlatform_BinarySearchAnswer",
            63,
            5,
            1.9,
            93.6,
            "BinarySearchAnswerFailoverDrill_median_two_sorted_Probe_024"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_025",
            "precision_eps_productiontrace",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "AutonomousML_BinarySearchAnswer",
            95,
            1,
            2.05,
            88.9,
            "BinarySearchAnswerProductionTrace_precision_eps_Probe_025"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_026",
            "monotonic_predicate_baseline",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "StreamIngest_BinarySearchAnswer",
            133,
            2,
            2.2,
            84.2,
            "BinarySearchAnswerBaseline_monotonic_predicate_Probe_026"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_027",
            "koko_speed_streamingload",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "FinTechLedger_BinarySearchAnswer",
            175,
            3,
            1.0,
            78.3,
            "BinarySearchAnswerStreamingLoad_koko_speed_Probe_027"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_028",
            "split_array_sum_scaleout",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "EdgeSecurity_BinarySearchAnswer",
            245,
            4,
            1.15,
            79.4,
            "BinarySearchAnswerScaleOut_split_array_sum_Probe_028"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_029",
            "median_two_sorted_latencybudget",
            "O_1_CONST_BINARYSEARCHANSWER",
            "CorePlatform_BinarySearchAnswer",
            75,
            5,
            1.3,
            96.0,
            "BinarySearchAnswerLatencyBudget_median_two_sorted_Probe_029"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_030",
            "precision_eps_memoryceiling",
            "O_LOG_N_BINARYSEARCHANSWER",
            "AutonomousML_BinarySearchAnswer",
            93,
            1,
            1.45,
            95.0,
            "BinarySearchAnswerMemoryCeiling_precision_eps_Probe_030"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_031",
            "monotonic_predicate_regressioncheck",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "StreamIngest_BinarySearchAnswer",
            125,
            2,
            1.6,
            90.3,
            "BinarySearchAnswerRegressionCheck_monotonic_predicate_Probe_031"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_032",
            "koko_speed_zerodowntime",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "FinTechLedger_BinarySearchAnswer",
            163,
            3,
            1.75,
            85.6,
            "BinarySearchAnswerZeroDowntime_koko_speed_Probe_032"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_033",
            "split_array_sum_staffreview",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "EdgeSecurity_BinarySearchAnswer",
            205,
            4,
            1.9,
            79.7,
            "BinarySearchAnswerStaffReview_split_array_sum_Probe_033"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_034",
            "median_two_sorted_edgeboundary",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "CorePlatform_BinarySearchAnswer",
            190,
            5,
            2.05,
            71.0,
            "BinarySearchAnswerEdgeBoundary_median_two_sorted_Probe_034"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_035",
            "precision_eps_faultrecovery",
            "O_1_CONST_BINARYSEARCHANSWER",
            "AutonomousML_BinarySearchAnswer",
            20,
            1,
            2.2,
            96.0,
            "BinarySearchAnswerFaultRecovery_precision_eps_Probe_035"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_036",
            "monotonic_predicate_shardrebalance",
            "O_LOG_N_BINARYSEARCHANSWER",
            "StreamIngest_BinarySearchAnswer",
            38,
            2,
            1.0,
            96.0,
            "BinarySearchAnswerShardRebalance_monotonic_predicate_Probe_036"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_037",
            "koko_speed_lockcontention",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "FinTechLedger_BinarySearchAnswer",
            70,
            3,
            1.15,
            91.7,
            "BinarySearchAnswerLockContention_koko_speed_Probe_037"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_038",
            "split_array_sum_invariantaudit",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "EdgeSecurity_BinarySearchAnswer",
            108,
            4,
            1.3,
            87.0,
            "BinarySearchAnswerInvariantAudit_split_array_sum_Probe_038"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_039",
            "median_two_sorted_failoverdrill",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "CorePlatform_BinarySearchAnswer",
            150,
            5,
            1.45,
            81.1,
            "BinarySearchAnswerFailoverDrill_median_two_sorted_Probe_039"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_040",
            "precision_eps_productiontrace",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "AutonomousML_BinarySearchAnswer",
            220,
            1,
            1.6,
            72.4,
            "BinarySearchAnswerProductionTrace_precision_eps_Probe_040"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_041",
            "monotonic_predicate_baseline",
            "O_1_CONST_BINARYSEARCHANSWER",
            "StreamIngest_BinarySearchAnswer",
            50,
            2,
            1.75,
            91.0,
            "BinarySearchAnswerBaseline_monotonic_predicate_Probe_041"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_042",
            "koko_speed_streamingload",
            "O_LOG_N_BINARYSEARCHANSWER",
            "FinTechLedger_BinarySearchAnswer",
            68,
            3,
            1.9,
            96.0,
            "BinarySearchAnswerStreamingLoad_koko_speed_Probe_042"
        ));
        return batch;
    }

    private static List<BinarySearchAnswerScenarioSpec> loadPhaseThreeEntries() {
        List<BinarySearchAnswerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_043",
            "split_array_sum_productiontrace",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "RealTimeAds_BinarySearchAnswer",
            133,
            4,
            2.05,
            89.8,
            "BinarySearchAnswerProductionTrace_split_array_sum_Probe_043"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_044",
            "median_two_sorted_baseline",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "DistributedKV_BinarySearchAnswer",
            175,
            5,
            2.2,
            83.9,
            "BinarySearchAnswerBaseline_median_two_sorted_Probe_044"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_045",
            "precision_eps_streamingload",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "CloudInfra_BinarySearchAnswer",
            245,
            1,
            1.0,
            75.2,
            "BinarySearchAnswerStreamingLoad_precision_eps_Probe_045"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_046",
            "monotonic_predicate_scaleout",
            "O_1_CONST_BINARYSEARCHANSWER",
            "HyperScaleDB_BinarySearchAnswer",
            75,
            2,
            1.15,
            93.8,
            "BinarySearchAnswerScaleOut_monotonic_predicate_Probe_046"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_047",
            "koko_speed_latencybudget",
            "O_LOG_N_BINARYSEARCHANSWER",
            "DevProductivity_BinarySearchAnswer",
            93,
            3,
            1.3,
            90.8,
            "BinarySearchAnswerLatencyBudget_koko_speed_Probe_047"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_048",
            "split_array_sum_memoryceiling",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "RealTimeAds_BinarySearchAnswer",
            125,
            4,
            1.45,
            86.1,
            "BinarySearchAnswerMemoryCeiling_split_array_sum_Probe_048"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_049",
            "median_two_sorted_regressioncheck",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "DistributedKV_BinarySearchAnswer",
            163,
            5,
            1.6,
            91.2,
            "BinarySearchAnswerRegressionCheck_median_two_sorted_Probe_049"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_050",
            "precision_eps_zerodowntime",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "CloudInfra_BinarySearchAnswer",
            205,
            1,
            1.75,
            85.3,
            "BinarySearchAnswerZeroDowntime_precision_eps_Probe_050"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_051",
            "monotonic_predicate_staffreview",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "HyperScaleDB_BinarySearchAnswer",
            190,
            2,
            1.9,
            76.6,
            "BinarySearchAnswerStaffReview_monotonic_predicate_Probe_051"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_052",
            "koko_speed_edgeboundary",
            "O_1_CONST_BINARYSEARCHANSWER",
            "DevProductivity_BinarySearchAnswer",
            20,
            3,
            2.05,
            95.2,
            "BinarySearchAnswerEdgeBoundary_koko_speed_Probe_052"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_053",
            "split_array_sum_faultrecovery",
            "O_LOG_N_BINARYSEARCHANSWER",
            "RealTimeAds_BinarySearchAnswer",
            38,
            4,
            2.2,
            92.2,
            "BinarySearchAnswerFaultRecovery_split_array_sum_Probe_053"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_054",
            "median_two_sorted_shardrebalance",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "DistributedKV_BinarySearchAnswer",
            70,
            5,
            1.0,
            87.5,
            "BinarySearchAnswerShardRebalance_median_two_sorted_Probe_054"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_055",
            "precision_eps_lockcontention",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "CloudInfra_BinarySearchAnswer",
            108,
            1,
            1.15,
            82.8,
            "BinarySearchAnswerLockContention_precision_eps_Probe_055"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_056",
            "monotonic_predicate_invariantaudit",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "HyperScaleDB_BinarySearchAnswer",
            150,
            2,
            1.3,
            86.7,
            "BinarySearchAnswerInvariantAudit_monotonic_predicate_Probe_056"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_057",
            "koko_speed_failoverdrill",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "DevProductivity_BinarySearchAnswer",
            220,
            3,
            1.45,
            78.0,
            "BinarySearchAnswerFailoverDrill_koko_speed_Probe_057"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_058",
            "split_array_sum_productiontrace",
            "O_1_CONST_BINARYSEARCHANSWER",
            "RealTimeAds_BinarySearchAnswer",
            50,
            4,
            1.6,
            96.0,
            "BinarySearchAnswerProductionTrace_split_array_sum_Probe_058"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_059",
            "median_two_sorted_baseline",
            "O_LOG_N_BINARYSEARCHANSWER",
            "DistributedKV_BinarySearchAnswer",
            68,
            5,
            1.75,
            93.6,
            "BinarySearchAnswerBaseline_median_two_sorted_Probe_059"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_060",
            "precision_eps_streamingload",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "CloudInfra_BinarySearchAnswer",
            100,
            1,
            1.9,
            88.9,
            "BinarySearchAnswerStreamingLoad_precision_eps_Probe_060"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_061",
            "monotonic_predicate_scaleout",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "HyperScaleDB_BinarySearchAnswer",
            138,
            2,
            2.05,
            84.2,
            "BinarySearchAnswerScaleOut_monotonic_predicate_Probe_061"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_062",
            "koko_speed_latencybudget",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "DevProductivity_BinarySearchAnswer",
            180,
            3,
            2.2,
            78.3,
            "BinarySearchAnswerLatencyBudget_koko_speed_Probe_062"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_063",
            "split_array_sum_memoryceiling",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "RealTimeAds_BinarySearchAnswer",
            250,
            4,
            1.0,
            79.4,
            "BinarySearchAnswerMemoryCeiling_split_array_sum_Probe_063"
        ));
        return batch;
    }

    private static List<BinarySearchAnswerScenarioSpec> loadPhaseFourEntries() {
        List<BinarySearchAnswerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_064",
            "median_two_sorted_scaleout",
            "O_LOG_N_BINARYSEARCHANSWER",
            "AutonomousML_BinarySearchAnswer",
            93,
            5,
            1.15,
            96.0,
            "BinarySearchAnswerScaleOut_median_two_sorted_Probe_064"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_065",
            "precision_eps_latencybudget",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "StreamIngest_BinarySearchAnswer",
            125,
            1,
            1.3,
            91.7,
            "BinarySearchAnswerLatencyBudget_precision_eps_Probe_065"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_066",
            "monotonic_predicate_memoryceiling",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "FinTechLedger_BinarySearchAnswer",
            163,
            2,
            1.45,
            87.0,
            "BinarySearchAnswerMemoryCeiling_monotonic_predicate_Probe_066"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_067",
            "koko_speed_regressioncheck",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "EdgeSecurity_BinarySearchAnswer",
            205,
            3,
            1.6,
            81.1,
            "BinarySearchAnswerRegressionCheck_koko_speed_Probe_067"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_068",
            "split_array_sum_zerodowntime",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "CorePlatform_BinarySearchAnswer",
            190,
            4,
            1.75,
            72.4,
            "BinarySearchAnswerZeroDowntime_split_array_sum_Probe_068"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_069",
            "median_two_sorted_staffreview",
            "O_1_CONST_BINARYSEARCHANSWER",
            "AutonomousML_BinarySearchAnswer",
            20,
            5,
            1.9,
            91.0,
            "BinarySearchAnswerStaffReview_median_two_sorted_Probe_069"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_070",
            "precision_eps_edgeboundary",
            "O_LOG_N_BINARYSEARCHANSWER",
            "StreamIngest_BinarySearchAnswer",
            38,
            1,
            2.05,
            96.0,
            "BinarySearchAnswerEdgeBoundary_precision_eps_Probe_070"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_071",
            "monotonic_predicate_faultrecovery",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "FinTechLedger_BinarySearchAnswer",
            70,
            2,
            2.2,
            93.1,
            "BinarySearchAnswerFaultRecovery_monotonic_predicate_Probe_071"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_072",
            "koko_speed_shardrebalance",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "EdgeSecurity_BinarySearchAnswer",
            108,
            3,
            1.0,
            88.4,
            "BinarySearchAnswerShardRebalance_koko_speed_Probe_072"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_073",
            "split_array_sum_lockcontention",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "CorePlatform_BinarySearchAnswer",
            150,
            4,
            1.15,
            82.5,
            "BinarySearchAnswerLockContention_split_array_sum_Probe_073"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_074",
            "median_two_sorted_invariantaudit",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "AutonomousML_BinarySearchAnswer",
            220,
            5,
            1.3,
            73.8,
            "BinarySearchAnswerInvariantAudit_median_two_sorted_Probe_074"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_075",
            "precision_eps_failoverdrill",
            "O_1_CONST_BINARYSEARCHANSWER",
            "StreamIngest_BinarySearchAnswer",
            50,
            1,
            1.45,
            92.4,
            "BinarySearchAnswerFailoverDrill_precision_eps_Probe_075"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_076",
            "monotonic_predicate_productiontrace",
            "O_LOG_N_BINARYSEARCHANSWER",
            "FinTechLedger_BinarySearchAnswer",
            68,
            2,
            1.6,
            89.4,
            "BinarySearchAnswerProductionTrace_monotonic_predicate_Probe_076"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_077",
            "koko_speed_baseline",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "EdgeSecurity_BinarySearchAnswer",
            100,
            3,
            1.75,
            94.5,
            "BinarySearchAnswerBaseline_koko_speed_Probe_077"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_078",
            "split_array_sum_streamingload",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "CorePlatform_BinarySearchAnswer",
            138,
            4,
            1.9,
            89.8,
            "BinarySearchAnswerStreamingLoad_split_array_sum_Probe_078"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_079",
            "median_two_sorted_scaleout",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "AutonomousML_BinarySearchAnswer",
            180,
            5,
            2.05,
            83.9,
            "BinarySearchAnswerScaleOut_median_two_sorted_Probe_079"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_080",
            "precision_eps_latencybudget",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "StreamIngest_BinarySearchAnswer",
            250,
            1,
            2.2,
            75.2,
            "BinarySearchAnswerLatencyBudget_precision_eps_Probe_080"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_081",
            "monotonic_predicate_memoryceiling",
            "O_1_CONST_BINARYSEARCHANSWER",
            "FinTechLedger_BinarySearchAnswer",
            80,
            2,
            1.0,
            93.8,
            "BinarySearchAnswerMemoryCeiling_monotonic_predicate_Probe_081"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_082",
            "koko_speed_regressioncheck",
            "O_LOG_N_BINARYSEARCHANSWER",
            "EdgeSecurity_BinarySearchAnswer",
            98,
            3,
            1.15,
            90.8,
            "BinarySearchAnswerRegressionCheck_koko_speed_Probe_082"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_083",
            "split_array_sum_zerodowntime",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "CorePlatform_BinarySearchAnswer",
            130,
            4,
            1.3,
            86.1,
            "BinarySearchAnswerZeroDowntime_split_array_sum_Probe_083"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_084",
            "median_two_sorted_staffreview",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "AutonomousML_BinarySearchAnswer",
            168,
            5,
            1.45,
            91.2,
            "BinarySearchAnswerStaffReview_median_two_sorted_Probe_084"
        ));
        return batch;
    }

    private static List<BinarySearchAnswerScenarioSpec> loadPhaseFiveEntries() {
        List<BinarySearchAnswerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_085",
            "precision_eps_regressioncheck",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "HyperScaleDB_BinarySearchAnswer",
            190,
            1,
            1.6,
            78.0,
            "BinarySearchAnswerRegressionCheck_precision_eps_Probe_085"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_086",
            "monotonic_predicate_zerodowntime",
            "O_1_CONST_BINARYSEARCHANSWER",
            "DevProductivity_BinarySearchAnswer",
            20,
            2,
            1.75,
            96.0,
            "BinarySearchAnswerZeroDowntime_monotonic_predicate_Probe_086"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_087",
            "koko_speed_staffreview",
            "O_LOG_N_BINARYSEARCHANSWER",
            "RealTimeAds_BinarySearchAnswer",
            38,
            3,
            1.9,
            93.6,
            "BinarySearchAnswerStaffReview_koko_speed_Probe_087"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_088",
            "split_array_sum_edgeboundary",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "DistributedKV_BinarySearchAnswer",
            70,
            4,
            2.05,
            88.9,
            "BinarySearchAnswerEdgeBoundary_split_array_sum_Probe_088"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_089",
            "median_two_sorted_faultrecovery",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "CloudInfra_BinarySearchAnswer",
            108,
            5,
            2.2,
            84.2,
            "BinarySearchAnswerFaultRecovery_median_two_sorted_Probe_089"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_090",
            "precision_eps_shardrebalance",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "HyperScaleDB_BinarySearchAnswer",
            150,
            1,
            1.0,
            78.3,
            "BinarySearchAnswerShardRebalance_precision_eps_Probe_090"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_091",
            "monotonic_predicate_lockcontention",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "DevProductivity_BinarySearchAnswer",
            220,
            2,
            1.15,
            79.4,
            "BinarySearchAnswerLockContention_monotonic_predicate_Probe_091"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_092",
            "koko_speed_invariantaudit",
            "O_1_CONST_BINARYSEARCHANSWER",
            "RealTimeAds_BinarySearchAnswer",
            50,
            3,
            1.3,
            96.0,
            "BinarySearchAnswerInvariantAudit_koko_speed_Probe_092"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_093",
            "split_array_sum_failoverdrill",
            "O_LOG_N_BINARYSEARCHANSWER",
            "DistributedKV_BinarySearchAnswer",
            68,
            4,
            1.45,
            95.0,
            "BinarySearchAnswerFailoverDrill_split_array_sum_Probe_093"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_094",
            "median_two_sorted_productiontrace",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "CloudInfra_BinarySearchAnswer",
            100,
            5,
            1.6,
            90.3,
            "BinarySearchAnswerProductionTrace_median_two_sorted_Probe_094"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_095",
            "precision_eps_baseline",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "HyperScaleDB_BinarySearchAnswer",
            138,
            1,
            1.75,
            85.6,
            "BinarySearchAnswerBaseline_precision_eps_Probe_095"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_096",
            "monotonic_predicate_streamingload",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "DevProductivity_BinarySearchAnswer",
            180,
            2,
            1.9,
            79.7,
            "BinarySearchAnswerStreamingLoad_monotonic_predicate_Probe_096"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_097",
            "koko_speed_scaleout",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "RealTimeAds_BinarySearchAnswer",
            250,
            3,
            2.05,
            71.0,
            "BinarySearchAnswerScaleOut_koko_speed_Probe_097"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_098",
            "split_array_sum_latencybudget",
            "O_1_CONST_BINARYSEARCHANSWER",
            "DistributedKV_BinarySearchAnswer",
            80,
            4,
            2.2,
            96.0,
            "BinarySearchAnswerLatencyBudget_split_array_sum_Probe_098"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_099",
            "median_two_sorted_memoryceiling",
            "O_LOG_N_BINARYSEARCHANSWER",
            "CloudInfra_BinarySearchAnswer",
            98,
            5,
            1.0,
            96.0,
            "BinarySearchAnswerMemoryCeiling_median_two_sorted_Probe_099"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_100",
            "precision_eps_regressioncheck",
            "O_N_LINEAR_BINARYSEARCHANSWER",
            "HyperScaleDB_BinarySearchAnswer",
            130,
            1,
            1.15,
            91.7,
            "BinarySearchAnswerRegressionCheck_precision_eps_Probe_100"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_monotonic_predicate_101",
            "monotonic_predicate_zerodowntime",
            "O_N_LOG_N_BINARYSEARCHANSWER",
            "DevProductivity_BinarySearchAnswer",
            168,
            2,
            1.3,
            87.0,
            "BinarySearchAnswerZeroDowntime_monotonic_predicate_Probe_101"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_koko_speed_102",
            "koko_speed_staffreview",
            "O_N_SQRT_N_BINARYSEARCHANSWER",
            "RealTimeAds_BinarySearchAnswer",
            125,
            3,
            1.45,
            81.1,
            "BinarySearchAnswerStaffReview_koko_speed_Probe_102"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_split_array_sum_103",
            "split_array_sum_edgeboundary",
            "O_N_2_QUAD_BINARYSEARCHANSWER",
            "DistributedKV_BinarySearchAnswer",
            195,
            4,
            1.6,
            72.4,
            "BinarySearchAnswerEdgeBoundary_split_array_sum_Probe_103"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_median_two_sorted_104",
            "median_two_sorted_faultrecovery",
            "O_1_CONST_BINARYSEARCHANSWER",
            "CloudInfra_BinarySearchAnswer",
            25,
            5,
            1.75,
            91.0,
            "BinarySearchAnswerFaultRecovery_median_two_sorted_Probe_104"
        ));
        batch.add(new BinarySearchAnswerScenarioSpec(
            "binary_search_answer_precision_eps_105",
            "precision_eps_shardrebalance",
            "O_LOG_N_BINARYSEARCHANSWER",
            "HyperScaleDB_BinarySearchAnswer",
            43,
            1,
            1.9,
            96.0,
            "BinarySearchAnswerShardRebalance_precision_eps_Probe_105"
        ));
        return batch;
    }

    public double computeBinarySearchAnswerMonotonicPredicateMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BinarySearchAnswer.monotonic_predicate");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBinarySearchAnswerKokoSpeedMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BinarySearchAnswer.koko_speed");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBinarySearchAnswerSplitArraySumMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BinarySearchAnswer.split_array_sum");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBinarySearchAnswerMedianTwoSortedMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BinarySearchAnswer.median_two_sorted");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBinarySearchAnswerPrecisionEpsMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BinarySearchAnswer.precision_eps");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
