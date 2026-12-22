package com.skillforge.curriculum.relationaldb;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class JoinPlannerHashCurriculumModule {

    public record JoinPlannerHashScenarioSpec(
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

    public record JoinPlannerHashEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<JoinPlannerHashScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, JoinPlannerHashScenarioSpec> registryIndex = new LinkedHashMap<>();

    public JoinPlannerHashCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<JoinPlannerHashScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public JoinPlannerHashEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<JoinPlannerHashScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new JoinPlannerHashEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<JoinPlannerHashScenarioSpec> loadPhaseOneEntries() {
        List<JoinPlannerHashScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_001",
            "hash_join_spill_edgeboundary",
            "O_LOG_N_JOINPLANNERHASH",
            "CloudInfra_JoinPlannerHash",
            33,
            2,
            1.15,
            96.0,
            "JoinPlannerHashEdgeBoundary_hash_join_spill_Probe_001"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_002",
            "nested_loop_probe_faultrecovery",
            "O_N_LINEAR_JOINPLANNERHASH",
            "HyperScaleDB_JoinPlannerHash",
            65,
            3,
            1.3,
            91.7,
            "JoinPlannerHashFaultRecovery_nested_loop_probe_Probe_002"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_003",
            "sort_merge_stream_shardrebalance",
            "O_N_LOG_N_JOINPLANNERHASH",
            "DevProductivity_JoinPlannerHash",
            103,
            4,
            1.45,
            87.0,
            "JoinPlannerHashShardRebalance_sort_merge_stream_Probe_003"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_004",
            "cardinality_hist_lockcontention",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "RealTimeAds_JoinPlannerHash",
            145,
            5,
            1.6,
            81.1,
            "JoinPlannerHashLockContention_cardinality_hist_Probe_004"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_005",
            "correlated_subquery_invariantaudit",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "DistributedKV_JoinPlannerHash",
            215,
            1,
            1.75,
            72.4,
            "JoinPlannerHashInvariantAudit_correlated_subquery_Probe_005"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_006",
            "hash_join_spill_failoverdrill",
            "O_1_CONST_JOINPLANNERHASH",
            "CloudInfra_JoinPlannerHash",
            45,
            2,
            1.9,
            91.0,
            "JoinPlannerHashFailoverDrill_hash_join_spill_Probe_006"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_007",
            "nested_loop_probe_productiontrace",
            "O_LOG_N_JOINPLANNERHASH",
            "HyperScaleDB_JoinPlannerHash",
            63,
            3,
            2.05,
            96.0,
            "JoinPlannerHashProductionTrace_nested_loop_probe_Probe_007"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_008",
            "sort_merge_stream_baseline",
            "O_N_LINEAR_JOINPLANNERHASH",
            "DevProductivity_JoinPlannerHash",
            95,
            4,
            2.2,
            93.1,
            "JoinPlannerHashBaseline_sort_merge_stream_Probe_008"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_009",
            "cardinality_hist_streamingload",
            "O_N_LOG_N_JOINPLANNERHASH",
            "RealTimeAds_JoinPlannerHash",
            133,
            5,
            1.0,
            88.4,
            "JoinPlannerHashStreamingLoad_cardinality_hist_Probe_009"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_010",
            "correlated_subquery_scaleout",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "DistributedKV_JoinPlannerHash",
            175,
            1,
            1.15,
            82.5,
            "JoinPlannerHashScaleOut_correlated_subquery_Probe_010"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_011",
            "hash_join_spill_latencybudget",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "CloudInfra_JoinPlannerHash",
            245,
            2,
            1.3,
            73.8,
            "JoinPlannerHashLatencyBudget_hash_join_spill_Probe_011"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_012",
            "nested_loop_probe_memoryceiling",
            "O_1_CONST_JOINPLANNERHASH",
            "HyperScaleDB_JoinPlannerHash",
            75,
            3,
            1.45,
            92.4,
            "JoinPlannerHashMemoryCeiling_nested_loop_probe_Probe_012"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_013",
            "sort_merge_stream_regressioncheck",
            "O_LOG_N_JOINPLANNERHASH",
            "DevProductivity_JoinPlannerHash",
            93,
            4,
            1.6,
            89.4,
            "JoinPlannerHashRegressionCheck_sort_merge_stream_Probe_013"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_014",
            "cardinality_hist_zerodowntime",
            "O_N_LINEAR_JOINPLANNERHASH",
            "RealTimeAds_JoinPlannerHash",
            125,
            5,
            1.75,
            94.5,
            "JoinPlannerHashZeroDowntime_cardinality_hist_Probe_014"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_015",
            "correlated_subquery_staffreview",
            "O_N_LOG_N_JOINPLANNERHASH",
            "DistributedKV_JoinPlannerHash",
            163,
            1,
            1.9,
            89.8,
            "JoinPlannerHashStaffReview_correlated_subquery_Probe_015"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_016",
            "hash_join_spill_edgeboundary",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "CloudInfra_JoinPlannerHash",
            205,
            2,
            2.05,
            83.9,
            "JoinPlannerHashEdgeBoundary_hash_join_spill_Probe_016"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_017",
            "nested_loop_probe_faultrecovery",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "HyperScaleDB_JoinPlannerHash",
            190,
            3,
            2.2,
            75.2,
            "JoinPlannerHashFaultRecovery_nested_loop_probe_Probe_017"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_018",
            "sort_merge_stream_shardrebalance",
            "O_1_CONST_JOINPLANNERHASH",
            "DevProductivity_JoinPlannerHash",
            20,
            4,
            1.0,
            93.8,
            "JoinPlannerHashShardRebalance_sort_merge_stream_Probe_018"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_019",
            "cardinality_hist_lockcontention",
            "O_LOG_N_JOINPLANNERHASH",
            "RealTimeAds_JoinPlannerHash",
            38,
            5,
            1.15,
            90.8,
            "JoinPlannerHashLockContention_cardinality_hist_Probe_019"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_020",
            "correlated_subquery_invariantaudit",
            "O_N_LINEAR_JOINPLANNERHASH",
            "DistributedKV_JoinPlannerHash",
            70,
            1,
            1.3,
            86.1,
            "JoinPlannerHashInvariantAudit_correlated_subquery_Probe_020"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_021",
            "hash_join_spill_failoverdrill",
            "O_N_LOG_N_JOINPLANNERHASH",
            "CloudInfra_JoinPlannerHash",
            108,
            2,
            1.45,
            91.2,
            "JoinPlannerHashFailoverDrill_hash_join_spill_Probe_021"
        ));
        return batch;
    }

    private static List<JoinPlannerHashScenarioSpec> loadPhaseTwoEntries() {
        List<JoinPlannerHashScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_022",
            "nested_loop_probe_lockcontention",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "FinTechLedger_JoinPlannerHash",
            215,
            3,
            1.6,
            78.0,
            "JoinPlannerHashLockContention_nested_loop_probe_Probe_022"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_023",
            "sort_merge_stream_invariantaudit",
            "O_1_CONST_JOINPLANNERHASH",
            "EdgeSecurity_JoinPlannerHash",
            45,
            4,
            1.75,
            96.0,
            "JoinPlannerHashInvariantAudit_sort_merge_stream_Probe_023"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_024",
            "cardinality_hist_failoverdrill",
            "O_LOG_N_JOINPLANNERHASH",
            "CorePlatform_JoinPlannerHash",
            63,
            5,
            1.9,
            93.6,
            "JoinPlannerHashFailoverDrill_cardinality_hist_Probe_024"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_025",
            "correlated_subquery_productiontrace",
            "O_N_LINEAR_JOINPLANNERHASH",
            "AutonomousML_JoinPlannerHash",
            95,
            1,
            2.05,
            88.9,
            "JoinPlannerHashProductionTrace_correlated_subquery_Probe_025"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_026",
            "hash_join_spill_baseline",
            "O_N_LOG_N_JOINPLANNERHASH",
            "StreamIngest_JoinPlannerHash",
            133,
            2,
            2.2,
            84.2,
            "JoinPlannerHashBaseline_hash_join_spill_Probe_026"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_027",
            "nested_loop_probe_streamingload",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "FinTechLedger_JoinPlannerHash",
            175,
            3,
            1.0,
            78.3,
            "JoinPlannerHashStreamingLoad_nested_loop_probe_Probe_027"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_028",
            "sort_merge_stream_scaleout",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "EdgeSecurity_JoinPlannerHash",
            245,
            4,
            1.15,
            79.4,
            "JoinPlannerHashScaleOut_sort_merge_stream_Probe_028"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_029",
            "cardinality_hist_latencybudget",
            "O_1_CONST_JOINPLANNERHASH",
            "CorePlatform_JoinPlannerHash",
            75,
            5,
            1.3,
            96.0,
            "JoinPlannerHashLatencyBudget_cardinality_hist_Probe_029"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_030",
            "correlated_subquery_memoryceiling",
            "O_LOG_N_JOINPLANNERHASH",
            "AutonomousML_JoinPlannerHash",
            93,
            1,
            1.45,
            95.0,
            "JoinPlannerHashMemoryCeiling_correlated_subquery_Probe_030"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_031",
            "hash_join_spill_regressioncheck",
            "O_N_LINEAR_JOINPLANNERHASH",
            "StreamIngest_JoinPlannerHash",
            125,
            2,
            1.6,
            90.3,
            "JoinPlannerHashRegressionCheck_hash_join_spill_Probe_031"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_032",
            "nested_loop_probe_zerodowntime",
            "O_N_LOG_N_JOINPLANNERHASH",
            "FinTechLedger_JoinPlannerHash",
            163,
            3,
            1.75,
            85.6,
            "JoinPlannerHashZeroDowntime_nested_loop_probe_Probe_032"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_033",
            "sort_merge_stream_staffreview",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "EdgeSecurity_JoinPlannerHash",
            205,
            4,
            1.9,
            79.7,
            "JoinPlannerHashStaffReview_sort_merge_stream_Probe_033"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_034",
            "cardinality_hist_edgeboundary",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "CorePlatform_JoinPlannerHash",
            190,
            5,
            2.05,
            71.0,
            "JoinPlannerHashEdgeBoundary_cardinality_hist_Probe_034"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_035",
            "correlated_subquery_faultrecovery",
            "O_1_CONST_JOINPLANNERHASH",
            "AutonomousML_JoinPlannerHash",
            20,
            1,
            2.2,
            96.0,
            "JoinPlannerHashFaultRecovery_correlated_subquery_Probe_035"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_036",
            "hash_join_spill_shardrebalance",
            "O_LOG_N_JOINPLANNERHASH",
            "StreamIngest_JoinPlannerHash",
            38,
            2,
            1.0,
            96.0,
            "JoinPlannerHashShardRebalance_hash_join_spill_Probe_036"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_037",
            "nested_loop_probe_lockcontention",
            "O_N_LINEAR_JOINPLANNERHASH",
            "FinTechLedger_JoinPlannerHash",
            70,
            3,
            1.15,
            91.7,
            "JoinPlannerHashLockContention_nested_loop_probe_Probe_037"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_038",
            "sort_merge_stream_invariantaudit",
            "O_N_LOG_N_JOINPLANNERHASH",
            "EdgeSecurity_JoinPlannerHash",
            108,
            4,
            1.3,
            87.0,
            "JoinPlannerHashInvariantAudit_sort_merge_stream_Probe_038"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_039",
            "cardinality_hist_failoverdrill",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "CorePlatform_JoinPlannerHash",
            150,
            5,
            1.45,
            81.1,
            "JoinPlannerHashFailoverDrill_cardinality_hist_Probe_039"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_040",
            "correlated_subquery_productiontrace",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "AutonomousML_JoinPlannerHash",
            220,
            1,
            1.6,
            72.4,
            "JoinPlannerHashProductionTrace_correlated_subquery_Probe_040"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_041",
            "hash_join_spill_baseline",
            "O_1_CONST_JOINPLANNERHASH",
            "StreamIngest_JoinPlannerHash",
            50,
            2,
            1.75,
            91.0,
            "JoinPlannerHashBaseline_hash_join_spill_Probe_041"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_042",
            "nested_loop_probe_streamingload",
            "O_LOG_N_JOINPLANNERHASH",
            "FinTechLedger_JoinPlannerHash",
            68,
            3,
            1.9,
            96.0,
            "JoinPlannerHashStreamingLoad_nested_loop_probe_Probe_042"
        ));
        return batch;
    }

    private static List<JoinPlannerHashScenarioSpec> loadPhaseThreeEntries() {
        List<JoinPlannerHashScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_043",
            "sort_merge_stream_productiontrace",
            "O_N_LOG_N_JOINPLANNERHASH",
            "RealTimeAds_JoinPlannerHash",
            133,
            4,
            2.05,
            89.8,
            "JoinPlannerHashProductionTrace_sort_merge_stream_Probe_043"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_044",
            "cardinality_hist_baseline",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "DistributedKV_JoinPlannerHash",
            175,
            5,
            2.2,
            83.9,
            "JoinPlannerHashBaseline_cardinality_hist_Probe_044"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_045",
            "correlated_subquery_streamingload",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "CloudInfra_JoinPlannerHash",
            245,
            1,
            1.0,
            75.2,
            "JoinPlannerHashStreamingLoad_correlated_subquery_Probe_045"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_046",
            "hash_join_spill_scaleout",
            "O_1_CONST_JOINPLANNERHASH",
            "HyperScaleDB_JoinPlannerHash",
            75,
            2,
            1.15,
            93.8,
            "JoinPlannerHashScaleOut_hash_join_spill_Probe_046"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_047",
            "nested_loop_probe_latencybudget",
            "O_LOG_N_JOINPLANNERHASH",
            "DevProductivity_JoinPlannerHash",
            93,
            3,
            1.3,
            90.8,
            "JoinPlannerHashLatencyBudget_nested_loop_probe_Probe_047"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_048",
            "sort_merge_stream_memoryceiling",
            "O_N_LINEAR_JOINPLANNERHASH",
            "RealTimeAds_JoinPlannerHash",
            125,
            4,
            1.45,
            86.1,
            "JoinPlannerHashMemoryCeiling_sort_merge_stream_Probe_048"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_049",
            "cardinality_hist_regressioncheck",
            "O_N_LOG_N_JOINPLANNERHASH",
            "DistributedKV_JoinPlannerHash",
            163,
            5,
            1.6,
            91.2,
            "JoinPlannerHashRegressionCheck_cardinality_hist_Probe_049"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_050",
            "correlated_subquery_zerodowntime",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "CloudInfra_JoinPlannerHash",
            205,
            1,
            1.75,
            85.3,
            "JoinPlannerHashZeroDowntime_correlated_subquery_Probe_050"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_051",
            "hash_join_spill_staffreview",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "HyperScaleDB_JoinPlannerHash",
            190,
            2,
            1.9,
            76.6,
            "JoinPlannerHashStaffReview_hash_join_spill_Probe_051"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_052",
            "nested_loop_probe_edgeboundary",
            "O_1_CONST_JOINPLANNERHASH",
            "DevProductivity_JoinPlannerHash",
            20,
            3,
            2.05,
            95.2,
            "JoinPlannerHashEdgeBoundary_nested_loop_probe_Probe_052"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_053",
            "sort_merge_stream_faultrecovery",
            "O_LOG_N_JOINPLANNERHASH",
            "RealTimeAds_JoinPlannerHash",
            38,
            4,
            2.2,
            92.2,
            "JoinPlannerHashFaultRecovery_sort_merge_stream_Probe_053"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_054",
            "cardinality_hist_shardrebalance",
            "O_N_LINEAR_JOINPLANNERHASH",
            "DistributedKV_JoinPlannerHash",
            70,
            5,
            1.0,
            87.5,
            "JoinPlannerHashShardRebalance_cardinality_hist_Probe_054"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_055",
            "correlated_subquery_lockcontention",
            "O_N_LOG_N_JOINPLANNERHASH",
            "CloudInfra_JoinPlannerHash",
            108,
            1,
            1.15,
            82.8,
            "JoinPlannerHashLockContention_correlated_subquery_Probe_055"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_056",
            "hash_join_spill_invariantaudit",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "HyperScaleDB_JoinPlannerHash",
            150,
            2,
            1.3,
            86.7,
            "JoinPlannerHashInvariantAudit_hash_join_spill_Probe_056"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_057",
            "nested_loop_probe_failoverdrill",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "DevProductivity_JoinPlannerHash",
            220,
            3,
            1.45,
            78.0,
            "JoinPlannerHashFailoverDrill_nested_loop_probe_Probe_057"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_058",
            "sort_merge_stream_productiontrace",
            "O_1_CONST_JOINPLANNERHASH",
            "RealTimeAds_JoinPlannerHash",
            50,
            4,
            1.6,
            96.0,
            "JoinPlannerHashProductionTrace_sort_merge_stream_Probe_058"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_059",
            "cardinality_hist_baseline",
            "O_LOG_N_JOINPLANNERHASH",
            "DistributedKV_JoinPlannerHash",
            68,
            5,
            1.75,
            93.6,
            "JoinPlannerHashBaseline_cardinality_hist_Probe_059"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_060",
            "correlated_subquery_streamingload",
            "O_N_LINEAR_JOINPLANNERHASH",
            "CloudInfra_JoinPlannerHash",
            100,
            1,
            1.9,
            88.9,
            "JoinPlannerHashStreamingLoad_correlated_subquery_Probe_060"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_061",
            "hash_join_spill_scaleout",
            "O_N_LOG_N_JOINPLANNERHASH",
            "HyperScaleDB_JoinPlannerHash",
            138,
            2,
            2.05,
            84.2,
            "JoinPlannerHashScaleOut_hash_join_spill_Probe_061"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_062",
            "nested_loop_probe_latencybudget",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "DevProductivity_JoinPlannerHash",
            180,
            3,
            2.2,
            78.3,
            "JoinPlannerHashLatencyBudget_nested_loop_probe_Probe_062"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_063",
            "sort_merge_stream_memoryceiling",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "RealTimeAds_JoinPlannerHash",
            250,
            4,
            1.0,
            79.4,
            "JoinPlannerHashMemoryCeiling_sort_merge_stream_Probe_063"
        ));
        return batch;
    }

    private static List<JoinPlannerHashScenarioSpec> loadPhaseFourEntries() {
        List<JoinPlannerHashScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_064",
            "cardinality_hist_scaleout",
            "O_LOG_N_JOINPLANNERHASH",
            "AutonomousML_JoinPlannerHash",
            93,
            5,
            1.15,
            96.0,
            "JoinPlannerHashScaleOut_cardinality_hist_Probe_064"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_065",
            "correlated_subquery_latencybudget",
            "O_N_LINEAR_JOINPLANNERHASH",
            "StreamIngest_JoinPlannerHash",
            125,
            1,
            1.3,
            91.7,
            "JoinPlannerHashLatencyBudget_correlated_subquery_Probe_065"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_066",
            "hash_join_spill_memoryceiling",
            "O_N_LOG_N_JOINPLANNERHASH",
            "FinTechLedger_JoinPlannerHash",
            163,
            2,
            1.45,
            87.0,
            "JoinPlannerHashMemoryCeiling_hash_join_spill_Probe_066"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_067",
            "nested_loop_probe_regressioncheck",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "EdgeSecurity_JoinPlannerHash",
            205,
            3,
            1.6,
            81.1,
            "JoinPlannerHashRegressionCheck_nested_loop_probe_Probe_067"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_068",
            "sort_merge_stream_zerodowntime",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "CorePlatform_JoinPlannerHash",
            190,
            4,
            1.75,
            72.4,
            "JoinPlannerHashZeroDowntime_sort_merge_stream_Probe_068"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_069",
            "cardinality_hist_staffreview",
            "O_1_CONST_JOINPLANNERHASH",
            "AutonomousML_JoinPlannerHash",
            20,
            5,
            1.9,
            91.0,
            "JoinPlannerHashStaffReview_cardinality_hist_Probe_069"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_070",
            "correlated_subquery_edgeboundary",
            "O_LOG_N_JOINPLANNERHASH",
            "StreamIngest_JoinPlannerHash",
            38,
            1,
            2.05,
            96.0,
            "JoinPlannerHashEdgeBoundary_correlated_subquery_Probe_070"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_071",
            "hash_join_spill_faultrecovery",
            "O_N_LINEAR_JOINPLANNERHASH",
            "FinTechLedger_JoinPlannerHash",
            70,
            2,
            2.2,
            93.1,
            "JoinPlannerHashFaultRecovery_hash_join_spill_Probe_071"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_072",
            "nested_loop_probe_shardrebalance",
            "O_N_LOG_N_JOINPLANNERHASH",
            "EdgeSecurity_JoinPlannerHash",
            108,
            3,
            1.0,
            88.4,
            "JoinPlannerHashShardRebalance_nested_loop_probe_Probe_072"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_073",
            "sort_merge_stream_lockcontention",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "CorePlatform_JoinPlannerHash",
            150,
            4,
            1.15,
            82.5,
            "JoinPlannerHashLockContention_sort_merge_stream_Probe_073"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_074",
            "cardinality_hist_invariantaudit",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "AutonomousML_JoinPlannerHash",
            220,
            5,
            1.3,
            73.8,
            "JoinPlannerHashInvariantAudit_cardinality_hist_Probe_074"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_075",
            "correlated_subquery_failoverdrill",
            "O_1_CONST_JOINPLANNERHASH",
            "StreamIngest_JoinPlannerHash",
            50,
            1,
            1.45,
            92.4,
            "JoinPlannerHashFailoverDrill_correlated_subquery_Probe_075"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_076",
            "hash_join_spill_productiontrace",
            "O_LOG_N_JOINPLANNERHASH",
            "FinTechLedger_JoinPlannerHash",
            68,
            2,
            1.6,
            89.4,
            "JoinPlannerHashProductionTrace_hash_join_spill_Probe_076"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_077",
            "nested_loop_probe_baseline",
            "O_N_LINEAR_JOINPLANNERHASH",
            "EdgeSecurity_JoinPlannerHash",
            100,
            3,
            1.75,
            94.5,
            "JoinPlannerHashBaseline_nested_loop_probe_Probe_077"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_078",
            "sort_merge_stream_streamingload",
            "O_N_LOG_N_JOINPLANNERHASH",
            "CorePlatform_JoinPlannerHash",
            138,
            4,
            1.9,
            89.8,
            "JoinPlannerHashStreamingLoad_sort_merge_stream_Probe_078"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_079",
            "cardinality_hist_scaleout",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "AutonomousML_JoinPlannerHash",
            180,
            5,
            2.05,
            83.9,
            "JoinPlannerHashScaleOut_cardinality_hist_Probe_079"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_080",
            "correlated_subquery_latencybudget",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "StreamIngest_JoinPlannerHash",
            250,
            1,
            2.2,
            75.2,
            "JoinPlannerHashLatencyBudget_correlated_subquery_Probe_080"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_081",
            "hash_join_spill_memoryceiling",
            "O_1_CONST_JOINPLANNERHASH",
            "FinTechLedger_JoinPlannerHash",
            80,
            2,
            1.0,
            93.8,
            "JoinPlannerHashMemoryCeiling_hash_join_spill_Probe_081"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_082",
            "nested_loop_probe_regressioncheck",
            "O_LOG_N_JOINPLANNERHASH",
            "EdgeSecurity_JoinPlannerHash",
            98,
            3,
            1.15,
            90.8,
            "JoinPlannerHashRegressionCheck_nested_loop_probe_Probe_082"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_083",
            "sort_merge_stream_zerodowntime",
            "O_N_LINEAR_JOINPLANNERHASH",
            "CorePlatform_JoinPlannerHash",
            130,
            4,
            1.3,
            86.1,
            "JoinPlannerHashZeroDowntime_sort_merge_stream_Probe_083"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_084",
            "cardinality_hist_staffreview",
            "O_N_LOG_N_JOINPLANNERHASH",
            "AutonomousML_JoinPlannerHash",
            168,
            5,
            1.45,
            91.2,
            "JoinPlannerHashStaffReview_cardinality_hist_Probe_084"
        ));
        return batch;
    }

    private static List<JoinPlannerHashScenarioSpec> loadPhaseFiveEntries() {
        List<JoinPlannerHashScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_085",
            "correlated_subquery_regressioncheck",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "HyperScaleDB_JoinPlannerHash",
            190,
            1,
            1.6,
            78.0,
            "JoinPlannerHashRegressionCheck_correlated_subquery_Probe_085"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_086",
            "hash_join_spill_zerodowntime",
            "O_1_CONST_JOINPLANNERHASH",
            "DevProductivity_JoinPlannerHash",
            20,
            2,
            1.75,
            96.0,
            "JoinPlannerHashZeroDowntime_hash_join_spill_Probe_086"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_087",
            "nested_loop_probe_staffreview",
            "O_LOG_N_JOINPLANNERHASH",
            "RealTimeAds_JoinPlannerHash",
            38,
            3,
            1.9,
            93.6,
            "JoinPlannerHashStaffReview_nested_loop_probe_Probe_087"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_088",
            "sort_merge_stream_edgeboundary",
            "O_N_LINEAR_JOINPLANNERHASH",
            "DistributedKV_JoinPlannerHash",
            70,
            4,
            2.05,
            88.9,
            "JoinPlannerHashEdgeBoundary_sort_merge_stream_Probe_088"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_089",
            "cardinality_hist_faultrecovery",
            "O_N_LOG_N_JOINPLANNERHASH",
            "CloudInfra_JoinPlannerHash",
            108,
            5,
            2.2,
            84.2,
            "JoinPlannerHashFaultRecovery_cardinality_hist_Probe_089"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_090",
            "correlated_subquery_shardrebalance",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "HyperScaleDB_JoinPlannerHash",
            150,
            1,
            1.0,
            78.3,
            "JoinPlannerHashShardRebalance_correlated_subquery_Probe_090"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_091",
            "hash_join_spill_lockcontention",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "DevProductivity_JoinPlannerHash",
            220,
            2,
            1.15,
            79.4,
            "JoinPlannerHashLockContention_hash_join_spill_Probe_091"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_092",
            "nested_loop_probe_invariantaudit",
            "O_1_CONST_JOINPLANNERHASH",
            "RealTimeAds_JoinPlannerHash",
            50,
            3,
            1.3,
            96.0,
            "JoinPlannerHashInvariantAudit_nested_loop_probe_Probe_092"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_093",
            "sort_merge_stream_failoverdrill",
            "O_LOG_N_JOINPLANNERHASH",
            "DistributedKV_JoinPlannerHash",
            68,
            4,
            1.45,
            95.0,
            "JoinPlannerHashFailoverDrill_sort_merge_stream_Probe_093"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_094",
            "cardinality_hist_productiontrace",
            "O_N_LINEAR_JOINPLANNERHASH",
            "CloudInfra_JoinPlannerHash",
            100,
            5,
            1.6,
            90.3,
            "JoinPlannerHashProductionTrace_cardinality_hist_Probe_094"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_095",
            "correlated_subquery_baseline",
            "O_N_LOG_N_JOINPLANNERHASH",
            "HyperScaleDB_JoinPlannerHash",
            138,
            1,
            1.75,
            85.6,
            "JoinPlannerHashBaseline_correlated_subquery_Probe_095"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_096",
            "hash_join_spill_streamingload",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "DevProductivity_JoinPlannerHash",
            180,
            2,
            1.9,
            79.7,
            "JoinPlannerHashStreamingLoad_hash_join_spill_Probe_096"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_097",
            "nested_loop_probe_scaleout",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "RealTimeAds_JoinPlannerHash",
            250,
            3,
            2.05,
            71.0,
            "JoinPlannerHashScaleOut_nested_loop_probe_Probe_097"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_098",
            "sort_merge_stream_latencybudget",
            "O_1_CONST_JOINPLANNERHASH",
            "DistributedKV_JoinPlannerHash",
            80,
            4,
            2.2,
            96.0,
            "JoinPlannerHashLatencyBudget_sort_merge_stream_Probe_098"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_099",
            "cardinality_hist_memoryceiling",
            "O_LOG_N_JOINPLANNERHASH",
            "CloudInfra_JoinPlannerHash",
            98,
            5,
            1.0,
            96.0,
            "JoinPlannerHashMemoryCeiling_cardinality_hist_Probe_099"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_100",
            "correlated_subquery_regressioncheck",
            "O_N_LINEAR_JOINPLANNERHASH",
            "HyperScaleDB_JoinPlannerHash",
            130,
            1,
            1.15,
            91.7,
            "JoinPlannerHashRegressionCheck_correlated_subquery_Probe_100"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_hash_join_spill_101",
            "hash_join_spill_zerodowntime",
            "O_N_LOG_N_JOINPLANNERHASH",
            "DevProductivity_JoinPlannerHash",
            168,
            2,
            1.3,
            87.0,
            "JoinPlannerHashZeroDowntime_hash_join_spill_Probe_101"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_nested_loop_probe_102",
            "nested_loop_probe_staffreview",
            "O_N_SQRT_N_JOINPLANNERHASH",
            "RealTimeAds_JoinPlannerHash",
            125,
            3,
            1.45,
            81.1,
            "JoinPlannerHashStaffReview_nested_loop_probe_Probe_102"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_sort_merge_stream_103",
            "sort_merge_stream_edgeboundary",
            "O_N_2_QUAD_JOINPLANNERHASH",
            "DistributedKV_JoinPlannerHash",
            195,
            4,
            1.6,
            72.4,
            "JoinPlannerHashEdgeBoundary_sort_merge_stream_Probe_103"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_cardinality_hist_104",
            "cardinality_hist_faultrecovery",
            "O_1_CONST_JOINPLANNERHASH",
            "CloudInfra_JoinPlannerHash",
            25,
            5,
            1.75,
            91.0,
            "JoinPlannerHashFaultRecovery_cardinality_hist_Probe_104"
        ));
        batch.add(new JoinPlannerHashScenarioSpec(
            "join_planner_hash_correlated_subquery_105",
            "correlated_subquery_shardrebalance",
            "O_LOG_N_JOINPLANNERHASH",
            "HyperScaleDB_JoinPlannerHash",
            43,
            1,
            1.9,
            96.0,
            "JoinPlannerHashShardRebalance_correlated_subquery_Probe_105"
        ));
        return batch;
    }

    public double computeJoinPlannerHashHashJoinSpillMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for JoinPlannerHash.hash_join_spill");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeJoinPlannerHashNestedLoopProbeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for JoinPlannerHash.nested_loop_probe");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeJoinPlannerHashSortMergeStreamMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for JoinPlannerHash.sort_merge_stream");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeJoinPlannerHashCardinalityHistMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for JoinPlannerHash.cardinality_hist");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeJoinPlannerHashCorrelatedSubqueryMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for JoinPlannerHash.correlated_subquery");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
