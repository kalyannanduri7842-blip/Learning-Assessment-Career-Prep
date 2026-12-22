package com.skillforge.curriculum.graphalgorithms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class BellmanFordCycleCurriculumModule {

    public record BellmanFordCycleScenarioSpec(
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

    public record BellmanFordCycleEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<BellmanFordCycleScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, BellmanFordCycleScenarioSpec> registryIndex = new LinkedHashMap<>();

    public BellmanFordCycleCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<BellmanFordCycleScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public BellmanFordCycleEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<BellmanFordCycleScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new BellmanFordCycleEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<BellmanFordCycleScenarioSpec> loadPhaseOneEntries() {
        List<BellmanFordCycleScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_001",
            "negative_cycle_edgeboundary",
            "O_LOG_N_BELLMANFORDCYCLE",
            "CloudInfra_BellmanFordCycle",
            33,
            2,
            1.15,
            96.0,
            "BellmanFordCycleEdgeBoundary_negative_cycle_Probe_001"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_002",
            "spfa_queue_faultrecovery",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "HyperScaleDB_BellmanFordCycle",
            65,
            3,
            1.3,
            91.7,
            "BellmanFordCycleFaultRecovery_spfa_queue_Probe_002"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_003",
            "edge_iteration_shardrebalance",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "DevProductivity_BellmanFordCycle",
            103,
            4,
            1.45,
            87.0,
            "BellmanFordCycleShardRebalance_edge_iteration_Probe_003"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_004",
            "arbitrage_detect_lockcontention",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "RealTimeAds_BellmanFordCycle",
            145,
            5,
            1.6,
            81.1,
            "BellmanFordCycleLockContention_arbitrage_detect_Probe_004"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_005",
            "hop_bounded_invariantaudit",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "DistributedKV_BellmanFordCycle",
            215,
            1,
            1.75,
            72.4,
            "BellmanFordCycleInvariantAudit_hop_bounded_Probe_005"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_006",
            "negative_cycle_failoverdrill",
            "O_1_CONST_BELLMANFORDCYCLE",
            "CloudInfra_BellmanFordCycle",
            45,
            2,
            1.9,
            91.0,
            "BellmanFordCycleFailoverDrill_negative_cycle_Probe_006"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_007",
            "spfa_queue_productiontrace",
            "O_LOG_N_BELLMANFORDCYCLE",
            "HyperScaleDB_BellmanFordCycle",
            63,
            3,
            2.05,
            96.0,
            "BellmanFordCycleProductionTrace_spfa_queue_Probe_007"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_008",
            "edge_iteration_baseline",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "DevProductivity_BellmanFordCycle",
            95,
            4,
            2.2,
            93.1,
            "BellmanFordCycleBaseline_edge_iteration_Probe_008"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_009",
            "arbitrage_detect_streamingload",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "RealTimeAds_BellmanFordCycle",
            133,
            5,
            1.0,
            88.4,
            "BellmanFordCycleStreamingLoad_arbitrage_detect_Probe_009"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_010",
            "hop_bounded_scaleout",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "DistributedKV_BellmanFordCycle",
            175,
            1,
            1.15,
            82.5,
            "BellmanFordCycleScaleOut_hop_bounded_Probe_010"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_011",
            "negative_cycle_latencybudget",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "CloudInfra_BellmanFordCycle",
            245,
            2,
            1.3,
            73.8,
            "BellmanFordCycleLatencyBudget_negative_cycle_Probe_011"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_012",
            "spfa_queue_memoryceiling",
            "O_1_CONST_BELLMANFORDCYCLE",
            "HyperScaleDB_BellmanFordCycle",
            75,
            3,
            1.45,
            92.4,
            "BellmanFordCycleMemoryCeiling_spfa_queue_Probe_012"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_013",
            "edge_iteration_regressioncheck",
            "O_LOG_N_BELLMANFORDCYCLE",
            "DevProductivity_BellmanFordCycle",
            93,
            4,
            1.6,
            89.4,
            "BellmanFordCycleRegressionCheck_edge_iteration_Probe_013"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_014",
            "arbitrage_detect_zerodowntime",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "RealTimeAds_BellmanFordCycle",
            125,
            5,
            1.75,
            94.5,
            "BellmanFordCycleZeroDowntime_arbitrage_detect_Probe_014"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_015",
            "hop_bounded_staffreview",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "DistributedKV_BellmanFordCycle",
            163,
            1,
            1.9,
            89.8,
            "BellmanFordCycleStaffReview_hop_bounded_Probe_015"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_016",
            "negative_cycle_edgeboundary",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "CloudInfra_BellmanFordCycle",
            205,
            2,
            2.05,
            83.9,
            "BellmanFordCycleEdgeBoundary_negative_cycle_Probe_016"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_017",
            "spfa_queue_faultrecovery",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "HyperScaleDB_BellmanFordCycle",
            190,
            3,
            2.2,
            75.2,
            "BellmanFordCycleFaultRecovery_spfa_queue_Probe_017"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_018",
            "edge_iteration_shardrebalance",
            "O_1_CONST_BELLMANFORDCYCLE",
            "DevProductivity_BellmanFordCycle",
            20,
            4,
            1.0,
            93.8,
            "BellmanFordCycleShardRebalance_edge_iteration_Probe_018"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_019",
            "arbitrage_detect_lockcontention",
            "O_LOG_N_BELLMANFORDCYCLE",
            "RealTimeAds_BellmanFordCycle",
            38,
            5,
            1.15,
            90.8,
            "BellmanFordCycleLockContention_arbitrage_detect_Probe_019"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_020",
            "hop_bounded_invariantaudit",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "DistributedKV_BellmanFordCycle",
            70,
            1,
            1.3,
            86.1,
            "BellmanFordCycleInvariantAudit_hop_bounded_Probe_020"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_021",
            "negative_cycle_failoverdrill",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "CloudInfra_BellmanFordCycle",
            108,
            2,
            1.45,
            91.2,
            "BellmanFordCycleFailoverDrill_negative_cycle_Probe_021"
        ));
        return batch;
    }

    private static List<BellmanFordCycleScenarioSpec> loadPhaseTwoEntries() {
        List<BellmanFordCycleScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_022",
            "spfa_queue_lockcontention",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "FinTechLedger_BellmanFordCycle",
            215,
            3,
            1.6,
            78.0,
            "BellmanFordCycleLockContention_spfa_queue_Probe_022"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_023",
            "edge_iteration_invariantaudit",
            "O_1_CONST_BELLMANFORDCYCLE",
            "EdgeSecurity_BellmanFordCycle",
            45,
            4,
            1.75,
            96.0,
            "BellmanFordCycleInvariantAudit_edge_iteration_Probe_023"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_024",
            "arbitrage_detect_failoverdrill",
            "O_LOG_N_BELLMANFORDCYCLE",
            "CorePlatform_BellmanFordCycle",
            63,
            5,
            1.9,
            93.6,
            "BellmanFordCycleFailoverDrill_arbitrage_detect_Probe_024"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_025",
            "hop_bounded_productiontrace",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "AutonomousML_BellmanFordCycle",
            95,
            1,
            2.05,
            88.9,
            "BellmanFordCycleProductionTrace_hop_bounded_Probe_025"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_026",
            "negative_cycle_baseline",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "StreamIngest_BellmanFordCycle",
            133,
            2,
            2.2,
            84.2,
            "BellmanFordCycleBaseline_negative_cycle_Probe_026"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_027",
            "spfa_queue_streamingload",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "FinTechLedger_BellmanFordCycle",
            175,
            3,
            1.0,
            78.3,
            "BellmanFordCycleStreamingLoad_spfa_queue_Probe_027"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_028",
            "edge_iteration_scaleout",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "EdgeSecurity_BellmanFordCycle",
            245,
            4,
            1.15,
            79.4,
            "BellmanFordCycleScaleOut_edge_iteration_Probe_028"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_029",
            "arbitrage_detect_latencybudget",
            "O_1_CONST_BELLMANFORDCYCLE",
            "CorePlatform_BellmanFordCycle",
            75,
            5,
            1.3,
            96.0,
            "BellmanFordCycleLatencyBudget_arbitrage_detect_Probe_029"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_030",
            "hop_bounded_memoryceiling",
            "O_LOG_N_BELLMANFORDCYCLE",
            "AutonomousML_BellmanFordCycle",
            93,
            1,
            1.45,
            95.0,
            "BellmanFordCycleMemoryCeiling_hop_bounded_Probe_030"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_031",
            "negative_cycle_regressioncheck",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "StreamIngest_BellmanFordCycle",
            125,
            2,
            1.6,
            90.3,
            "BellmanFordCycleRegressionCheck_negative_cycle_Probe_031"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_032",
            "spfa_queue_zerodowntime",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "FinTechLedger_BellmanFordCycle",
            163,
            3,
            1.75,
            85.6,
            "BellmanFordCycleZeroDowntime_spfa_queue_Probe_032"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_033",
            "edge_iteration_staffreview",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "EdgeSecurity_BellmanFordCycle",
            205,
            4,
            1.9,
            79.7,
            "BellmanFordCycleStaffReview_edge_iteration_Probe_033"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_034",
            "arbitrage_detect_edgeboundary",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "CorePlatform_BellmanFordCycle",
            190,
            5,
            2.05,
            71.0,
            "BellmanFordCycleEdgeBoundary_arbitrage_detect_Probe_034"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_035",
            "hop_bounded_faultrecovery",
            "O_1_CONST_BELLMANFORDCYCLE",
            "AutonomousML_BellmanFordCycle",
            20,
            1,
            2.2,
            96.0,
            "BellmanFordCycleFaultRecovery_hop_bounded_Probe_035"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_036",
            "negative_cycle_shardrebalance",
            "O_LOG_N_BELLMANFORDCYCLE",
            "StreamIngest_BellmanFordCycle",
            38,
            2,
            1.0,
            96.0,
            "BellmanFordCycleShardRebalance_negative_cycle_Probe_036"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_037",
            "spfa_queue_lockcontention",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "FinTechLedger_BellmanFordCycle",
            70,
            3,
            1.15,
            91.7,
            "BellmanFordCycleLockContention_spfa_queue_Probe_037"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_038",
            "edge_iteration_invariantaudit",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "EdgeSecurity_BellmanFordCycle",
            108,
            4,
            1.3,
            87.0,
            "BellmanFordCycleInvariantAudit_edge_iteration_Probe_038"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_039",
            "arbitrage_detect_failoverdrill",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "CorePlatform_BellmanFordCycle",
            150,
            5,
            1.45,
            81.1,
            "BellmanFordCycleFailoverDrill_arbitrage_detect_Probe_039"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_040",
            "hop_bounded_productiontrace",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "AutonomousML_BellmanFordCycle",
            220,
            1,
            1.6,
            72.4,
            "BellmanFordCycleProductionTrace_hop_bounded_Probe_040"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_041",
            "negative_cycle_baseline",
            "O_1_CONST_BELLMANFORDCYCLE",
            "StreamIngest_BellmanFordCycle",
            50,
            2,
            1.75,
            91.0,
            "BellmanFordCycleBaseline_negative_cycle_Probe_041"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_042",
            "spfa_queue_streamingload",
            "O_LOG_N_BELLMANFORDCYCLE",
            "FinTechLedger_BellmanFordCycle",
            68,
            3,
            1.9,
            96.0,
            "BellmanFordCycleStreamingLoad_spfa_queue_Probe_042"
        ));
        return batch;
    }

    private static List<BellmanFordCycleScenarioSpec> loadPhaseThreeEntries() {
        List<BellmanFordCycleScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_043",
            "edge_iteration_productiontrace",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "RealTimeAds_BellmanFordCycle",
            133,
            4,
            2.05,
            89.8,
            "BellmanFordCycleProductionTrace_edge_iteration_Probe_043"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_044",
            "arbitrage_detect_baseline",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "DistributedKV_BellmanFordCycle",
            175,
            5,
            2.2,
            83.9,
            "BellmanFordCycleBaseline_arbitrage_detect_Probe_044"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_045",
            "hop_bounded_streamingload",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "CloudInfra_BellmanFordCycle",
            245,
            1,
            1.0,
            75.2,
            "BellmanFordCycleStreamingLoad_hop_bounded_Probe_045"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_046",
            "negative_cycle_scaleout",
            "O_1_CONST_BELLMANFORDCYCLE",
            "HyperScaleDB_BellmanFordCycle",
            75,
            2,
            1.15,
            93.8,
            "BellmanFordCycleScaleOut_negative_cycle_Probe_046"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_047",
            "spfa_queue_latencybudget",
            "O_LOG_N_BELLMANFORDCYCLE",
            "DevProductivity_BellmanFordCycle",
            93,
            3,
            1.3,
            90.8,
            "BellmanFordCycleLatencyBudget_spfa_queue_Probe_047"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_048",
            "edge_iteration_memoryceiling",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "RealTimeAds_BellmanFordCycle",
            125,
            4,
            1.45,
            86.1,
            "BellmanFordCycleMemoryCeiling_edge_iteration_Probe_048"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_049",
            "arbitrage_detect_regressioncheck",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "DistributedKV_BellmanFordCycle",
            163,
            5,
            1.6,
            91.2,
            "BellmanFordCycleRegressionCheck_arbitrage_detect_Probe_049"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_050",
            "hop_bounded_zerodowntime",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "CloudInfra_BellmanFordCycle",
            205,
            1,
            1.75,
            85.3,
            "BellmanFordCycleZeroDowntime_hop_bounded_Probe_050"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_051",
            "negative_cycle_staffreview",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "HyperScaleDB_BellmanFordCycle",
            190,
            2,
            1.9,
            76.6,
            "BellmanFordCycleStaffReview_negative_cycle_Probe_051"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_052",
            "spfa_queue_edgeboundary",
            "O_1_CONST_BELLMANFORDCYCLE",
            "DevProductivity_BellmanFordCycle",
            20,
            3,
            2.05,
            95.2,
            "BellmanFordCycleEdgeBoundary_spfa_queue_Probe_052"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_053",
            "edge_iteration_faultrecovery",
            "O_LOG_N_BELLMANFORDCYCLE",
            "RealTimeAds_BellmanFordCycle",
            38,
            4,
            2.2,
            92.2,
            "BellmanFordCycleFaultRecovery_edge_iteration_Probe_053"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_054",
            "arbitrage_detect_shardrebalance",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "DistributedKV_BellmanFordCycle",
            70,
            5,
            1.0,
            87.5,
            "BellmanFordCycleShardRebalance_arbitrage_detect_Probe_054"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_055",
            "hop_bounded_lockcontention",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "CloudInfra_BellmanFordCycle",
            108,
            1,
            1.15,
            82.8,
            "BellmanFordCycleLockContention_hop_bounded_Probe_055"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_056",
            "negative_cycle_invariantaudit",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "HyperScaleDB_BellmanFordCycle",
            150,
            2,
            1.3,
            86.7,
            "BellmanFordCycleInvariantAudit_negative_cycle_Probe_056"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_057",
            "spfa_queue_failoverdrill",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "DevProductivity_BellmanFordCycle",
            220,
            3,
            1.45,
            78.0,
            "BellmanFordCycleFailoverDrill_spfa_queue_Probe_057"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_058",
            "edge_iteration_productiontrace",
            "O_1_CONST_BELLMANFORDCYCLE",
            "RealTimeAds_BellmanFordCycle",
            50,
            4,
            1.6,
            96.0,
            "BellmanFordCycleProductionTrace_edge_iteration_Probe_058"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_059",
            "arbitrage_detect_baseline",
            "O_LOG_N_BELLMANFORDCYCLE",
            "DistributedKV_BellmanFordCycle",
            68,
            5,
            1.75,
            93.6,
            "BellmanFordCycleBaseline_arbitrage_detect_Probe_059"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_060",
            "hop_bounded_streamingload",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "CloudInfra_BellmanFordCycle",
            100,
            1,
            1.9,
            88.9,
            "BellmanFordCycleStreamingLoad_hop_bounded_Probe_060"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_061",
            "negative_cycle_scaleout",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "HyperScaleDB_BellmanFordCycle",
            138,
            2,
            2.05,
            84.2,
            "BellmanFordCycleScaleOut_negative_cycle_Probe_061"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_062",
            "spfa_queue_latencybudget",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "DevProductivity_BellmanFordCycle",
            180,
            3,
            2.2,
            78.3,
            "BellmanFordCycleLatencyBudget_spfa_queue_Probe_062"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_063",
            "edge_iteration_memoryceiling",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "RealTimeAds_BellmanFordCycle",
            250,
            4,
            1.0,
            79.4,
            "BellmanFordCycleMemoryCeiling_edge_iteration_Probe_063"
        ));
        return batch;
    }

    private static List<BellmanFordCycleScenarioSpec> loadPhaseFourEntries() {
        List<BellmanFordCycleScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_064",
            "arbitrage_detect_scaleout",
            "O_LOG_N_BELLMANFORDCYCLE",
            "AutonomousML_BellmanFordCycle",
            93,
            5,
            1.15,
            96.0,
            "BellmanFordCycleScaleOut_arbitrage_detect_Probe_064"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_065",
            "hop_bounded_latencybudget",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "StreamIngest_BellmanFordCycle",
            125,
            1,
            1.3,
            91.7,
            "BellmanFordCycleLatencyBudget_hop_bounded_Probe_065"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_066",
            "negative_cycle_memoryceiling",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "FinTechLedger_BellmanFordCycle",
            163,
            2,
            1.45,
            87.0,
            "BellmanFordCycleMemoryCeiling_negative_cycle_Probe_066"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_067",
            "spfa_queue_regressioncheck",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "EdgeSecurity_BellmanFordCycle",
            205,
            3,
            1.6,
            81.1,
            "BellmanFordCycleRegressionCheck_spfa_queue_Probe_067"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_068",
            "edge_iteration_zerodowntime",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "CorePlatform_BellmanFordCycle",
            190,
            4,
            1.75,
            72.4,
            "BellmanFordCycleZeroDowntime_edge_iteration_Probe_068"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_069",
            "arbitrage_detect_staffreview",
            "O_1_CONST_BELLMANFORDCYCLE",
            "AutonomousML_BellmanFordCycle",
            20,
            5,
            1.9,
            91.0,
            "BellmanFordCycleStaffReview_arbitrage_detect_Probe_069"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_070",
            "hop_bounded_edgeboundary",
            "O_LOG_N_BELLMANFORDCYCLE",
            "StreamIngest_BellmanFordCycle",
            38,
            1,
            2.05,
            96.0,
            "BellmanFordCycleEdgeBoundary_hop_bounded_Probe_070"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_071",
            "negative_cycle_faultrecovery",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "FinTechLedger_BellmanFordCycle",
            70,
            2,
            2.2,
            93.1,
            "BellmanFordCycleFaultRecovery_negative_cycle_Probe_071"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_072",
            "spfa_queue_shardrebalance",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "EdgeSecurity_BellmanFordCycle",
            108,
            3,
            1.0,
            88.4,
            "BellmanFordCycleShardRebalance_spfa_queue_Probe_072"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_073",
            "edge_iteration_lockcontention",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "CorePlatform_BellmanFordCycle",
            150,
            4,
            1.15,
            82.5,
            "BellmanFordCycleLockContention_edge_iteration_Probe_073"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_074",
            "arbitrage_detect_invariantaudit",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "AutonomousML_BellmanFordCycle",
            220,
            5,
            1.3,
            73.8,
            "BellmanFordCycleInvariantAudit_arbitrage_detect_Probe_074"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_075",
            "hop_bounded_failoverdrill",
            "O_1_CONST_BELLMANFORDCYCLE",
            "StreamIngest_BellmanFordCycle",
            50,
            1,
            1.45,
            92.4,
            "BellmanFordCycleFailoverDrill_hop_bounded_Probe_075"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_076",
            "negative_cycle_productiontrace",
            "O_LOG_N_BELLMANFORDCYCLE",
            "FinTechLedger_BellmanFordCycle",
            68,
            2,
            1.6,
            89.4,
            "BellmanFordCycleProductionTrace_negative_cycle_Probe_076"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_077",
            "spfa_queue_baseline",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "EdgeSecurity_BellmanFordCycle",
            100,
            3,
            1.75,
            94.5,
            "BellmanFordCycleBaseline_spfa_queue_Probe_077"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_078",
            "edge_iteration_streamingload",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "CorePlatform_BellmanFordCycle",
            138,
            4,
            1.9,
            89.8,
            "BellmanFordCycleStreamingLoad_edge_iteration_Probe_078"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_079",
            "arbitrage_detect_scaleout",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "AutonomousML_BellmanFordCycle",
            180,
            5,
            2.05,
            83.9,
            "BellmanFordCycleScaleOut_arbitrage_detect_Probe_079"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_080",
            "hop_bounded_latencybudget",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "StreamIngest_BellmanFordCycle",
            250,
            1,
            2.2,
            75.2,
            "BellmanFordCycleLatencyBudget_hop_bounded_Probe_080"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_081",
            "negative_cycle_memoryceiling",
            "O_1_CONST_BELLMANFORDCYCLE",
            "FinTechLedger_BellmanFordCycle",
            80,
            2,
            1.0,
            93.8,
            "BellmanFordCycleMemoryCeiling_negative_cycle_Probe_081"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_082",
            "spfa_queue_regressioncheck",
            "O_LOG_N_BELLMANFORDCYCLE",
            "EdgeSecurity_BellmanFordCycle",
            98,
            3,
            1.15,
            90.8,
            "BellmanFordCycleRegressionCheck_spfa_queue_Probe_082"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_083",
            "edge_iteration_zerodowntime",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "CorePlatform_BellmanFordCycle",
            130,
            4,
            1.3,
            86.1,
            "BellmanFordCycleZeroDowntime_edge_iteration_Probe_083"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_084",
            "arbitrage_detect_staffreview",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "AutonomousML_BellmanFordCycle",
            168,
            5,
            1.45,
            91.2,
            "BellmanFordCycleStaffReview_arbitrage_detect_Probe_084"
        ));
        return batch;
    }

    private static List<BellmanFordCycleScenarioSpec> loadPhaseFiveEntries() {
        List<BellmanFordCycleScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_085",
            "hop_bounded_regressioncheck",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "HyperScaleDB_BellmanFordCycle",
            190,
            1,
            1.6,
            78.0,
            "BellmanFordCycleRegressionCheck_hop_bounded_Probe_085"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_086",
            "negative_cycle_zerodowntime",
            "O_1_CONST_BELLMANFORDCYCLE",
            "DevProductivity_BellmanFordCycle",
            20,
            2,
            1.75,
            96.0,
            "BellmanFordCycleZeroDowntime_negative_cycle_Probe_086"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_087",
            "spfa_queue_staffreview",
            "O_LOG_N_BELLMANFORDCYCLE",
            "RealTimeAds_BellmanFordCycle",
            38,
            3,
            1.9,
            93.6,
            "BellmanFordCycleStaffReview_spfa_queue_Probe_087"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_088",
            "edge_iteration_edgeboundary",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "DistributedKV_BellmanFordCycle",
            70,
            4,
            2.05,
            88.9,
            "BellmanFordCycleEdgeBoundary_edge_iteration_Probe_088"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_089",
            "arbitrage_detect_faultrecovery",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "CloudInfra_BellmanFordCycle",
            108,
            5,
            2.2,
            84.2,
            "BellmanFordCycleFaultRecovery_arbitrage_detect_Probe_089"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_090",
            "hop_bounded_shardrebalance",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "HyperScaleDB_BellmanFordCycle",
            150,
            1,
            1.0,
            78.3,
            "BellmanFordCycleShardRebalance_hop_bounded_Probe_090"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_091",
            "negative_cycle_lockcontention",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "DevProductivity_BellmanFordCycle",
            220,
            2,
            1.15,
            79.4,
            "BellmanFordCycleLockContention_negative_cycle_Probe_091"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_092",
            "spfa_queue_invariantaudit",
            "O_1_CONST_BELLMANFORDCYCLE",
            "RealTimeAds_BellmanFordCycle",
            50,
            3,
            1.3,
            96.0,
            "BellmanFordCycleInvariantAudit_spfa_queue_Probe_092"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_093",
            "edge_iteration_failoverdrill",
            "O_LOG_N_BELLMANFORDCYCLE",
            "DistributedKV_BellmanFordCycle",
            68,
            4,
            1.45,
            95.0,
            "BellmanFordCycleFailoverDrill_edge_iteration_Probe_093"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_094",
            "arbitrage_detect_productiontrace",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "CloudInfra_BellmanFordCycle",
            100,
            5,
            1.6,
            90.3,
            "BellmanFordCycleProductionTrace_arbitrage_detect_Probe_094"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_095",
            "hop_bounded_baseline",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "HyperScaleDB_BellmanFordCycle",
            138,
            1,
            1.75,
            85.6,
            "BellmanFordCycleBaseline_hop_bounded_Probe_095"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_096",
            "negative_cycle_streamingload",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "DevProductivity_BellmanFordCycle",
            180,
            2,
            1.9,
            79.7,
            "BellmanFordCycleStreamingLoad_negative_cycle_Probe_096"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_097",
            "spfa_queue_scaleout",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "RealTimeAds_BellmanFordCycle",
            250,
            3,
            2.05,
            71.0,
            "BellmanFordCycleScaleOut_spfa_queue_Probe_097"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_098",
            "edge_iteration_latencybudget",
            "O_1_CONST_BELLMANFORDCYCLE",
            "DistributedKV_BellmanFordCycle",
            80,
            4,
            2.2,
            96.0,
            "BellmanFordCycleLatencyBudget_edge_iteration_Probe_098"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_099",
            "arbitrage_detect_memoryceiling",
            "O_LOG_N_BELLMANFORDCYCLE",
            "CloudInfra_BellmanFordCycle",
            98,
            5,
            1.0,
            96.0,
            "BellmanFordCycleMemoryCeiling_arbitrage_detect_Probe_099"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_100",
            "hop_bounded_regressioncheck",
            "O_N_LINEAR_BELLMANFORDCYCLE",
            "HyperScaleDB_BellmanFordCycle",
            130,
            1,
            1.15,
            91.7,
            "BellmanFordCycleRegressionCheck_hop_bounded_Probe_100"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_negative_cycle_101",
            "negative_cycle_zerodowntime",
            "O_N_LOG_N_BELLMANFORDCYCLE",
            "DevProductivity_BellmanFordCycle",
            168,
            2,
            1.3,
            87.0,
            "BellmanFordCycleZeroDowntime_negative_cycle_Probe_101"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_spfa_queue_102",
            "spfa_queue_staffreview",
            "O_N_SQRT_N_BELLMANFORDCYCLE",
            "RealTimeAds_BellmanFordCycle",
            125,
            3,
            1.45,
            81.1,
            "BellmanFordCycleStaffReview_spfa_queue_Probe_102"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_edge_iteration_103",
            "edge_iteration_edgeboundary",
            "O_N_2_QUAD_BELLMANFORDCYCLE",
            "DistributedKV_BellmanFordCycle",
            195,
            4,
            1.6,
            72.4,
            "BellmanFordCycleEdgeBoundary_edge_iteration_Probe_103"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_arbitrage_detect_104",
            "arbitrage_detect_faultrecovery",
            "O_1_CONST_BELLMANFORDCYCLE",
            "CloudInfra_BellmanFordCycle",
            25,
            5,
            1.75,
            91.0,
            "BellmanFordCycleFaultRecovery_arbitrage_detect_Probe_104"
        ));
        batch.add(new BellmanFordCycleScenarioSpec(
            "bellman_ford_cycle_hop_bounded_105",
            "hop_bounded_shardrebalance",
            "O_LOG_N_BELLMANFORDCYCLE",
            "HyperScaleDB_BellmanFordCycle",
            43,
            1,
            1.9,
            96.0,
            "BellmanFordCycleShardRebalance_hop_bounded_Probe_105"
        ));
        return batch;
    }

    public double computeBellmanFordCycleNegativeCycleMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BellmanFordCycle.negative_cycle");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBellmanFordCycleSpfaQueueMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BellmanFordCycle.spfa_queue");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBellmanFordCycleEdgeIterationMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BellmanFordCycle.edge_iteration");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBellmanFordCycleArbitrageDetectMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BellmanFordCycle.arbitrage_detect");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBellmanFordCycleHopBoundedMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BellmanFordCycle.hop_bounded");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
