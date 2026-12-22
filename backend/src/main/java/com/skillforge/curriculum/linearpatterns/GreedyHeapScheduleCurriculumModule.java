package com.skillforge.curriculum.linearpatterns;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class GreedyHeapScheduleCurriculumModule {

    public record GreedyHeapScheduleScenarioSpec(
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

    public record GreedyHeapScheduleEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<GreedyHeapScheduleScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, GreedyHeapScheduleScenarioSpec> registryIndex = new LinkedHashMap<>();

    public GreedyHeapScheduleCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<GreedyHeapScheduleScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public GreedyHeapScheduleEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<GreedyHeapScheduleScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new GreedyHeapScheduleEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<GreedyHeapScheduleScenarioSpec> loadPhaseOneEntries() {
        List<GreedyHeapScheduleScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_001",
            "huffman_merge_edgeboundary",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "CloudInfra_GreedyHeapSchedule",
            33,
            2,
            1.15,
            96.0,
            "GreedyHeapScheduleEdgeBoundary_huffman_merge_Probe_001"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_002",
            "task_cooldown_faultrecovery",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "HyperScaleDB_GreedyHeapSchedule",
            65,
            3,
            1.3,
            91.7,
            "GreedyHeapScheduleFaultRecovery_task_cooldown_Probe_002"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_003",
            "gas_station_circuit_shardrebalance",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "DevProductivity_GreedyHeapSchedule",
            103,
            4,
            1.45,
            87.0,
            "GreedyHeapScheduleShardRebalance_gas_station_circuit_Probe_003"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_004",
            "jump_reach_lockcontention",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "RealTimeAds_GreedyHeapSchedule",
            145,
            5,
            1.6,
            81.1,
            "GreedyHeapScheduleLockContention_jump_reach_Probe_004"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_005",
            "fractional_ratio_invariantaudit",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "DistributedKV_GreedyHeapSchedule",
            215,
            1,
            1.75,
            72.4,
            "GreedyHeapScheduleInvariantAudit_fractional_ratio_Probe_005"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_006",
            "huffman_merge_failoverdrill",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "CloudInfra_GreedyHeapSchedule",
            45,
            2,
            1.9,
            91.0,
            "GreedyHeapScheduleFailoverDrill_huffman_merge_Probe_006"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_007",
            "task_cooldown_productiontrace",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "HyperScaleDB_GreedyHeapSchedule",
            63,
            3,
            2.05,
            96.0,
            "GreedyHeapScheduleProductionTrace_task_cooldown_Probe_007"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_008",
            "gas_station_circuit_baseline",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "DevProductivity_GreedyHeapSchedule",
            95,
            4,
            2.2,
            93.1,
            "GreedyHeapScheduleBaseline_gas_station_circuit_Probe_008"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_009",
            "jump_reach_streamingload",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "RealTimeAds_GreedyHeapSchedule",
            133,
            5,
            1.0,
            88.4,
            "GreedyHeapScheduleStreamingLoad_jump_reach_Probe_009"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_010",
            "fractional_ratio_scaleout",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "DistributedKV_GreedyHeapSchedule",
            175,
            1,
            1.15,
            82.5,
            "GreedyHeapScheduleScaleOut_fractional_ratio_Probe_010"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_011",
            "huffman_merge_latencybudget",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "CloudInfra_GreedyHeapSchedule",
            245,
            2,
            1.3,
            73.8,
            "GreedyHeapScheduleLatencyBudget_huffman_merge_Probe_011"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_012",
            "task_cooldown_memoryceiling",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "HyperScaleDB_GreedyHeapSchedule",
            75,
            3,
            1.45,
            92.4,
            "GreedyHeapScheduleMemoryCeiling_task_cooldown_Probe_012"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_013",
            "gas_station_circuit_regressioncheck",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "DevProductivity_GreedyHeapSchedule",
            93,
            4,
            1.6,
            89.4,
            "GreedyHeapScheduleRegressionCheck_gas_station_circuit_Probe_013"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_014",
            "jump_reach_zerodowntime",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "RealTimeAds_GreedyHeapSchedule",
            125,
            5,
            1.75,
            94.5,
            "GreedyHeapScheduleZeroDowntime_jump_reach_Probe_014"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_015",
            "fractional_ratio_staffreview",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "DistributedKV_GreedyHeapSchedule",
            163,
            1,
            1.9,
            89.8,
            "GreedyHeapScheduleStaffReview_fractional_ratio_Probe_015"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_016",
            "huffman_merge_edgeboundary",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "CloudInfra_GreedyHeapSchedule",
            205,
            2,
            2.05,
            83.9,
            "GreedyHeapScheduleEdgeBoundary_huffman_merge_Probe_016"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_017",
            "task_cooldown_faultrecovery",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "HyperScaleDB_GreedyHeapSchedule",
            190,
            3,
            2.2,
            75.2,
            "GreedyHeapScheduleFaultRecovery_task_cooldown_Probe_017"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_018",
            "gas_station_circuit_shardrebalance",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "DevProductivity_GreedyHeapSchedule",
            20,
            4,
            1.0,
            93.8,
            "GreedyHeapScheduleShardRebalance_gas_station_circuit_Probe_018"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_019",
            "jump_reach_lockcontention",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "RealTimeAds_GreedyHeapSchedule",
            38,
            5,
            1.15,
            90.8,
            "GreedyHeapScheduleLockContention_jump_reach_Probe_019"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_020",
            "fractional_ratio_invariantaudit",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "DistributedKV_GreedyHeapSchedule",
            70,
            1,
            1.3,
            86.1,
            "GreedyHeapScheduleInvariantAudit_fractional_ratio_Probe_020"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_021",
            "huffman_merge_failoverdrill",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "CloudInfra_GreedyHeapSchedule",
            108,
            2,
            1.45,
            91.2,
            "GreedyHeapScheduleFailoverDrill_huffman_merge_Probe_021"
        ));
        return batch;
    }

    private static List<GreedyHeapScheduleScenarioSpec> loadPhaseTwoEntries() {
        List<GreedyHeapScheduleScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_022",
            "task_cooldown_lockcontention",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "FinTechLedger_GreedyHeapSchedule",
            215,
            3,
            1.6,
            78.0,
            "GreedyHeapScheduleLockContention_task_cooldown_Probe_022"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_023",
            "gas_station_circuit_invariantaudit",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "EdgeSecurity_GreedyHeapSchedule",
            45,
            4,
            1.75,
            96.0,
            "GreedyHeapScheduleInvariantAudit_gas_station_circuit_Probe_023"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_024",
            "jump_reach_failoverdrill",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "CorePlatform_GreedyHeapSchedule",
            63,
            5,
            1.9,
            93.6,
            "GreedyHeapScheduleFailoverDrill_jump_reach_Probe_024"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_025",
            "fractional_ratio_productiontrace",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "AutonomousML_GreedyHeapSchedule",
            95,
            1,
            2.05,
            88.9,
            "GreedyHeapScheduleProductionTrace_fractional_ratio_Probe_025"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_026",
            "huffman_merge_baseline",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "StreamIngest_GreedyHeapSchedule",
            133,
            2,
            2.2,
            84.2,
            "GreedyHeapScheduleBaseline_huffman_merge_Probe_026"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_027",
            "task_cooldown_streamingload",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "FinTechLedger_GreedyHeapSchedule",
            175,
            3,
            1.0,
            78.3,
            "GreedyHeapScheduleStreamingLoad_task_cooldown_Probe_027"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_028",
            "gas_station_circuit_scaleout",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "EdgeSecurity_GreedyHeapSchedule",
            245,
            4,
            1.15,
            79.4,
            "GreedyHeapScheduleScaleOut_gas_station_circuit_Probe_028"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_029",
            "jump_reach_latencybudget",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "CorePlatform_GreedyHeapSchedule",
            75,
            5,
            1.3,
            96.0,
            "GreedyHeapScheduleLatencyBudget_jump_reach_Probe_029"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_030",
            "fractional_ratio_memoryceiling",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "AutonomousML_GreedyHeapSchedule",
            93,
            1,
            1.45,
            95.0,
            "GreedyHeapScheduleMemoryCeiling_fractional_ratio_Probe_030"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_031",
            "huffman_merge_regressioncheck",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "StreamIngest_GreedyHeapSchedule",
            125,
            2,
            1.6,
            90.3,
            "GreedyHeapScheduleRegressionCheck_huffman_merge_Probe_031"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_032",
            "task_cooldown_zerodowntime",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "FinTechLedger_GreedyHeapSchedule",
            163,
            3,
            1.75,
            85.6,
            "GreedyHeapScheduleZeroDowntime_task_cooldown_Probe_032"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_033",
            "gas_station_circuit_staffreview",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "EdgeSecurity_GreedyHeapSchedule",
            205,
            4,
            1.9,
            79.7,
            "GreedyHeapScheduleStaffReview_gas_station_circuit_Probe_033"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_034",
            "jump_reach_edgeboundary",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "CorePlatform_GreedyHeapSchedule",
            190,
            5,
            2.05,
            71.0,
            "GreedyHeapScheduleEdgeBoundary_jump_reach_Probe_034"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_035",
            "fractional_ratio_faultrecovery",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "AutonomousML_GreedyHeapSchedule",
            20,
            1,
            2.2,
            96.0,
            "GreedyHeapScheduleFaultRecovery_fractional_ratio_Probe_035"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_036",
            "huffman_merge_shardrebalance",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "StreamIngest_GreedyHeapSchedule",
            38,
            2,
            1.0,
            96.0,
            "GreedyHeapScheduleShardRebalance_huffman_merge_Probe_036"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_037",
            "task_cooldown_lockcontention",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "FinTechLedger_GreedyHeapSchedule",
            70,
            3,
            1.15,
            91.7,
            "GreedyHeapScheduleLockContention_task_cooldown_Probe_037"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_038",
            "gas_station_circuit_invariantaudit",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "EdgeSecurity_GreedyHeapSchedule",
            108,
            4,
            1.3,
            87.0,
            "GreedyHeapScheduleInvariantAudit_gas_station_circuit_Probe_038"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_039",
            "jump_reach_failoverdrill",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "CorePlatform_GreedyHeapSchedule",
            150,
            5,
            1.45,
            81.1,
            "GreedyHeapScheduleFailoverDrill_jump_reach_Probe_039"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_040",
            "fractional_ratio_productiontrace",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "AutonomousML_GreedyHeapSchedule",
            220,
            1,
            1.6,
            72.4,
            "GreedyHeapScheduleProductionTrace_fractional_ratio_Probe_040"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_041",
            "huffman_merge_baseline",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "StreamIngest_GreedyHeapSchedule",
            50,
            2,
            1.75,
            91.0,
            "GreedyHeapScheduleBaseline_huffman_merge_Probe_041"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_042",
            "task_cooldown_streamingload",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "FinTechLedger_GreedyHeapSchedule",
            68,
            3,
            1.9,
            96.0,
            "GreedyHeapScheduleStreamingLoad_task_cooldown_Probe_042"
        ));
        return batch;
    }

    private static List<GreedyHeapScheduleScenarioSpec> loadPhaseThreeEntries() {
        List<GreedyHeapScheduleScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_043",
            "gas_station_circuit_productiontrace",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "RealTimeAds_GreedyHeapSchedule",
            133,
            4,
            2.05,
            89.8,
            "GreedyHeapScheduleProductionTrace_gas_station_circuit_Probe_043"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_044",
            "jump_reach_baseline",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "DistributedKV_GreedyHeapSchedule",
            175,
            5,
            2.2,
            83.9,
            "GreedyHeapScheduleBaseline_jump_reach_Probe_044"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_045",
            "fractional_ratio_streamingload",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "CloudInfra_GreedyHeapSchedule",
            245,
            1,
            1.0,
            75.2,
            "GreedyHeapScheduleStreamingLoad_fractional_ratio_Probe_045"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_046",
            "huffman_merge_scaleout",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "HyperScaleDB_GreedyHeapSchedule",
            75,
            2,
            1.15,
            93.8,
            "GreedyHeapScheduleScaleOut_huffman_merge_Probe_046"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_047",
            "task_cooldown_latencybudget",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "DevProductivity_GreedyHeapSchedule",
            93,
            3,
            1.3,
            90.8,
            "GreedyHeapScheduleLatencyBudget_task_cooldown_Probe_047"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_048",
            "gas_station_circuit_memoryceiling",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "RealTimeAds_GreedyHeapSchedule",
            125,
            4,
            1.45,
            86.1,
            "GreedyHeapScheduleMemoryCeiling_gas_station_circuit_Probe_048"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_049",
            "jump_reach_regressioncheck",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "DistributedKV_GreedyHeapSchedule",
            163,
            5,
            1.6,
            91.2,
            "GreedyHeapScheduleRegressionCheck_jump_reach_Probe_049"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_050",
            "fractional_ratio_zerodowntime",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "CloudInfra_GreedyHeapSchedule",
            205,
            1,
            1.75,
            85.3,
            "GreedyHeapScheduleZeroDowntime_fractional_ratio_Probe_050"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_051",
            "huffman_merge_staffreview",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "HyperScaleDB_GreedyHeapSchedule",
            190,
            2,
            1.9,
            76.6,
            "GreedyHeapScheduleStaffReview_huffman_merge_Probe_051"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_052",
            "task_cooldown_edgeboundary",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "DevProductivity_GreedyHeapSchedule",
            20,
            3,
            2.05,
            95.2,
            "GreedyHeapScheduleEdgeBoundary_task_cooldown_Probe_052"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_053",
            "gas_station_circuit_faultrecovery",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "RealTimeAds_GreedyHeapSchedule",
            38,
            4,
            2.2,
            92.2,
            "GreedyHeapScheduleFaultRecovery_gas_station_circuit_Probe_053"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_054",
            "jump_reach_shardrebalance",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "DistributedKV_GreedyHeapSchedule",
            70,
            5,
            1.0,
            87.5,
            "GreedyHeapScheduleShardRebalance_jump_reach_Probe_054"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_055",
            "fractional_ratio_lockcontention",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "CloudInfra_GreedyHeapSchedule",
            108,
            1,
            1.15,
            82.8,
            "GreedyHeapScheduleLockContention_fractional_ratio_Probe_055"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_056",
            "huffman_merge_invariantaudit",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "HyperScaleDB_GreedyHeapSchedule",
            150,
            2,
            1.3,
            86.7,
            "GreedyHeapScheduleInvariantAudit_huffman_merge_Probe_056"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_057",
            "task_cooldown_failoverdrill",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "DevProductivity_GreedyHeapSchedule",
            220,
            3,
            1.45,
            78.0,
            "GreedyHeapScheduleFailoverDrill_task_cooldown_Probe_057"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_058",
            "gas_station_circuit_productiontrace",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "RealTimeAds_GreedyHeapSchedule",
            50,
            4,
            1.6,
            96.0,
            "GreedyHeapScheduleProductionTrace_gas_station_circuit_Probe_058"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_059",
            "jump_reach_baseline",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "DistributedKV_GreedyHeapSchedule",
            68,
            5,
            1.75,
            93.6,
            "GreedyHeapScheduleBaseline_jump_reach_Probe_059"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_060",
            "fractional_ratio_streamingload",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "CloudInfra_GreedyHeapSchedule",
            100,
            1,
            1.9,
            88.9,
            "GreedyHeapScheduleStreamingLoad_fractional_ratio_Probe_060"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_061",
            "huffman_merge_scaleout",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "HyperScaleDB_GreedyHeapSchedule",
            138,
            2,
            2.05,
            84.2,
            "GreedyHeapScheduleScaleOut_huffman_merge_Probe_061"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_062",
            "task_cooldown_latencybudget",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "DevProductivity_GreedyHeapSchedule",
            180,
            3,
            2.2,
            78.3,
            "GreedyHeapScheduleLatencyBudget_task_cooldown_Probe_062"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_063",
            "gas_station_circuit_memoryceiling",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "RealTimeAds_GreedyHeapSchedule",
            250,
            4,
            1.0,
            79.4,
            "GreedyHeapScheduleMemoryCeiling_gas_station_circuit_Probe_063"
        ));
        return batch;
    }

    private static List<GreedyHeapScheduleScenarioSpec> loadPhaseFourEntries() {
        List<GreedyHeapScheduleScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_064",
            "jump_reach_scaleout",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "AutonomousML_GreedyHeapSchedule",
            93,
            5,
            1.15,
            96.0,
            "GreedyHeapScheduleScaleOut_jump_reach_Probe_064"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_065",
            "fractional_ratio_latencybudget",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "StreamIngest_GreedyHeapSchedule",
            125,
            1,
            1.3,
            91.7,
            "GreedyHeapScheduleLatencyBudget_fractional_ratio_Probe_065"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_066",
            "huffman_merge_memoryceiling",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "FinTechLedger_GreedyHeapSchedule",
            163,
            2,
            1.45,
            87.0,
            "GreedyHeapScheduleMemoryCeiling_huffman_merge_Probe_066"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_067",
            "task_cooldown_regressioncheck",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "EdgeSecurity_GreedyHeapSchedule",
            205,
            3,
            1.6,
            81.1,
            "GreedyHeapScheduleRegressionCheck_task_cooldown_Probe_067"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_068",
            "gas_station_circuit_zerodowntime",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "CorePlatform_GreedyHeapSchedule",
            190,
            4,
            1.75,
            72.4,
            "GreedyHeapScheduleZeroDowntime_gas_station_circuit_Probe_068"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_069",
            "jump_reach_staffreview",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "AutonomousML_GreedyHeapSchedule",
            20,
            5,
            1.9,
            91.0,
            "GreedyHeapScheduleStaffReview_jump_reach_Probe_069"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_070",
            "fractional_ratio_edgeboundary",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "StreamIngest_GreedyHeapSchedule",
            38,
            1,
            2.05,
            96.0,
            "GreedyHeapScheduleEdgeBoundary_fractional_ratio_Probe_070"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_071",
            "huffman_merge_faultrecovery",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "FinTechLedger_GreedyHeapSchedule",
            70,
            2,
            2.2,
            93.1,
            "GreedyHeapScheduleFaultRecovery_huffman_merge_Probe_071"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_072",
            "task_cooldown_shardrebalance",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "EdgeSecurity_GreedyHeapSchedule",
            108,
            3,
            1.0,
            88.4,
            "GreedyHeapScheduleShardRebalance_task_cooldown_Probe_072"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_073",
            "gas_station_circuit_lockcontention",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "CorePlatform_GreedyHeapSchedule",
            150,
            4,
            1.15,
            82.5,
            "GreedyHeapScheduleLockContention_gas_station_circuit_Probe_073"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_074",
            "jump_reach_invariantaudit",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "AutonomousML_GreedyHeapSchedule",
            220,
            5,
            1.3,
            73.8,
            "GreedyHeapScheduleInvariantAudit_jump_reach_Probe_074"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_075",
            "fractional_ratio_failoverdrill",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "StreamIngest_GreedyHeapSchedule",
            50,
            1,
            1.45,
            92.4,
            "GreedyHeapScheduleFailoverDrill_fractional_ratio_Probe_075"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_076",
            "huffman_merge_productiontrace",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "FinTechLedger_GreedyHeapSchedule",
            68,
            2,
            1.6,
            89.4,
            "GreedyHeapScheduleProductionTrace_huffman_merge_Probe_076"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_077",
            "task_cooldown_baseline",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "EdgeSecurity_GreedyHeapSchedule",
            100,
            3,
            1.75,
            94.5,
            "GreedyHeapScheduleBaseline_task_cooldown_Probe_077"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_078",
            "gas_station_circuit_streamingload",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "CorePlatform_GreedyHeapSchedule",
            138,
            4,
            1.9,
            89.8,
            "GreedyHeapScheduleStreamingLoad_gas_station_circuit_Probe_078"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_079",
            "jump_reach_scaleout",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "AutonomousML_GreedyHeapSchedule",
            180,
            5,
            2.05,
            83.9,
            "GreedyHeapScheduleScaleOut_jump_reach_Probe_079"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_080",
            "fractional_ratio_latencybudget",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "StreamIngest_GreedyHeapSchedule",
            250,
            1,
            2.2,
            75.2,
            "GreedyHeapScheduleLatencyBudget_fractional_ratio_Probe_080"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_081",
            "huffman_merge_memoryceiling",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "FinTechLedger_GreedyHeapSchedule",
            80,
            2,
            1.0,
            93.8,
            "GreedyHeapScheduleMemoryCeiling_huffman_merge_Probe_081"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_082",
            "task_cooldown_regressioncheck",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "EdgeSecurity_GreedyHeapSchedule",
            98,
            3,
            1.15,
            90.8,
            "GreedyHeapScheduleRegressionCheck_task_cooldown_Probe_082"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_083",
            "gas_station_circuit_zerodowntime",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "CorePlatform_GreedyHeapSchedule",
            130,
            4,
            1.3,
            86.1,
            "GreedyHeapScheduleZeroDowntime_gas_station_circuit_Probe_083"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_084",
            "jump_reach_staffreview",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "AutonomousML_GreedyHeapSchedule",
            168,
            5,
            1.45,
            91.2,
            "GreedyHeapScheduleStaffReview_jump_reach_Probe_084"
        ));
        return batch;
    }

    private static List<GreedyHeapScheduleScenarioSpec> loadPhaseFiveEntries() {
        List<GreedyHeapScheduleScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_085",
            "fractional_ratio_regressioncheck",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "HyperScaleDB_GreedyHeapSchedule",
            190,
            1,
            1.6,
            78.0,
            "GreedyHeapScheduleRegressionCheck_fractional_ratio_Probe_085"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_086",
            "huffman_merge_zerodowntime",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "DevProductivity_GreedyHeapSchedule",
            20,
            2,
            1.75,
            96.0,
            "GreedyHeapScheduleZeroDowntime_huffman_merge_Probe_086"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_087",
            "task_cooldown_staffreview",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "RealTimeAds_GreedyHeapSchedule",
            38,
            3,
            1.9,
            93.6,
            "GreedyHeapScheduleStaffReview_task_cooldown_Probe_087"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_088",
            "gas_station_circuit_edgeboundary",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "DistributedKV_GreedyHeapSchedule",
            70,
            4,
            2.05,
            88.9,
            "GreedyHeapScheduleEdgeBoundary_gas_station_circuit_Probe_088"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_089",
            "jump_reach_faultrecovery",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "CloudInfra_GreedyHeapSchedule",
            108,
            5,
            2.2,
            84.2,
            "GreedyHeapScheduleFaultRecovery_jump_reach_Probe_089"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_090",
            "fractional_ratio_shardrebalance",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "HyperScaleDB_GreedyHeapSchedule",
            150,
            1,
            1.0,
            78.3,
            "GreedyHeapScheduleShardRebalance_fractional_ratio_Probe_090"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_091",
            "huffman_merge_lockcontention",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "DevProductivity_GreedyHeapSchedule",
            220,
            2,
            1.15,
            79.4,
            "GreedyHeapScheduleLockContention_huffman_merge_Probe_091"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_092",
            "task_cooldown_invariantaudit",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "RealTimeAds_GreedyHeapSchedule",
            50,
            3,
            1.3,
            96.0,
            "GreedyHeapScheduleInvariantAudit_task_cooldown_Probe_092"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_093",
            "gas_station_circuit_failoverdrill",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "DistributedKV_GreedyHeapSchedule",
            68,
            4,
            1.45,
            95.0,
            "GreedyHeapScheduleFailoverDrill_gas_station_circuit_Probe_093"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_094",
            "jump_reach_productiontrace",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "CloudInfra_GreedyHeapSchedule",
            100,
            5,
            1.6,
            90.3,
            "GreedyHeapScheduleProductionTrace_jump_reach_Probe_094"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_095",
            "fractional_ratio_baseline",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "HyperScaleDB_GreedyHeapSchedule",
            138,
            1,
            1.75,
            85.6,
            "GreedyHeapScheduleBaseline_fractional_ratio_Probe_095"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_096",
            "huffman_merge_streamingload",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "DevProductivity_GreedyHeapSchedule",
            180,
            2,
            1.9,
            79.7,
            "GreedyHeapScheduleStreamingLoad_huffman_merge_Probe_096"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_097",
            "task_cooldown_scaleout",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "RealTimeAds_GreedyHeapSchedule",
            250,
            3,
            2.05,
            71.0,
            "GreedyHeapScheduleScaleOut_task_cooldown_Probe_097"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_098",
            "gas_station_circuit_latencybudget",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "DistributedKV_GreedyHeapSchedule",
            80,
            4,
            2.2,
            96.0,
            "GreedyHeapScheduleLatencyBudget_gas_station_circuit_Probe_098"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_099",
            "jump_reach_memoryceiling",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "CloudInfra_GreedyHeapSchedule",
            98,
            5,
            1.0,
            96.0,
            "GreedyHeapScheduleMemoryCeiling_jump_reach_Probe_099"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_100",
            "fractional_ratio_regressioncheck",
            "O_N_LINEAR_GREEDYHEAPSCHEDULE",
            "HyperScaleDB_GreedyHeapSchedule",
            130,
            1,
            1.15,
            91.7,
            "GreedyHeapScheduleRegressionCheck_fractional_ratio_Probe_100"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_huffman_merge_101",
            "huffman_merge_zerodowntime",
            "O_N_LOG_N_GREEDYHEAPSCHEDULE",
            "DevProductivity_GreedyHeapSchedule",
            168,
            2,
            1.3,
            87.0,
            "GreedyHeapScheduleZeroDowntime_huffman_merge_Probe_101"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_task_cooldown_102",
            "task_cooldown_staffreview",
            "O_N_SQRT_N_GREEDYHEAPSCHEDULE",
            "RealTimeAds_GreedyHeapSchedule",
            125,
            3,
            1.45,
            81.1,
            "GreedyHeapScheduleStaffReview_task_cooldown_Probe_102"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_gas_station_circuit_103",
            "gas_station_circuit_edgeboundary",
            "O_N_2_QUAD_GREEDYHEAPSCHEDULE",
            "DistributedKV_GreedyHeapSchedule",
            195,
            4,
            1.6,
            72.4,
            "GreedyHeapScheduleEdgeBoundary_gas_station_circuit_Probe_103"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_jump_reach_104",
            "jump_reach_faultrecovery",
            "O_1_CONST_GREEDYHEAPSCHEDULE",
            "CloudInfra_GreedyHeapSchedule",
            25,
            5,
            1.75,
            91.0,
            "GreedyHeapScheduleFaultRecovery_jump_reach_Probe_104"
        ));
        batch.add(new GreedyHeapScheduleScenarioSpec(
            "greedy_heap_schedule_fractional_ratio_105",
            "fractional_ratio_shardrebalance",
            "O_LOG_N_GREEDYHEAPSCHEDULE",
            "HyperScaleDB_GreedyHeapSchedule",
            43,
            1,
            1.9,
            96.0,
            "GreedyHeapScheduleShardRebalance_fractional_ratio_Probe_105"
        ));
        return batch;
    }

    public double computeGreedyHeapScheduleHuffmanMergeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for GreedyHeapSchedule.huffman_merge");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeGreedyHeapScheduleTaskCooldownMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for GreedyHeapSchedule.task_cooldown");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeGreedyHeapScheduleGasStationCircuitMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for GreedyHeapSchedule.gas_station_circuit");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeGreedyHeapScheduleJumpReachMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for GreedyHeapSchedule.jump_reach");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeGreedyHeapScheduleFractionalRatioMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for GreedyHeapSchedule.fractional_ratio");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
