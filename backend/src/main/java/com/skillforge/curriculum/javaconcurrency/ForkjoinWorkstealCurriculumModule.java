package com.skillforge.curriculum.javaconcurrency;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ForkjoinWorkstealCurriculumModule {

    public record ForkjoinWorkstealScenarioSpec(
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

    public record ForkjoinWorkstealEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<ForkjoinWorkstealScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, ForkjoinWorkstealScenarioSpec> registryIndex = new LinkedHashMap<>();

    public ForkjoinWorkstealCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<ForkjoinWorkstealScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public ForkjoinWorkstealEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<ForkjoinWorkstealScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new ForkjoinWorkstealEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<ForkjoinWorkstealScenarioSpec> loadPhaseOneEntries() {
        List<ForkjoinWorkstealScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_001",
            "recursive_task_cut_edgeboundary",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "CloudInfra_ForkjoinWorksteal",
            33,
            2,
            1.15,
            96.0,
            "ForkjoinWorkstealEdgeBoundary_recursive_task_cut_Probe_001"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_002",
            "deque_steal_tail_faultrecovery",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "HyperScaleDB_ForkjoinWorksteal",
            65,
            3,
            1.3,
            91.7,
            "ForkjoinWorkstealFaultRecovery_deque_steal_tail_Probe_002"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_003",
            "threshold_granularity_shardrebalance",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "DevProductivity_ForkjoinWorksteal",
            103,
            4,
            1.45,
            87.0,
            "ForkjoinWorkstealShardRebalance_threshold_granularity_Probe_003"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_004",
            "parallel_stream_trap_lockcontention",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "RealTimeAds_ForkjoinWorksteal",
            145,
            5,
            1.6,
            81.1,
            "ForkjoinWorkstealLockContention_parallel_stream_trap_Probe_004"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_005",
            "cpu_bound_split_invariantaudit",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "DistributedKV_ForkjoinWorksteal",
            215,
            1,
            1.75,
            72.4,
            "ForkjoinWorkstealInvariantAudit_cpu_bound_split_Probe_005"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_006",
            "recursive_task_cut_failoverdrill",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "CloudInfra_ForkjoinWorksteal",
            45,
            2,
            1.9,
            91.0,
            "ForkjoinWorkstealFailoverDrill_recursive_task_cut_Probe_006"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_007",
            "deque_steal_tail_productiontrace",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "HyperScaleDB_ForkjoinWorksteal",
            63,
            3,
            2.05,
            96.0,
            "ForkjoinWorkstealProductionTrace_deque_steal_tail_Probe_007"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_008",
            "threshold_granularity_baseline",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "DevProductivity_ForkjoinWorksteal",
            95,
            4,
            2.2,
            93.1,
            "ForkjoinWorkstealBaseline_threshold_granularity_Probe_008"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_009",
            "parallel_stream_trap_streamingload",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "RealTimeAds_ForkjoinWorksteal",
            133,
            5,
            1.0,
            88.4,
            "ForkjoinWorkstealStreamingLoad_parallel_stream_trap_Probe_009"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_010",
            "cpu_bound_split_scaleout",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "DistributedKV_ForkjoinWorksteal",
            175,
            1,
            1.15,
            82.5,
            "ForkjoinWorkstealScaleOut_cpu_bound_split_Probe_010"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_011",
            "recursive_task_cut_latencybudget",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "CloudInfra_ForkjoinWorksteal",
            245,
            2,
            1.3,
            73.8,
            "ForkjoinWorkstealLatencyBudget_recursive_task_cut_Probe_011"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_012",
            "deque_steal_tail_memoryceiling",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "HyperScaleDB_ForkjoinWorksteal",
            75,
            3,
            1.45,
            92.4,
            "ForkjoinWorkstealMemoryCeiling_deque_steal_tail_Probe_012"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_013",
            "threshold_granularity_regressioncheck",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "DevProductivity_ForkjoinWorksteal",
            93,
            4,
            1.6,
            89.4,
            "ForkjoinWorkstealRegressionCheck_threshold_granularity_Probe_013"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_014",
            "parallel_stream_trap_zerodowntime",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "RealTimeAds_ForkjoinWorksteal",
            125,
            5,
            1.75,
            94.5,
            "ForkjoinWorkstealZeroDowntime_parallel_stream_trap_Probe_014"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_015",
            "cpu_bound_split_staffreview",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "DistributedKV_ForkjoinWorksteal",
            163,
            1,
            1.9,
            89.8,
            "ForkjoinWorkstealStaffReview_cpu_bound_split_Probe_015"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_016",
            "recursive_task_cut_edgeboundary",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "CloudInfra_ForkjoinWorksteal",
            205,
            2,
            2.05,
            83.9,
            "ForkjoinWorkstealEdgeBoundary_recursive_task_cut_Probe_016"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_017",
            "deque_steal_tail_faultrecovery",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "HyperScaleDB_ForkjoinWorksteal",
            190,
            3,
            2.2,
            75.2,
            "ForkjoinWorkstealFaultRecovery_deque_steal_tail_Probe_017"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_018",
            "threshold_granularity_shardrebalance",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "DevProductivity_ForkjoinWorksteal",
            20,
            4,
            1.0,
            93.8,
            "ForkjoinWorkstealShardRebalance_threshold_granularity_Probe_018"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_019",
            "parallel_stream_trap_lockcontention",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "RealTimeAds_ForkjoinWorksteal",
            38,
            5,
            1.15,
            90.8,
            "ForkjoinWorkstealLockContention_parallel_stream_trap_Probe_019"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_020",
            "cpu_bound_split_invariantaudit",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "DistributedKV_ForkjoinWorksteal",
            70,
            1,
            1.3,
            86.1,
            "ForkjoinWorkstealInvariantAudit_cpu_bound_split_Probe_020"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_021",
            "recursive_task_cut_failoverdrill",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "CloudInfra_ForkjoinWorksteal",
            108,
            2,
            1.45,
            91.2,
            "ForkjoinWorkstealFailoverDrill_recursive_task_cut_Probe_021"
        ));
        return batch;
    }

    private static List<ForkjoinWorkstealScenarioSpec> loadPhaseTwoEntries() {
        List<ForkjoinWorkstealScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_022",
            "deque_steal_tail_lockcontention",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "FinTechLedger_ForkjoinWorksteal",
            215,
            3,
            1.6,
            78.0,
            "ForkjoinWorkstealLockContention_deque_steal_tail_Probe_022"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_023",
            "threshold_granularity_invariantaudit",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "EdgeSecurity_ForkjoinWorksteal",
            45,
            4,
            1.75,
            96.0,
            "ForkjoinWorkstealInvariantAudit_threshold_granularity_Probe_023"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_024",
            "parallel_stream_trap_failoverdrill",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "CorePlatform_ForkjoinWorksteal",
            63,
            5,
            1.9,
            93.6,
            "ForkjoinWorkstealFailoverDrill_parallel_stream_trap_Probe_024"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_025",
            "cpu_bound_split_productiontrace",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "AutonomousML_ForkjoinWorksteal",
            95,
            1,
            2.05,
            88.9,
            "ForkjoinWorkstealProductionTrace_cpu_bound_split_Probe_025"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_026",
            "recursive_task_cut_baseline",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "StreamIngest_ForkjoinWorksteal",
            133,
            2,
            2.2,
            84.2,
            "ForkjoinWorkstealBaseline_recursive_task_cut_Probe_026"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_027",
            "deque_steal_tail_streamingload",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "FinTechLedger_ForkjoinWorksteal",
            175,
            3,
            1.0,
            78.3,
            "ForkjoinWorkstealStreamingLoad_deque_steal_tail_Probe_027"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_028",
            "threshold_granularity_scaleout",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "EdgeSecurity_ForkjoinWorksteal",
            245,
            4,
            1.15,
            79.4,
            "ForkjoinWorkstealScaleOut_threshold_granularity_Probe_028"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_029",
            "parallel_stream_trap_latencybudget",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "CorePlatform_ForkjoinWorksteal",
            75,
            5,
            1.3,
            96.0,
            "ForkjoinWorkstealLatencyBudget_parallel_stream_trap_Probe_029"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_030",
            "cpu_bound_split_memoryceiling",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "AutonomousML_ForkjoinWorksteal",
            93,
            1,
            1.45,
            95.0,
            "ForkjoinWorkstealMemoryCeiling_cpu_bound_split_Probe_030"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_031",
            "recursive_task_cut_regressioncheck",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "StreamIngest_ForkjoinWorksteal",
            125,
            2,
            1.6,
            90.3,
            "ForkjoinWorkstealRegressionCheck_recursive_task_cut_Probe_031"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_032",
            "deque_steal_tail_zerodowntime",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "FinTechLedger_ForkjoinWorksteal",
            163,
            3,
            1.75,
            85.6,
            "ForkjoinWorkstealZeroDowntime_deque_steal_tail_Probe_032"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_033",
            "threshold_granularity_staffreview",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "EdgeSecurity_ForkjoinWorksteal",
            205,
            4,
            1.9,
            79.7,
            "ForkjoinWorkstealStaffReview_threshold_granularity_Probe_033"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_034",
            "parallel_stream_trap_edgeboundary",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "CorePlatform_ForkjoinWorksteal",
            190,
            5,
            2.05,
            71.0,
            "ForkjoinWorkstealEdgeBoundary_parallel_stream_trap_Probe_034"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_035",
            "cpu_bound_split_faultrecovery",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "AutonomousML_ForkjoinWorksteal",
            20,
            1,
            2.2,
            96.0,
            "ForkjoinWorkstealFaultRecovery_cpu_bound_split_Probe_035"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_036",
            "recursive_task_cut_shardrebalance",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "StreamIngest_ForkjoinWorksteal",
            38,
            2,
            1.0,
            96.0,
            "ForkjoinWorkstealShardRebalance_recursive_task_cut_Probe_036"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_037",
            "deque_steal_tail_lockcontention",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "FinTechLedger_ForkjoinWorksteal",
            70,
            3,
            1.15,
            91.7,
            "ForkjoinWorkstealLockContention_deque_steal_tail_Probe_037"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_038",
            "threshold_granularity_invariantaudit",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "EdgeSecurity_ForkjoinWorksteal",
            108,
            4,
            1.3,
            87.0,
            "ForkjoinWorkstealInvariantAudit_threshold_granularity_Probe_038"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_039",
            "parallel_stream_trap_failoverdrill",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "CorePlatform_ForkjoinWorksteal",
            150,
            5,
            1.45,
            81.1,
            "ForkjoinWorkstealFailoverDrill_parallel_stream_trap_Probe_039"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_040",
            "cpu_bound_split_productiontrace",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "AutonomousML_ForkjoinWorksteal",
            220,
            1,
            1.6,
            72.4,
            "ForkjoinWorkstealProductionTrace_cpu_bound_split_Probe_040"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_041",
            "recursive_task_cut_baseline",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "StreamIngest_ForkjoinWorksteal",
            50,
            2,
            1.75,
            91.0,
            "ForkjoinWorkstealBaseline_recursive_task_cut_Probe_041"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_042",
            "deque_steal_tail_streamingload",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "FinTechLedger_ForkjoinWorksteal",
            68,
            3,
            1.9,
            96.0,
            "ForkjoinWorkstealStreamingLoad_deque_steal_tail_Probe_042"
        ));
        return batch;
    }

    private static List<ForkjoinWorkstealScenarioSpec> loadPhaseThreeEntries() {
        List<ForkjoinWorkstealScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_043",
            "threshold_granularity_productiontrace",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "RealTimeAds_ForkjoinWorksteal",
            133,
            4,
            2.05,
            89.8,
            "ForkjoinWorkstealProductionTrace_threshold_granularity_Probe_043"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_044",
            "parallel_stream_trap_baseline",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "DistributedKV_ForkjoinWorksteal",
            175,
            5,
            2.2,
            83.9,
            "ForkjoinWorkstealBaseline_parallel_stream_trap_Probe_044"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_045",
            "cpu_bound_split_streamingload",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "CloudInfra_ForkjoinWorksteal",
            245,
            1,
            1.0,
            75.2,
            "ForkjoinWorkstealStreamingLoad_cpu_bound_split_Probe_045"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_046",
            "recursive_task_cut_scaleout",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "HyperScaleDB_ForkjoinWorksteal",
            75,
            2,
            1.15,
            93.8,
            "ForkjoinWorkstealScaleOut_recursive_task_cut_Probe_046"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_047",
            "deque_steal_tail_latencybudget",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "DevProductivity_ForkjoinWorksteal",
            93,
            3,
            1.3,
            90.8,
            "ForkjoinWorkstealLatencyBudget_deque_steal_tail_Probe_047"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_048",
            "threshold_granularity_memoryceiling",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "RealTimeAds_ForkjoinWorksteal",
            125,
            4,
            1.45,
            86.1,
            "ForkjoinWorkstealMemoryCeiling_threshold_granularity_Probe_048"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_049",
            "parallel_stream_trap_regressioncheck",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "DistributedKV_ForkjoinWorksteal",
            163,
            5,
            1.6,
            91.2,
            "ForkjoinWorkstealRegressionCheck_parallel_stream_trap_Probe_049"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_050",
            "cpu_bound_split_zerodowntime",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "CloudInfra_ForkjoinWorksteal",
            205,
            1,
            1.75,
            85.3,
            "ForkjoinWorkstealZeroDowntime_cpu_bound_split_Probe_050"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_051",
            "recursive_task_cut_staffreview",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "HyperScaleDB_ForkjoinWorksteal",
            190,
            2,
            1.9,
            76.6,
            "ForkjoinWorkstealStaffReview_recursive_task_cut_Probe_051"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_052",
            "deque_steal_tail_edgeboundary",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "DevProductivity_ForkjoinWorksteal",
            20,
            3,
            2.05,
            95.2,
            "ForkjoinWorkstealEdgeBoundary_deque_steal_tail_Probe_052"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_053",
            "threshold_granularity_faultrecovery",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "RealTimeAds_ForkjoinWorksteal",
            38,
            4,
            2.2,
            92.2,
            "ForkjoinWorkstealFaultRecovery_threshold_granularity_Probe_053"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_054",
            "parallel_stream_trap_shardrebalance",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "DistributedKV_ForkjoinWorksteal",
            70,
            5,
            1.0,
            87.5,
            "ForkjoinWorkstealShardRebalance_parallel_stream_trap_Probe_054"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_055",
            "cpu_bound_split_lockcontention",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "CloudInfra_ForkjoinWorksteal",
            108,
            1,
            1.15,
            82.8,
            "ForkjoinWorkstealLockContention_cpu_bound_split_Probe_055"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_056",
            "recursive_task_cut_invariantaudit",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "HyperScaleDB_ForkjoinWorksteal",
            150,
            2,
            1.3,
            86.7,
            "ForkjoinWorkstealInvariantAudit_recursive_task_cut_Probe_056"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_057",
            "deque_steal_tail_failoverdrill",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "DevProductivity_ForkjoinWorksteal",
            220,
            3,
            1.45,
            78.0,
            "ForkjoinWorkstealFailoverDrill_deque_steal_tail_Probe_057"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_058",
            "threshold_granularity_productiontrace",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "RealTimeAds_ForkjoinWorksteal",
            50,
            4,
            1.6,
            96.0,
            "ForkjoinWorkstealProductionTrace_threshold_granularity_Probe_058"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_059",
            "parallel_stream_trap_baseline",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "DistributedKV_ForkjoinWorksteal",
            68,
            5,
            1.75,
            93.6,
            "ForkjoinWorkstealBaseline_parallel_stream_trap_Probe_059"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_060",
            "cpu_bound_split_streamingload",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "CloudInfra_ForkjoinWorksteal",
            100,
            1,
            1.9,
            88.9,
            "ForkjoinWorkstealStreamingLoad_cpu_bound_split_Probe_060"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_061",
            "recursive_task_cut_scaleout",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "HyperScaleDB_ForkjoinWorksteal",
            138,
            2,
            2.05,
            84.2,
            "ForkjoinWorkstealScaleOut_recursive_task_cut_Probe_061"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_062",
            "deque_steal_tail_latencybudget",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "DevProductivity_ForkjoinWorksteal",
            180,
            3,
            2.2,
            78.3,
            "ForkjoinWorkstealLatencyBudget_deque_steal_tail_Probe_062"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_063",
            "threshold_granularity_memoryceiling",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "RealTimeAds_ForkjoinWorksteal",
            250,
            4,
            1.0,
            79.4,
            "ForkjoinWorkstealMemoryCeiling_threshold_granularity_Probe_063"
        ));
        return batch;
    }

    private static List<ForkjoinWorkstealScenarioSpec> loadPhaseFourEntries() {
        List<ForkjoinWorkstealScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_064",
            "parallel_stream_trap_scaleout",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "AutonomousML_ForkjoinWorksteal",
            93,
            5,
            1.15,
            96.0,
            "ForkjoinWorkstealScaleOut_parallel_stream_trap_Probe_064"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_065",
            "cpu_bound_split_latencybudget",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "StreamIngest_ForkjoinWorksteal",
            125,
            1,
            1.3,
            91.7,
            "ForkjoinWorkstealLatencyBudget_cpu_bound_split_Probe_065"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_066",
            "recursive_task_cut_memoryceiling",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "FinTechLedger_ForkjoinWorksteal",
            163,
            2,
            1.45,
            87.0,
            "ForkjoinWorkstealMemoryCeiling_recursive_task_cut_Probe_066"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_067",
            "deque_steal_tail_regressioncheck",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "EdgeSecurity_ForkjoinWorksteal",
            205,
            3,
            1.6,
            81.1,
            "ForkjoinWorkstealRegressionCheck_deque_steal_tail_Probe_067"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_068",
            "threshold_granularity_zerodowntime",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "CorePlatform_ForkjoinWorksteal",
            190,
            4,
            1.75,
            72.4,
            "ForkjoinWorkstealZeroDowntime_threshold_granularity_Probe_068"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_069",
            "parallel_stream_trap_staffreview",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "AutonomousML_ForkjoinWorksteal",
            20,
            5,
            1.9,
            91.0,
            "ForkjoinWorkstealStaffReview_parallel_stream_trap_Probe_069"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_070",
            "cpu_bound_split_edgeboundary",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "StreamIngest_ForkjoinWorksteal",
            38,
            1,
            2.05,
            96.0,
            "ForkjoinWorkstealEdgeBoundary_cpu_bound_split_Probe_070"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_071",
            "recursive_task_cut_faultrecovery",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "FinTechLedger_ForkjoinWorksteal",
            70,
            2,
            2.2,
            93.1,
            "ForkjoinWorkstealFaultRecovery_recursive_task_cut_Probe_071"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_072",
            "deque_steal_tail_shardrebalance",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "EdgeSecurity_ForkjoinWorksteal",
            108,
            3,
            1.0,
            88.4,
            "ForkjoinWorkstealShardRebalance_deque_steal_tail_Probe_072"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_073",
            "threshold_granularity_lockcontention",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "CorePlatform_ForkjoinWorksteal",
            150,
            4,
            1.15,
            82.5,
            "ForkjoinWorkstealLockContention_threshold_granularity_Probe_073"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_074",
            "parallel_stream_trap_invariantaudit",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "AutonomousML_ForkjoinWorksteal",
            220,
            5,
            1.3,
            73.8,
            "ForkjoinWorkstealInvariantAudit_parallel_stream_trap_Probe_074"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_075",
            "cpu_bound_split_failoverdrill",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "StreamIngest_ForkjoinWorksteal",
            50,
            1,
            1.45,
            92.4,
            "ForkjoinWorkstealFailoverDrill_cpu_bound_split_Probe_075"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_076",
            "recursive_task_cut_productiontrace",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "FinTechLedger_ForkjoinWorksteal",
            68,
            2,
            1.6,
            89.4,
            "ForkjoinWorkstealProductionTrace_recursive_task_cut_Probe_076"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_077",
            "deque_steal_tail_baseline",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "EdgeSecurity_ForkjoinWorksteal",
            100,
            3,
            1.75,
            94.5,
            "ForkjoinWorkstealBaseline_deque_steal_tail_Probe_077"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_078",
            "threshold_granularity_streamingload",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "CorePlatform_ForkjoinWorksteal",
            138,
            4,
            1.9,
            89.8,
            "ForkjoinWorkstealStreamingLoad_threshold_granularity_Probe_078"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_079",
            "parallel_stream_trap_scaleout",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "AutonomousML_ForkjoinWorksteal",
            180,
            5,
            2.05,
            83.9,
            "ForkjoinWorkstealScaleOut_parallel_stream_trap_Probe_079"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_080",
            "cpu_bound_split_latencybudget",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "StreamIngest_ForkjoinWorksteal",
            250,
            1,
            2.2,
            75.2,
            "ForkjoinWorkstealLatencyBudget_cpu_bound_split_Probe_080"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_081",
            "recursive_task_cut_memoryceiling",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "FinTechLedger_ForkjoinWorksteal",
            80,
            2,
            1.0,
            93.8,
            "ForkjoinWorkstealMemoryCeiling_recursive_task_cut_Probe_081"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_082",
            "deque_steal_tail_regressioncheck",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "EdgeSecurity_ForkjoinWorksteal",
            98,
            3,
            1.15,
            90.8,
            "ForkjoinWorkstealRegressionCheck_deque_steal_tail_Probe_082"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_083",
            "threshold_granularity_zerodowntime",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "CorePlatform_ForkjoinWorksteal",
            130,
            4,
            1.3,
            86.1,
            "ForkjoinWorkstealZeroDowntime_threshold_granularity_Probe_083"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_084",
            "parallel_stream_trap_staffreview",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "AutonomousML_ForkjoinWorksteal",
            168,
            5,
            1.45,
            91.2,
            "ForkjoinWorkstealStaffReview_parallel_stream_trap_Probe_084"
        ));
        return batch;
    }

    private static List<ForkjoinWorkstealScenarioSpec> loadPhaseFiveEntries() {
        List<ForkjoinWorkstealScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_085",
            "cpu_bound_split_regressioncheck",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "HyperScaleDB_ForkjoinWorksteal",
            190,
            1,
            1.6,
            78.0,
            "ForkjoinWorkstealRegressionCheck_cpu_bound_split_Probe_085"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_086",
            "recursive_task_cut_zerodowntime",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "DevProductivity_ForkjoinWorksteal",
            20,
            2,
            1.75,
            96.0,
            "ForkjoinWorkstealZeroDowntime_recursive_task_cut_Probe_086"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_087",
            "deque_steal_tail_staffreview",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "RealTimeAds_ForkjoinWorksteal",
            38,
            3,
            1.9,
            93.6,
            "ForkjoinWorkstealStaffReview_deque_steal_tail_Probe_087"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_088",
            "threshold_granularity_edgeboundary",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "DistributedKV_ForkjoinWorksteal",
            70,
            4,
            2.05,
            88.9,
            "ForkjoinWorkstealEdgeBoundary_threshold_granularity_Probe_088"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_089",
            "parallel_stream_trap_faultrecovery",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "CloudInfra_ForkjoinWorksteal",
            108,
            5,
            2.2,
            84.2,
            "ForkjoinWorkstealFaultRecovery_parallel_stream_trap_Probe_089"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_090",
            "cpu_bound_split_shardrebalance",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "HyperScaleDB_ForkjoinWorksteal",
            150,
            1,
            1.0,
            78.3,
            "ForkjoinWorkstealShardRebalance_cpu_bound_split_Probe_090"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_091",
            "recursive_task_cut_lockcontention",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "DevProductivity_ForkjoinWorksteal",
            220,
            2,
            1.15,
            79.4,
            "ForkjoinWorkstealLockContention_recursive_task_cut_Probe_091"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_092",
            "deque_steal_tail_invariantaudit",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "RealTimeAds_ForkjoinWorksteal",
            50,
            3,
            1.3,
            96.0,
            "ForkjoinWorkstealInvariantAudit_deque_steal_tail_Probe_092"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_093",
            "threshold_granularity_failoverdrill",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "DistributedKV_ForkjoinWorksteal",
            68,
            4,
            1.45,
            95.0,
            "ForkjoinWorkstealFailoverDrill_threshold_granularity_Probe_093"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_094",
            "parallel_stream_trap_productiontrace",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "CloudInfra_ForkjoinWorksteal",
            100,
            5,
            1.6,
            90.3,
            "ForkjoinWorkstealProductionTrace_parallel_stream_trap_Probe_094"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_095",
            "cpu_bound_split_baseline",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "HyperScaleDB_ForkjoinWorksteal",
            138,
            1,
            1.75,
            85.6,
            "ForkjoinWorkstealBaseline_cpu_bound_split_Probe_095"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_096",
            "recursive_task_cut_streamingload",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "DevProductivity_ForkjoinWorksteal",
            180,
            2,
            1.9,
            79.7,
            "ForkjoinWorkstealStreamingLoad_recursive_task_cut_Probe_096"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_097",
            "deque_steal_tail_scaleout",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "RealTimeAds_ForkjoinWorksteal",
            250,
            3,
            2.05,
            71.0,
            "ForkjoinWorkstealScaleOut_deque_steal_tail_Probe_097"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_098",
            "threshold_granularity_latencybudget",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "DistributedKV_ForkjoinWorksteal",
            80,
            4,
            2.2,
            96.0,
            "ForkjoinWorkstealLatencyBudget_threshold_granularity_Probe_098"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_099",
            "parallel_stream_trap_memoryceiling",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "CloudInfra_ForkjoinWorksteal",
            98,
            5,
            1.0,
            96.0,
            "ForkjoinWorkstealMemoryCeiling_parallel_stream_trap_Probe_099"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_100",
            "cpu_bound_split_regressioncheck",
            "O_N_LINEAR_FORKJOINWORKSTEAL",
            "HyperScaleDB_ForkjoinWorksteal",
            130,
            1,
            1.15,
            91.7,
            "ForkjoinWorkstealRegressionCheck_cpu_bound_split_Probe_100"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_recursive_task_cut_101",
            "recursive_task_cut_zerodowntime",
            "O_N_LOG_N_FORKJOINWORKSTEAL",
            "DevProductivity_ForkjoinWorksteal",
            168,
            2,
            1.3,
            87.0,
            "ForkjoinWorkstealZeroDowntime_recursive_task_cut_Probe_101"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_deque_steal_tail_102",
            "deque_steal_tail_staffreview",
            "O_N_SQRT_N_FORKJOINWORKSTEAL",
            "RealTimeAds_ForkjoinWorksteal",
            125,
            3,
            1.45,
            81.1,
            "ForkjoinWorkstealStaffReview_deque_steal_tail_Probe_102"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_threshold_granularity_103",
            "threshold_granularity_edgeboundary",
            "O_N_2_QUAD_FORKJOINWORKSTEAL",
            "DistributedKV_ForkjoinWorksteal",
            195,
            4,
            1.6,
            72.4,
            "ForkjoinWorkstealEdgeBoundary_threshold_granularity_Probe_103"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_parallel_stream_trap_104",
            "parallel_stream_trap_faultrecovery",
            "O_1_CONST_FORKJOINWORKSTEAL",
            "CloudInfra_ForkjoinWorksteal",
            25,
            5,
            1.75,
            91.0,
            "ForkjoinWorkstealFaultRecovery_parallel_stream_trap_Probe_104"
        ));
        batch.add(new ForkjoinWorkstealScenarioSpec(
            "forkjoin_worksteal_cpu_bound_split_105",
            "cpu_bound_split_shardrebalance",
            "O_LOG_N_FORKJOINWORKSTEAL",
            "HyperScaleDB_ForkjoinWorksteal",
            43,
            1,
            1.9,
            96.0,
            "ForkjoinWorkstealShardRebalance_cpu_bound_split_Probe_105"
        ));
        return batch;
    }

    public double computeForkjoinWorkstealRecursiveTaskCutMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ForkjoinWorksteal.recursive_task_cut");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeForkjoinWorkstealDequeStealTailMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ForkjoinWorksteal.deque_steal_tail");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeForkjoinWorkstealThresholdGranularityMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ForkjoinWorksteal.threshold_granularity");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeForkjoinWorkstealParallelStreamTrapMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ForkjoinWorksteal.parallel_stream_trap");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeForkjoinWorkstealCpuBoundSplitMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ForkjoinWorksteal.cpu_bound_split");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
