package com.skillforge.curriculum.rangequeries;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class FenwickBinaryIndexCurriculumModule {

    public record FenwickBinaryIndexScenarioSpec(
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

    public record FenwickBinaryIndexEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<FenwickBinaryIndexScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, FenwickBinaryIndexScenarioSpec> registryIndex = new LinkedHashMap<>();

    public FenwickBinaryIndexCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<FenwickBinaryIndexScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public FenwickBinaryIndexEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<FenwickBinaryIndexScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new FenwickBinaryIndexEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<FenwickBinaryIndexScenarioSpec> loadPhaseOneEntries() {
        List<FenwickBinaryIndexScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_001",
            "lsb_bit_jump_edgeboundary",
            "O_LOG_N_FENWICKBINARYINDEX",
            "CloudInfra_FenwickBinaryIndex",
            33,
            2,
            1.15,
            96.0,
            "FenwickBinaryIndexEdgeBoundary_lsb_bit_jump_Probe_001"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_002",
            "prefix_frequency_faultrecovery",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "HyperScaleDB_FenwickBinaryIndex",
            65,
            3,
            1.3,
            91.7,
            "FenwickBinaryIndexFaultRecovery_prefix_frequency_Probe_002"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_003",
            "inversion_count_shardrebalance",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "DevProductivity_FenwickBinaryIndex",
            103,
            4,
            1.45,
            87.0,
            "FenwickBinaryIndexShardRebalance_inversion_count_Probe_003"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_004",
            "order_statistic_lockcontention",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "RealTimeAds_FenwickBinaryIndex",
            145,
            5,
            1.6,
            81.1,
            "FenwickBinaryIndexLockContention_order_statistic_Probe_004"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_005",
            "two_d_bit_invariantaudit",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "DistributedKV_FenwickBinaryIndex",
            215,
            1,
            1.75,
            72.4,
            "FenwickBinaryIndexInvariantAudit_two_d_bit_Probe_005"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_006",
            "lsb_bit_jump_failoverdrill",
            "O_1_CONST_FENWICKBINARYINDEX",
            "CloudInfra_FenwickBinaryIndex",
            45,
            2,
            1.9,
            91.0,
            "FenwickBinaryIndexFailoverDrill_lsb_bit_jump_Probe_006"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_007",
            "prefix_frequency_productiontrace",
            "O_LOG_N_FENWICKBINARYINDEX",
            "HyperScaleDB_FenwickBinaryIndex",
            63,
            3,
            2.05,
            96.0,
            "FenwickBinaryIndexProductionTrace_prefix_frequency_Probe_007"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_008",
            "inversion_count_baseline",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "DevProductivity_FenwickBinaryIndex",
            95,
            4,
            2.2,
            93.1,
            "FenwickBinaryIndexBaseline_inversion_count_Probe_008"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_009",
            "order_statistic_streamingload",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "RealTimeAds_FenwickBinaryIndex",
            133,
            5,
            1.0,
            88.4,
            "FenwickBinaryIndexStreamingLoad_order_statistic_Probe_009"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_010",
            "two_d_bit_scaleout",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "DistributedKV_FenwickBinaryIndex",
            175,
            1,
            1.15,
            82.5,
            "FenwickBinaryIndexScaleOut_two_d_bit_Probe_010"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_011",
            "lsb_bit_jump_latencybudget",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "CloudInfra_FenwickBinaryIndex",
            245,
            2,
            1.3,
            73.8,
            "FenwickBinaryIndexLatencyBudget_lsb_bit_jump_Probe_011"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_012",
            "prefix_frequency_memoryceiling",
            "O_1_CONST_FENWICKBINARYINDEX",
            "HyperScaleDB_FenwickBinaryIndex",
            75,
            3,
            1.45,
            92.4,
            "FenwickBinaryIndexMemoryCeiling_prefix_frequency_Probe_012"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_013",
            "inversion_count_regressioncheck",
            "O_LOG_N_FENWICKBINARYINDEX",
            "DevProductivity_FenwickBinaryIndex",
            93,
            4,
            1.6,
            89.4,
            "FenwickBinaryIndexRegressionCheck_inversion_count_Probe_013"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_014",
            "order_statistic_zerodowntime",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "RealTimeAds_FenwickBinaryIndex",
            125,
            5,
            1.75,
            94.5,
            "FenwickBinaryIndexZeroDowntime_order_statistic_Probe_014"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_015",
            "two_d_bit_staffreview",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "DistributedKV_FenwickBinaryIndex",
            163,
            1,
            1.9,
            89.8,
            "FenwickBinaryIndexStaffReview_two_d_bit_Probe_015"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_016",
            "lsb_bit_jump_edgeboundary",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "CloudInfra_FenwickBinaryIndex",
            205,
            2,
            2.05,
            83.9,
            "FenwickBinaryIndexEdgeBoundary_lsb_bit_jump_Probe_016"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_017",
            "prefix_frequency_faultrecovery",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "HyperScaleDB_FenwickBinaryIndex",
            190,
            3,
            2.2,
            75.2,
            "FenwickBinaryIndexFaultRecovery_prefix_frequency_Probe_017"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_018",
            "inversion_count_shardrebalance",
            "O_1_CONST_FENWICKBINARYINDEX",
            "DevProductivity_FenwickBinaryIndex",
            20,
            4,
            1.0,
            93.8,
            "FenwickBinaryIndexShardRebalance_inversion_count_Probe_018"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_019",
            "order_statistic_lockcontention",
            "O_LOG_N_FENWICKBINARYINDEX",
            "RealTimeAds_FenwickBinaryIndex",
            38,
            5,
            1.15,
            90.8,
            "FenwickBinaryIndexLockContention_order_statistic_Probe_019"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_020",
            "two_d_bit_invariantaudit",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "DistributedKV_FenwickBinaryIndex",
            70,
            1,
            1.3,
            86.1,
            "FenwickBinaryIndexInvariantAudit_two_d_bit_Probe_020"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_021",
            "lsb_bit_jump_failoverdrill",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "CloudInfra_FenwickBinaryIndex",
            108,
            2,
            1.45,
            91.2,
            "FenwickBinaryIndexFailoverDrill_lsb_bit_jump_Probe_021"
        ));
        return batch;
    }

    private static List<FenwickBinaryIndexScenarioSpec> loadPhaseTwoEntries() {
        List<FenwickBinaryIndexScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_022",
            "prefix_frequency_lockcontention",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "FinTechLedger_FenwickBinaryIndex",
            215,
            3,
            1.6,
            78.0,
            "FenwickBinaryIndexLockContention_prefix_frequency_Probe_022"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_023",
            "inversion_count_invariantaudit",
            "O_1_CONST_FENWICKBINARYINDEX",
            "EdgeSecurity_FenwickBinaryIndex",
            45,
            4,
            1.75,
            96.0,
            "FenwickBinaryIndexInvariantAudit_inversion_count_Probe_023"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_024",
            "order_statistic_failoverdrill",
            "O_LOG_N_FENWICKBINARYINDEX",
            "CorePlatform_FenwickBinaryIndex",
            63,
            5,
            1.9,
            93.6,
            "FenwickBinaryIndexFailoverDrill_order_statistic_Probe_024"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_025",
            "two_d_bit_productiontrace",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "AutonomousML_FenwickBinaryIndex",
            95,
            1,
            2.05,
            88.9,
            "FenwickBinaryIndexProductionTrace_two_d_bit_Probe_025"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_026",
            "lsb_bit_jump_baseline",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "StreamIngest_FenwickBinaryIndex",
            133,
            2,
            2.2,
            84.2,
            "FenwickBinaryIndexBaseline_lsb_bit_jump_Probe_026"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_027",
            "prefix_frequency_streamingload",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "FinTechLedger_FenwickBinaryIndex",
            175,
            3,
            1.0,
            78.3,
            "FenwickBinaryIndexStreamingLoad_prefix_frequency_Probe_027"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_028",
            "inversion_count_scaleout",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "EdgeSecurity_FenwickBinaryIndex",
            245,
            4,
            1.15,
            79.4,
            "FenwickBinaryIndexScaleOut_inversion_count_Probe_028"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_029",
            "order_statistic_latencybudget",
            "O_1_CONST_FENWICKBINARYINDEX",
            "CorePlatform_FenwickBinaryIndex",
            75,
            5,
            1.3,
            96.0,
            "FenwickBinaryIndexLatencyBudget_order_statistic_Probe_029"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_030",
            "two_d_bit_memoryceiling",
            "O_LOG_N_FENWICKBINARYINDEX",
            "AutonomousML_FenwickBinaryIndex",
            93,
            1,
            1.45,
            95.0,
            "FenwickBinaryIndexMemoryCeiling_two_d_bit_Probe_030"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_031",
            "lsb_bit_jump_regressioncheck",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "StreamIngest_FenwickBinaryIndex",
            125,
            2,
            1.6,
            90.3,
            "FenwickBinaryIndexRegressionCheck_lsb_bit_jump_Probe_031"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_032",
            "prefix_frequency_zerodowntime",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "FinTechLedger_FenwickBinaryIndex",
            163,
            3,
            1.75,
            85.6,
            "FenwickBinaryIndexZeroDowntime_prefix_frequency_Probe_032"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_033",
            "inversion_count_staffreview",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "EdgeSecurity_FenwickBinaryIndex",
            205,
            4,
            1.9,
            79.7,
            "FenwickBinaryIndexStaffReview_inversion_count_Probe_033"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_034",
            "order_statistic_edgeboundary",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "CorePlatform_FenwickBinaryIndex",
            190,
            5,
            2.05,
            71.0,
            "FenwickBinaryIndexEdgeBoundary_order_statistic_Probe_034"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_035",
            "two_d_bit_faultrecovery",
            "O_1_CONST_FENWICKBINARYINDEX",
            "AutonomousML_FenwickBinaryIndex",
            20,
            1,
            2.2,
            96.0,
            "FenwickBinaryIndexFaultRecovery_two_d_bit_Probe_035"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_036",
            "lsb_bit_jump_shardrebalance",
            "O_LOG_N_FENWICKBINARYINDEX",
            "StreamIngest_FenwickBinaryIndex",
            38,
            2,
            1.0,
            96.0,
            "FenwickBinaryIndexShardRebalance_lsb_bit_jump_Probe_036"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_037",
            "prefix_frequency_lockcontention",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "FinTechLedger_FenwickBinaryIndex",
            70,
            3,
            1.15,
            91.7,
            "FenwickBinaryIndexLockContention_prefix_frequency_Probe_037"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_038",
            "inversion_count_invariantaudit",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "EdgeSecurity_FenwickBinaryIndex",
            108,
            4,
            1.3,
            87.0,
            "FenwickBinaryIndexInvariantAudit_inversion_count_Probe_038"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_039",
            "order_statistic_failoverdrill",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "CorePlatform_FenwickBinaryIndex",
            150,
            5,
            1.45,
            81.1,
            "FenwickBinaryIndexFailoverDrill_order_statistic_Probe_039"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_040",
            "two_d_bit_productiontrace",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "AutonomousML_FenwickBinaryIndex",
            220,
            1,
            1.6,
            72.4,
            "FenwickBinaryIndexProductionTrace_two_d_bit_Probe_040"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_041",
            "lsb_bit_jump_baseline",
            "O_1_CONST_FENWICKBINARYINDEX",
            "StreamIngest_FenwickBinaryIndex",
            50,
            2,
            1.75,
            91.0,
            "FenwickBinaryIndexBaseline_lsb_bit_jump_Probe_041"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_042",
            "prefix_frequency_streamingload",
            "O_LOG_N_FENWICKBINARYINDEX",
            "FinTechLedger_FenwickBinaryIndex",
            68,
            3,
            1.9,
            96.0,
            "FenwickBinaryIndexStreamingLoad_prefix_frequency_Probe_042"
        ));
        return batch;
    }

    private static List<FenwickBinaryIndexScenarioSpec> loadPhaseThreeEntries() {
        List<FenwickBinaryIndexScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_043",
            "inversion_count_productiontrace",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "RealTimeAds_FenwickBinaryIndex",
            133,
            4,
            2.05,
            89.8,
            "FenwickBinaryIndexProductionTrace_inversion_count_Probe_043"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_044",
            "order_statistic_baseline",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "DistributedKV_FenwickBinaryIndex",
            175,
            5,
            2.2,
            83.9,
            "FenwickBinaryIndexBaseline_order_statistic_Probe_044"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_045",
            "two_d_bit_streamingload",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "CloudInfra_FenwickBinaryIndex",
            245,
            1,
            1.0,
            75.2,
            "FenwickBinaryIndexStreamingLoad_two_d_bit_Probe_045"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_046",
            "lsb_bit_jump_scaleout",
            "O_1_CONST_FENWICKBINARYINDEX",
            "HyperScaleDB_FenwickBinaryIndex",
            75,
            2,
            1.15,
            93.8,
            "FenwickBinaryIndexScaleOut_lsb_bit_jump_Probe_046"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_047",
            "prefix_frequency_latencybudget",
            "O_LOG_N_FENWICKBINARYINDEX",
            "DevProductivity_FenwickBinaryIndex",
            93,
            3,
            1.3,
            90.8,
            "FenwickBinaryIndexLatencyBudget_prefix_frequency_Probe_047"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_048",
            "inversion_count_memoryceiling",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "RealTimeAds_FenwickBinaryIndex",
            125,
            4,
            1.45,
            86.1,
            "FenwickBinaryIndexMemoryCeiling_inversion_count_Probe_048"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_049",
            "order_statistic_regressioncheck",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "DistributedKV_FenwickBinaryIndex",
            163,
            5,
            1.6,
            91.2,
            "FenwickBinaryIndexRegressionCheck_order_statistic_Probe_049"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_050",
            "two_d_bit_zerodowntime",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "CloudInfra_FenwickBinaryIndex",
            205,
            1,
            1.75,
            85.3,
            "FenwickBinaryIndexZeroDowntime_two_d_bit_Probe_050"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_051",
            "lsb_bit_jump_staffreview",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "HyperScaleDB_FenwickBinaryIndex",
            190,
            2,
            1.9,
            76.6,
            "FenwickBinaryIndexStaffReview_lsb_bit_jump_Probe_051"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_052",
            "prefix_frequency_edgeboundary",
            "O_1_CONST_FENWICKBINARYINDEX",
            "DevProductivity_FenwickBinaryIndex",
            20,
            3,
            2.05,
            95.2,
            "FenwickBinaryIndexEdgeBoundary_prefix_frequency_Probe_052"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_053",
            "inversion_count_faultrecovery",
            "O_LOG_N_FENWICKBINARYINDEX",
            "RealTimeAds_FenwickBinaryIndex",
            38,
            4,
            2.2,
            92.2,
            "FenwickBinaryIndexFaultRecovery_inversion_count_Probe_053"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_054",
            "order_statistic_shardrebalance",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "DistributedKV_FenwickBinaryIndex",
            70,
            5,
            1.0,
            87.5,
            "FenwickBinaryIndexShardRebalance_order_statistic_Probe_054"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_055",
            "two_d_bit_lockcontention",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "CloudInfra_FenwickBinaryIndex",
            108,
            1,
            1.15,
            82.8,
            "FenwickBinaryIndexLockContention_two_d_bit_Probe_055"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_056",
            "lsb_bit_jump_invariantaudit",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "HyperScaleDB_FenwickBinaryIndex",
            150,
            2,
            1.3,
            86.7,
            "FenwickBinaryIndexInvariantAudit_lsb_bit_jump_Probe_056"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_057",
            "prefix_frequency_failoverdrill",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "DevProductivity_FenwickBinaryIndex",
            220,
            3,
            1.45,
            78.0,
            "FenwickBinaryIndexFailoverDrill_prefix_frequency_Probe_057"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_058",
            "inversion_count_productiontrace",
            "O_1_CONST_FENWICKBINARYINDEX",
            "RealTimeAds_FenwickBinaryIndex",
            50,
            4,
            1.6,
            96.0,
            "FenwickBinaryIndexProductionTrace_inversion_count_Probe_058"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_059",
            "order_statistic_baseline",
            "O_LOG_N_FENWICKBINARYINDEX",
            "DistributedKV_FenwickBinaryIndex",
            68,
            5,
            1.75,
            93.6,
            "FenwickBinaryIndexBaseline_order_statistic_Probe_059"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_060",
            "two_d_bit_streamingload",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "CloudInfra_FenwickBinaryIndex",
            100,
            1,
            1.9,
            88.9,
            "FenwickBinaryIndexStreamingLoad_two_d_bit_Probe_060"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_061",
            "lsb_bit_jump_scaleout",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "HyperScaleDB_FenwickBinaryIndex",
            138,
            2,
            2.05,
            84.2,
            "FenwickBinaryIndexScaleOut_lsb_bit_jump_Probe_061"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_062",
            "prefix_frequency_latencybudget",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "DevProductivity_FenwickBinaryIndex",
            180,
            3,
            2.2,
            78.3,
            "FenwickBinaryIndexLatencyBudget_prefix_frequency_Probe_062"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_063",
            "inversion_count_memoryceiling",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "RealTimeAds_FenwickBinaryIndex",
            250,
            4,
            1.0,
            79.4,
            "FenwickBinaryIndexMemoryCeiling_inversion_count_Probe_063"
        ));
        return batch;
    }

    private static List<FenwickBinaryIndexScenarioSpec> loadPhaseFourEntries() {
        List<FenwickBinaryIndexScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_064",
            "order_statistic_scaleout",
            "O_LOG_N_FENWICKBINARYINDEX",
            "AutonomousML_FenwickBinaryIndex",
            93,
            5,
            1.15,
            96.0,
            "FenwickBinaryIndexScaleOut_order_statistic_Probe_064"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_065",
            "two_d_bit_latencybudget",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "StreamIngest_FenwickBinaryIndex",
            125,
            1,
            1.3,
            91.7,
            "FenwickBinaryIndexLatencyBudget_two_d_bit_Probe_065"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_066",
            "lsb_bit_jump_memoryceiling",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "FinTechLedger_FenwickBinaryIndex",
            163,
            2,
            1.45,
            87.0,
            "FenwickBinaryIndexMemoryCeiling_lsb_bit_jump_Probe_066"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_067",
            "prefix_frequency_regressioncheck",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "EdgeSecurity_FenwickBinaryIndex",
            205,
            3,
            1.6,
            81.1,
            "FenwickBinaryIndexRegressionCheck_prefix_frequency_Probe_067"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_068",
            "inversion_count_zerodowntime",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "CorePlatform_FenwickBinaryIndex",
            190,
            4,
            1.75,
            72.4,
            "FenwickBinaryIndexZeroDowntime_inversion_count_Probe_068"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_069",
            "order_statistic_staffreview",
            "O_1_CONST_FENWICKBINARYINDEX",
            "AutonomousML_FenwickBinaryIndex",
            20,
            5,
            1.9,
            91.0,
            "FenwickBinaryIndexStaffReview_order_statistic_Probe_069"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_070",
            "two_d_bit_edgeboundary",
            "O_LOG_N_FENWICKBINARYINDEX",
            "StreamIngest_FenwickBinaryIndex",
            38,
            1,
            2.05,
            96.0,
            "FenwickBinaryIndexEdgeBoundary_two_d_bit_Probe_070"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_071",
            "lsb_bit_jump_faultrecovery",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "FinTechLedger_FenwickBinaryIndex",
            70,
            2,
            2.2,
            93.1,
            "FenwickBinaryIndexFaultRecovery_lsb_bit_jump_Probe_071"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_072",
            "prefix_frequency_shardrebalance",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "EdgeSecurity_FenwickBinaryIndex",
            108,
            3,
            1.0,
            88.4,
            "FenwickBinaryIndexShardRebalance_prefix_frequency_Probe_072"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_073",
            "inversion_count_lockcontention",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "CorePlatform_FenwickBinaryIndex",
            150,
            4,
            1.15,
            82.5,
            "FenwickBinaryIndexLockContention_inversion_count_Probe_073"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_074",
            "order_statistic_invariantaudit",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "AutonomousML_FenwickBinaryIndex",
            220,
            5,
            1.3,
            73.8,
            "FenwickBinaryIndexInvariantAudit_order_statistic_Probe_074"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_075",
            "two_d_bit_failoverdrill",
            "O_1_CONST_FENWICKBINARYINDEX",
            "StreamIngest_FenwickBinaryIndex",
            50,
            1,
            1.45,
            92.4,
            "FenwickBinaryIndexFailoverDrill_two_d_bit_Probe_075"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_076",
            "lsb_bit_jump_productiontrace",
            "O_LOG_N_FENWICKBINARYINDEX",
            "FinTechLedger_FenwickBinaryIndex",
            68,
            2,
            1.6,
            89.4,
            "FenwickBinaryIndexProductionTrace_lsb_bit_jump_Probe_076"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_077",
            "prefix_frequency_baseline",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "EdgeSecurity_FenwickBinaryIndex",
            100,
            3,
            1.75,
            94.5,
            "FenwickBinaryIndexBaseline_prefix_frequency_Probe_077"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_078",
            "inversion_count_streamingload",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "CorePlatform_FenwickBinaryIndex",
            138,
            4,
            1.9,
            89.8,
            "FenwickBinaryIndexStreamingLoad_inversion_count_Probe_078"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_079",
            "order_statistic_scaleout",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "AutonomousML_FenwickBinaryIndex",
            180,
            5,
            2.05,
            83.9,
            "FenwickBinaryIndexScaleOut_order_statistic_Probe_079"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_080",
            "two_d_bit_latencybudget",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "StreamIngest_FenwickBinaryIndex",
            250,
            1,
            2.2,
            75.2,
            "FenwickBinaryIndexLatencyBudget_two_d_bit_Probe_080"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_081",
            "lsb_bit_jump_memoryceiling",
            "O_1_CONST_FENWICKBINARYINDEX",
            "FinTechLedger_FenwickBinaryIndex",
            80,
            2,
            1.0,
            93.8,
            "FenwickBinaryIndexMemoryCeiling_lsb_bit_jump_Probe_081"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_082",
            "prefix_frequency_regressioncheck",
            "O_LOG_N_FENWICKBINARYINDEX",
            "EdgeSecurity_FenwickBinaryIndex",
            98,
            3,
            1.15,
            90.8,
            "FenwickBinaryIndexRegressionCheck_prefix_frequency_Probe_082"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_083",
            "inversion_count_zerodowntime",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "CorePlatform_FenwickBinaryIndex",
            130,
            4,
            1.3,
            86.1,
            "FenwickBinaryIndexZeroDowntime_inversion_count_Probe_083"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_084",
            "order_statistic_staffreview",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "AutonomousML_FenwickBinaryIndex",
            168,
            5,
            1.45,
            91.2,
            "FenwickBinaryIndexStaffReview_order_statistic_Probe_084"
        ));
        return batch;
    }

    private static List<FenwickBinaryIndexScenarioSpec> loadPhaseFiveEntries() {
        List<FenwickBinaryIndexScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_085",
            "two_d_bit_regressioncheck",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "HyperScaleDB_FenwickBinaryIndex",
            190,
            1,
            1.6,
            78.0,
            "FenwickBinaryIndexRegressionCheck_two_d_bit_Probe_085"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_086",
            "lsb_bit_jump_zerodowntime",
            "O_1_CONST_FENWICKBINARYINDEX",
            "DevProductivity_FenwickBinaryIndex",
            20,
            2,
            1.75,
            96.0,
            "FenwickBinaryIndexZeroDowntime_lsb_bit_jump_Probe_086"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_087",
            "prefix_frequency_staffreview",
            "O_LOG_N_FENWICKBINARYINDEX",
            "RealTimeAds_FenwickBinaryIndex",
            38,
            3,
            1.9,
            93.6,
            "FenwickBinaryIndexStaffReview_prefix_frequency_Probe_087"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_088",
            "inversion_count_edgeboundary",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "DistributedKV_FenwickBinaryIndex",
            70,
            4,
            2.05,
            88.9,
            "FenwickBinaryIndexEdgeBoundary_inversion_count_Probe_088"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_089",
            "order_statistic_faultrecovery",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "CloudInfra_FenwickBinaryIndex",
            108,
            5,
            2.2,
            84.2,
            "FenwickBinaryIndexFaultRecovery_order_statistic_Probe_089"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_090",
            "two_d_bit_shardrebalance",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "HyperScaleDB_FenwickBinaryIndex",
            150,
            1,
            1.0,
            78.3,
            "FenwickBinaryIndexShardRebalance_two_d_bit_Probe_090"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_091",
            "lsb_bit_jump_lockcontention",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "DevProductivity_FenwickBinaryIndex",
            220,
            2,
            1.15,
            79.4,
            "FenwickBinaryIndexLockContention_lsb_bit_jump_Probe_091"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_092",
            "prefix_frequency_invariantaudit",
            "O_1_CONST_FENWICKBINARYINDEX",
            "RealTimeAds_FenwickBinaryIndex",
            50,
            3,
            1.3,
            96.0,
            "FenwickBinaryIndexInvariantAudit_prefix_frequency_Probe_092"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_093",
            "inversion_count_failoverdrill",
            "O_LOG_N_FENWICKBINARYINDEX",
            "DistributedKV_FenwickBinaryIndex",
            68,
            4,
            1.45,
            95.0,
            "FenwickBinaryIndexFailoverDrill_inversion_count_Probe_093"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_094",
            "order_statistic_productiontrace",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "CloudInfra_FenwickBinaryIndex",
            100,
            5,
            1.6,
            90.3,
            "FenwickBinaryIndexProductionTrace_order_statistic_Probe_094"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_095",
            "two_d_bit_baseline",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "HyperScaleDB_FenwickBinaryIndex",
            138,
            1,
            1.75,
            85.6,
            "FenwickBinaryIndexBaseline_two_d_bit_Probe_095"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_096",
            "lsb_bit_jump_streamingload",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "DevProductivity_FenwickBinaryIndex",
            180,
            2,
            1.9,
            79.7,
            "FenwickBinaryIndexStreamingLoad_lsb_bit_jump_Probe_096"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_097",
            "prefix_frequency_scaleout",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "RealTimeAds_FenwickBinaryIndex",
            250,
            3,
            2.05,
            71.0,
            "FenwickBinaryIndexScaleOut_prefix_frequency_Probe_097"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_098",
            "inversion_count_latencybudget",
            "O_1_CONST_FENWICKBINARYINDEX",
            "DistributedKV_FenwickBinaryIndex",
            80,
            4,
            2.2,
            96.0,
            "FenwickBinaryIndexLatencyBudget_inversion_count_Probe_098"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_099",
            "order_statistic_memoryceiling",
            "O_LOG_N_FENWICKBINARYINDEX",
            "CloudInfra_FenwickBinaryIndex",
            98,
            5,
            1.0,
            96.0,
            "FenwickBinaryIndexMemoryCeiling_order_statistic_Probe_099"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_100",
            "two_d_bit_regressioncheck",
            "O_N_LINEAR_FENWICKBINARYINDEX",
            "HyperScaleDB_FenwickBinaryIndex",
            130,
            1,
            1.15,
            91.7,
            "FenwickBinaryIndexRegressionCheck_two_d_bit_Probe_100"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_lsb_bit_jump_101",
            "lsb_bit_jump_zerodowntime",
            "O_N_LOG_N_FENWICKBINARYINDEX",
            "DevProductivity_FenwickBinaryIndex",
            168,
            2,
            1.3,
            87.0,
            "FenwickBinaryIndexZeroDowntime_lsb_bit_jump_Probe_101"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_prefix_frequency_102",
            "prefix_frequency_staffreview",
            "O_N_SQRT_N_FENWICKBINARYINDEX",
            "RealTimeAds_FenwickBinaryIndex",
            125,
            3,
            1.45,
            81.1,
            "FenwickBinaryIndexStaffReview_prefix_frequency_Probe_102"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_inversion_count_103",
            "inversion_count_edgeboundary",
            "O_N_2_QUAD_FENWICKBINARYINDEX",
            "DistributedKV_FenwickBinaryIndex",
            195,
            4,
            1.6,
            72.4,
            "FenwickBinaryIndexEdgeBoundary_inversion_count_Probe_103"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_order_statistic_104",
            "order_statistic_faultrecovery",
            "O_1_CONST_FENWICKBINARYINDEX",
            "CloudInfra_FenwickBinaryIndex",
            25,
            5,
            1.75,
            91.0,
            "FenwickBinaryIndexFaultRecovery_order_statistic_Probe_104"
        ));
        batch.add(new FenwickBinaryIndexScenarioSpec(
            "fenwick_binary_index_two_d_bit_105",
            "two_d_bit_shardrebalance",
            "O_LOG_N_FENWICKBINARYINDEX",
            "HyperScaleDB_FenwickBinaryIndex",
            43,
            1,
            1.9,
            96.0,
            "FenwickBinaryIndexShardRebalance_two_d_bit_Probe_105"
        ));
        return batch;
    }

    public double computeFenwickBinaryIndexLsbBitJumpMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for FenwickBinaryIndex.lsb_bit_jump");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeFenwickBinaryIndexPrefixFrequencyMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for FenwickBinaryIndex.prefix_frequency");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeFenwickBinaryIndexInversionCountMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for FenwickBinaryIndex.inversion_count");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeFenwickBinaryIndexOrderStatisticMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for FenwickBinaryIndex.order_statistic");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeFenwickBinaryIndexTwoDBitMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for FenwickBinaryIndex.two_d_bit");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
