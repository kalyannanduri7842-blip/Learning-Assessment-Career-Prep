package com.skillforge.curriculum.designwhiteboard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TopologyDagCheckerCurriculumModule {

    public record TopologyDagCheckerScenarioSpec(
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

    public record TopologyDagCheckerEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<TopologyDagCheckerScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, TopologyDagCheckerScenarioSpec> registryIndex = new LinkedHashMap<>();

    public TopologyDagCheckerCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<TopologyDagCheckerScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public TopologyDagCheckerEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<TopologyDagCheckerScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new TopologyDagCheckerEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<TopologyDagCheckerScenarioSpec> loadPhaseOneEntries() {
        List<TopologyDagCheckerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_001",
            "spof_detect_edge_edgeboundary",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "CloudInfra_TopologyDagChecker",
            33,
            2,
            1.15,
            96.0,
            "TopologyDagCheckerEdgeBoundary_spof_detect_edge_Probe_001"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_002",
            "async_queue_decouple_faultrecovery",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "HyperScaleDB_TopologyDagChecker",
            65,
            3,
            1.3,
            91.7,
            "TopologyDagCheckerFaultRecovery_async_queue_decouple_Probe_002"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_003",
            "read_replica_split_shardrebalance",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "DevProductivity_TopologyDagChecker",
            103,
            4,
            1.45,
            87.0,
            "TopologyDagCheckerShardRebalance_read_replica_split_Probe_003"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_004",
            "cdn_edge_shield_lockcontention",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "RealTimeAds_TopologyDagChecker",
            145,
            5,
            1.6,
            81.1,
            "TopologyDagCheckerLockContention_cdn_edge_shield_Probe_004"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_005",
            "region_failover_invariantaudit",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "DistributedKV_TopologyDagChecker",
            215,
            1,
            1.75,
            72.4,
            "TopologyDagCheckerInvariantAudit_region_failover_Probe_005"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_006",
            "spof_detect_edge_failoverdrill",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "CloudInfra_TopologyDagChecker",
            45,
            2,
            1.9,
            91.0,
            "TopologyDagCheckerFailoverDrill_spof_detect_edge_Probe_006"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_007",
            "async_queue_decouple_productiontrace",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "HyperScaleDB_TopologyDagChecker",
            63,
            3,
            2.05,
            96.0,
            "TopologyDagCheckerProductionTrace_async_queue_decouple_Probe_007"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_008",
            "read_replica_split_baseline",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "DevProductivity_TopologyDagChecker",
            95,
            4,
            2.2,
            93.1,
            "TopologyDagCheckerBaseline_read_replica_split_Probe_008"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_009",
            "cdn_edge_shield_streamingload",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "RealTimeAds_TopologyDagChecker",
            133,
            5,
            1.0,
            88.4,
            "TopologyDagCheckerStreamingLoad_cdn_edge_shield_Probe_009"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_010",
            "region_failover_scaleout",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "DistributedKV_TopologyDagChecker",
            175,
            1,
            1.15,
            82.5,
            "TopologyDagCheckerScaleOut_region_failover_Probe_010"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_011",
            "spof_detect_edge_latencybudget",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "CloudInfra_TopologyDagChecker",
            245,
            2,
            1.3,
            73.8,
            "TopologyDagCheckerLatencyBudget_spof_detect_edge_Probe_011"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_012",
            "async_queue_decouple_memoryceiling",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "HyperScaleDB_TopologyDagChecker",
            75,
            3,
            1.45,
            92.4,
            "TopologyDagCheckerMemoryCeiling_async_queue_decouple_Probe_012"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_013",
            "read_replica_split_regressioncheck",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "DevProductivity_TopologyDagChecker",
            93,
            4,
            1.6,
            89.4,
            "TopologyDagCheckerRegressionCheck_read_replica_split_Probe_013"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_014",
            "cdn_edge_shield_zerodowntime",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "RealTimeAds_TopologyDagChecker",
            125,
            5,
            1.75,
            94.5,
            "TopologyDagCheckerZeroDowntime_cdn_edge_shield_Probe_014"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_015",
            "region_failover_staffreview",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "DistributedKV_TopologyDagChecker",
            163,
            1,
            1.9,
            89.8,
            "TopologyDagCheckerStaffReview_region_failover_Probe_015"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_016",
            "spof_detect_edge_edgeboundary",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "CloudInfra_TopologyDagChecker",
            205,
            2,
            2.05,
            83.9,
            "TopologyDagCheckerEdgeBoundary_spof_detect_edge_Probe_016"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_017",
            "async_queue_decouple_faultrecovery",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "HyperScaleDB_TopologyDagChecker",
            190,
            3,
            2.2,
            75.2,
            "TopologyDagCheckerFaultRecovery_async_queue_decouple_Probe_017"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_018",
            "read_replica_split_shardrebalance",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "DevProductivity_TopologyDagChecker",
            20,
            4,
            1.0,
            93.8,
            "TopologyDagCheckerShardRebalance_read_replica_split_Probe_018"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_019",
            "cdn_edge_shield_lockcontention",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "RealTimeAds_TopologyDagChecker",
            38,
            5,
            1.15,
            90.8,
            "TopologyDagCheckerLockContention_cdn_edge_shield_Probe_019"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_020",
            "region_failover_invariantaudit",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "DistributedKV_TopologyDagChecker",
            70,
            1,
            1.3,
            86.1,
            "TopologyDagCheckerInvariantAudit_region_failover_Probe_020"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_021",
            "spof_detect_edge_failoverdrill",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "CloudInfra_TopologyDagChecker",
            108,
            2,
            1.45,
            91.2,
            "TopologyDagCheckerFailoverDrill_spof_detect_edge_Probe_021"
        ));
        return batch;
    }

    private static List<TopologyDagCheckerScenarioSpec> loadPhaseTwoEntries() {
        List<TopologyDagCheckerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_022",
            "async_queue_decouple_lockcontention",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "FinTechLedger_TopologyDagChecker",
            215,
            3,
            1.6,
            78.0,
            "TopologyDagCheckerLockContention_async_queue_decouple_Probe_022"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_023",
            "read_replica_split_invariantaudit",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "EdgeSecurity_TopologyDagChecker",
            45,
            4,
            1.75,
            96.0,
            "TopologyDagCheckerInvariantAudit_read_replica_split_Probe_023"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_024",
            "cdn_edge_shield_failoverdrill",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "CorePlatform_TopologyDagChecker",
            63,
            5,
            1.9,
            93.6,
            "TopologyDagCheckerFailoverDrill_cdn_edge_shield_Probe_024"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_025",
            "region_failover_productiontrace",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "AutonomousML_TopologyDagChecker",
            95,
            1,
            2.05,
            88.9,
            "TopologyDagCheckerProductionTrace_region_failover_Probe_025"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_026",
            "spof_detect_edge_baseline",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "StreamIngest_TopologyDagChecker",
            133,
            2,
            2.2,
            84.2,
            "TopologyDagCheckerBaseline_spof_detect_edge_Probe_026"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_027",
            "async_queue_decouple_streamingload",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "FinTechLedger_TopologyDagChecker",
            175,
            3,
            1.0,
            78.3,
            "TopologyDagCheckerStreamingLoad_async_queue_decouple_Probe_027"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_028",
            "read_replica_split_scaleout",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "EdgeSecurity_TopologyDagChecker",
            245,
            4,
            1.15,
            79.4,
            "TopologyDagCheckerScaleOut_read_replica_split_Probe_028"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_029",
            "cdn_edge_shield_latencybudget",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "CorePlatform_TopologyDagChecker",
            75,
            5,
            1.3,
            96.0,
            "TopologyDagCheckerLatencyBudget_cdn_edge_shield_Probe_029"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_030",
            "region_failover_memoryceiling",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "AutonomousML_TopologyDagChecker",
            93,
            1,
            1.45,
            95.0,
            "TopologyDagCheckerMemoryCeiling_region_failover_Probe_030"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_031",
            "spof_detect_edge_regressioncheck",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "StreamIngest_TopologyDagChecker",
            125,
            2,
            1.6,
            90.3,
            "TopologyDagCheckerRegressionCheck_spof_detect_edge_Probe_031"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_032",
            "async_queue_decouple_zerodowntime",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "FinTechLedger_TopologyDagChecker",
            163,
            3,
            1.75,
            85.6,
            "TopologyDagCheckerZeroDowntime_async_queue_decouple_Probe_032"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_033",
            "read_replica_split_staffreview",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "EdgeSecurity_TopologyDagChecker",
            205,
            4,
            1.9,
            79.7,
            "TopologyDagCheckerStaffReview_read_replica_split_Probe_033"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_034",
            "cdn_edge_shield_edgeboundary",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "CorePlatform_TopologyDagChecker",
            190,
            5,
            2.05,
            71.0,
            "TopologyDagCheckerEdgeBoundary_cdn_edge_shield_Probe_034"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_035",
            "region_failover_faultrecovery",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "AutonomousML_TopologyDagChecker",
            20,
            1,
            2.2,
            96.0,
            "TopologyDagCheckerFaultRecovery_region_failover_Probe_035"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_036",
            "spof_detect_edge_shardrebalance",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "StreamIngest_TopologyDagChecker",
            38,
            2,
            1.0,
            96.0,
            "TopologyDagCheckerShardRebalance_spof_detect_edge_Probe_036"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_037",
            "async_queue_decouple_lockcontention",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "FinTechLedger_TopologyDagChecker",
            70,
            3,
            1.15,
            91.7,
            "TopologyDagCheckerLockContention_async_queue_decouple_Probe_037"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_038",
            "read_replica_split_invariantaudit",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "EdgeSecurity_TopologyDagChecker",
            108,
            4,
            1.3,
            87.0,
            "TopologyDagCheckerInvariantAudit_read_replica_split_Probe_038"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_039",
            "cdn_edge_shield_failoverdrill",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "CorePlatform_TopologyDagChecker",
            150,
            5,
            1.45,
            81.1,
            "TopologyDagCheckerFailoverDrill_cdn_edge_shield_Probe_039"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_040",
            "region_failover_productiontrace",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "AutonomousML_TopologyDagChecker",
            220,
            1,
            1.6,
            72.4,
            "TopologyDagCheckerProductionTrace_region_failover_Probe_040"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_041",
            "spof_detect_edge_baseline",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "StreamIngest_TopologyDagChecker",
            50,
            2,
            1.75,
            91.0,
            "TopologyDagCheckerBaseline_spof_detect_edge_Probe_041"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_042",
            "async_queue_decouple_streamingload",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "FinTechLedger_TopologyDagChecker",
            68,
            3,
            1.9,
            96.0,
            "TopologyDagCheckerStreamingLoad_async_queue_decouple_Probe_042"
        ));
        return batch;
    }

    private static List<TopologyDagCheckerScenarioSpec> loadPhaseThreeEntries() {
        List<TopologyDagCheckerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_043",
            "read_replica_split_productiontrace",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "RealTimeAds_TopologyDagChecker",
            133,
            4,
            2.05,
            89.8,
            "TopologyDagCheckerProductionTrace_read_replica_split_Probe_043"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_044",
            "cdn_edge_shield_baseline",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "DistributedKV_TopologyDagChecker",
            175,
            5,
            2.2,
            83.9,
            "TopologyDagCheckerBaseline_cdn_edge_shield_Probe_044"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_045",
            "region_failover_streamingload",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "CloudInfra_TopologyDagChecker",
            245,
            1,
            1.0,
            75.2,
            "TopologyDagCheckerStreamingLoad_region_failover_Probe_045"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_046",
            "spof_detect_edge_scaleout",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "HyperScaleDB_TopologyDagChecker",
            75,
            2,
            1.15,
            93.8,
            "TopologyDagCheckerScaleOut_spof_detect_edge_Probe_046"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_047",
            "async_queue_decouple_latencybudget",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "DevProductivity_TopologyDagChecker",
            93,
            3,
            1.3,
            90.8,
            "TopologyDagCheckerLatencyBudget_async_queue_decouple_Probe_047"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_048",
            "read_replica_split_memoryceiling",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "RealTimeAds_TopologyDagChecker",
            125,
            4,
            1.45,
            86.1,
            "TopologyDagCheckerMemoryCeiling_read_replica_split_Probe_048"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_049",
            "cdn_edge_shield_regressioncheck",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "DistributedKV_TopologyDagChecker",
            163,
            5,
            1.6,
            91.2,
            "TopologyDagCheckerRegressionCheck_cdn_edge_shield_Probe_049"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_050",
            "region_failover_zerodowntime",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "CloudInfra_TopologyDagChecker",
            205,
            1,
            1.75,
            85.3,
            "TopologyDagCheckerZeroDowntime_region_failover_Probe_050"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_051",
            "spof_detect_edge_staffreview",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "HyperScaleDB_TopologyDagChecker",
            190,
            2,
            1.9,
            76.6,
            "TopologyDagCheckerStaffReview_spof_detect_edge_Probe_051"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_052",
            "async_queue_decouple_edgeboundary",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "DevProductivity_TopologyDagChecker",
            20,
            3,
            2.05,
            95.2,
            "TopologyDagCheckerEdgeBoundary_async_queue_decouple_Probe_052"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_053",
            "read_replica_split_faultrecovery",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "RealTimeAds_TopologyDagChecker",
            38,
            4,
            2.2,
            92.2,
            "TopologyDagCheckerFaultRecovery_read_replica_split_Probe_053"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_054",
            "cdn_edge_shield_shardrebalance",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "DistributedKV_TopologyDagChecker",
            70,
            5,
            1.0,
            87.5,
            "TopologyDagCheckerShardRebalance_cdn_edge_shield_Probe_054"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_055",
            "region_failover_lockcontention",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "CloudInfra_TopologyDagChecker",
            108,
            1,
            1.15,
            82.8,
            "TopologyDagCheckerLockContention_region_failover_Probe_055"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_056",
            "spof_detect_edge_invariantaudit",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "HyperScaleDB_TopologyDagChecker",
            150,
            2,
            1.3,
            86.7,
            "TopologyDagCheckerInvariantAudit_spof_detect_edge_Probe_056"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_057",
            "async_queue_decouple_failoverdrill",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "DevProductivity_TopologyDagChecker",
            220,
            3,
            1.45,
            78.0,
            "TopologyDagCheckerFailoverDrill_async_queue_decouple_Probe_057"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_058",
            "read_replica_split_productiontrace",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "RealTimeAds_TopologyDagChecker",
            50,
            4,
            1.6,
            96.0,
            "TopologyDagCheckerProductionTrace_read_replica_split_Probe_058"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_059",
            "cdn_edge_shield_baseline",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "DistributedKV_TopologyDagChecker",
            68,
            5,
            1.75,
            93.6,
            "TopologyDagCheckerBaseline_cdn_edge_shield_Probe_059"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_060",
            "region_failover_streamingload",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "CloudInfra_TopologyDagChecker",
            100,
            1,
            1.9,
            88.9,
            "TopologyDagCheckerStreamingLoad_region_failover_Probe_060"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_061",
            "spof_detect_edge_scaleout",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "HyperScaleDB_TopologyDagChecker",
            138,
            2,
            2.05,
            84.2,
            "TopologyDagCheckerScaleOut_spof_detect_edge_Probe_061"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_062",
            "async_queue_decouple_latencybudget",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "DevProductivity_TopologyDagChecker",
            180,
            3,
            2.2,
            78.3,
            "TopologyDagCheckerLatencyBudget_async_queue_decouple_Probe_062"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_063",
            "read_replica_split_memoryceiling",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "RealTimeAds_TopologyDagChecker",
            250,
            4,
            1.0,
            79.4,
            "TopologyDagCheckerMemoryCeiling_read_replica_split_Probe_063"
        ));
        return batch;
    }

    private static List<TopologyDagCheckerScenarioSpec> loadPhaseFourEntries() {
        List<TopologyDagCheckerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_064",
            "cdn_edge_shield_scaleout",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "AutonomousML_TopologyDagChecker",
            93,
            5,
            1.15,
            96.0,
            "TopologyDagCheckerScaleOut_cdn_edge_shield_Probe_064"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_065",
            "region_failover_latencybudget",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "StreamIngest_TopologyDagChecker",
            125,
            1,
            1.3,
            91.7,
            "TopologyDagCheckerLatencyBudget_region_failover_Probe_065"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_066",
            "spof_detect_edge_memoryceiling",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "FinTechLedger_TopologyDagChecker",
            163,
            2,
            1.45,
            87.0,
            "TopologyDagCheckerMemoryCeiling_spof_detect_edge_Probe_066"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_067",
            "async_queue_decouple_regressioncheck",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "EdgeSecurity_TopologyDagChecker",
            205,
            3,
            1.6,
            81.1,
            "TopologyDagCheckerRegressionCheck_async_queue_decouple_Probe_067"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_068",
            "read_replica_split_zerodowntime",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "CorePlatform_TopologyDagChecker",
            190,
            4,
            1.75,
            72.4,
            "TopologyDagCheckerZeroDowntime_read_replica_split_Probe_068"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_069",
            "cdn_edge_shield_staffreview",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "AutonomousML_TopologyDagChecker",
            20,
            5,
            1.9,
            91.0,
            "TopologyDagCheckerStaffReview_cdn_edge_shield_Probe_069"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_070",
            "region_failover_edgeboundary",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "StreamIngest_TopologyDagChecker",
            38,
            1,
            2.05,
            96.0,
            "TopologyDagCheckerEdgeBoundary_region_failover_Probe_070"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_071",
            "spof_detect_edge_faultrecovery",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "FinTechLedger_TopologyDagChecker",
            70,
            2,
            2.2,
            93.1,
            "TopologyDagCheckerFaultRecovery_spof_detect_edge_Probe_071"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_072",
            "async_queue_decouple_shardrebalance",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "EdgeSecurity_TopologyDagChecker",
            108,
            3,
            1.0,
            88.4,
            "TopologyDagCheckerShardRebalance_async_queue_decouple_Probe_072"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_073",
            "read_replica_split_lockcontention",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "CorePlatform_TopologyDagChecker",
            150,
            4,
            1.15,
            82.5,
            "TopologyDagCheckerLockContention_read_replica_split_Probe_073"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_074",
            "cdn_edge_shield_invariantaudit",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "AutonomousML_TopologyDagChecker",
            220,
            5,
            1.3,
            73.8,
            "TopologyDagCheckerInvariantAudit_cdn_edge_shield_Probe_074"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_075",
            "region_failover_failoverdrill",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "StreamIngest_TopologyDagChecker",
            50,
            1,
            1.45,
            92.4,
            "TopologyDagCheckerFailoverDrill_region_failover_Probe_075"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_076",
            "spof_detect_edge_productiontrace",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "FinTechLedger_TopologyDagChecker",
            68,
            2,
            1.6,
            89.4,
            "TopologyDagCheckerProductionTrace_spof_detect_edge_Probe_076"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_077",
            "async_queue_decouple_baseline",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "EdgeSecurity_TopologyDagChecker",
            100,
            3,
            1.75,
            94.5,
            "TopologyDagCheckerBaseline_async_queue_decouple_Probe_077"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_078",
            "read_replica_split_streamingload",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "CorePlatform_TopologyDagChecker",
            138,
            4,
            1.9,
            89.8,
            "TopologyDagCheckerStreamingLoad_read_replica_split_Probe_078"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_079",
            "cdn_edge_shield_scaleout",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "AutonomousML_TopologyDagChecker",
            180,
            5,
            2.05,
            83.9,
            "TopologyDagCheckerScaleOut_cdn_edge_shield_Probe_079"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_080",
            "region_failover_latencybudget",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "StreamIngest_TopologyDagChecker",
            250,
            1,
            2.2,
            75.2,
            "TopologyDagCheckerLatencyBudget_region_failover_Probe_080"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_081",
            "spof_detect_edge_memoryceiling",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "FinTechLedger_TopologyDagChecker",
            80,
            2,
            1.0,
            93.8,
            "TopologyDagCheckerMemoryCeiling_spof_detect_edge_Probe_081"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_082",
            "async_queue_decouple_regressioncheck",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "EdgeSecurity_TopologyDagChecker",
            98,
            3,
            1.15,
            90.8,
            "TopologyDagCheckerRegressionCheck_async_queue_decouple_Probe_082"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_083",
            "read_replica_split_zerodowntime",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "CorePlatform_TopologyDagChecker",
            130,
            4,
            1.3,
            86.1,
            "TopologyDagCheckerZeroDowntime_read_replica_split_Probe_083"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_084",
            "cdn_edge_shield_staffreview",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "AutonomousML_TopologyDagChecker",
            168,
            5,
            1.45,
            91.2,
            "TopologyDagCheckerStaffReview_cdn_edge_shield_Probe_084"
        ));
        return batch;
    }

    private static List<TopologyDagCheckerScenarioSpec> loadPhaseFiveEntries() {
        List<TopologyDagCheckerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_085",
            "region_failover_regressioncheck",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "HyperScaleDB_TopologyDagChecker",
            190,
            1,
            1.6,
            78.0,
            "TopologyDagCheckerRegressionCheck_region_failover_Probe_085"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_086",
            "spof_detect_edge_zerodowntime",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "DevProductivity_TopologyDagChecker",
            20,
            2,
            1.75,
            96.0,
            "TopologyDagCheckerZeroDowntime_spof_detect_edge_Probe_086"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_087",
            "async_queue_decouple_staffreview",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "RealTimeAds_TopologyDagChecker",
            38,
            3,
            1.9,
            93.6,
            "TopologyDagCheckerStaffReview_async_queue_decouple_Probe_087"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_088",
            "read_replica_split_edgeboundary",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "DistributedKV_TopologyDagChecker",
            70,
            4,
            2.05,
            88.9,
            "TopologyDagCheckerEdgeBoundary_read_replica_split_Probe_088"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_089",
            "cdn_edge_shield_faultrecovery",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "CloudInfra_TopologyDagChecker",
            108,
            5,
            2.2,
            84.2,
            "TopologyDagCheckerFaultRecovery_cdn_edge_shield_Probe_089"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_090",
            "region_failover_shardrebalance",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "HyperScaleDB_TopologyDagChecker",
            150,
            1,
            1.0,
            78.3,
            "TopologyDagCheckerShardRebalance_region_failover_Probe_090"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_091",
            "spof_detect_edge_lockcontention",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "DevProductivity_TopologyDagChecker",
            220,
            2,
            1.15,
            79.4,
            "TopologyDagCheckerLockContention_spof_detect_edge_Probe_091"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_092",
            "async_queue_decouple_invariantaudit",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "RealTimeAds_TopologyDagChecker",
            50,
            3,
            1.3,
            96.0,
            "TopologyDagCheckerInvariantAudit_async_queue_decouple_Probe_092"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_093",
            "read_replica_split_failoverdrill",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "DistributedKV_TopologyDagChecker",
            68,
            4,
            1.45,
            95.0,
            "TopologyDagCheckerFailoverDrill_read_replica_split_Probe_093"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_094",
            "cdn_edge_shield_productiontrace",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "CloudInfra_TopologyDagChecker",
            100,
            5,
            1.6,
            90.3,
            "TopologyDagCheckerProductionTrace_cdn_edge_shield_Probe_094"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_095",
            "region_failover_baseline",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "HyperScaleDB_TopologyDagChecker",
            138,
            1,
            1.75,
            85.6,
            "TopologyDagCheckerBaseline_region_failover_Probe_095"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_096",
            "spof_detect_edge_streamingload",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "DevProductivity_TopologyDagChecker",
            180,
            2,
            1.9,
            79.7,
            "TopologyDagCheckerStreamingLoad_spof_detect_edge_Probe_096"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_097",
            "async_queue_decouple_scaleout",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "RealTimeAds_TopologyDagChecker",
            250,
            3,
            2.05,
            71.0,
            "TopologyDagCheckerScaleOut_async_queue_decouple_Probe_097"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_098",
            "read_replica_split_latencybudget",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "DistributedKV_TopologyDagChecker",
            80,
            4,
            2.2,
            96.0,
            "TopologyDagCheckerLatencyBudget_read_replica_split_Probe_098"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_099",
            "cdn_edge_shield_memoryceiling",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "CloudInfra_TopologyDagChecker",
            98,
            5,
            1.0,
            96.0,
            "TopologyDagCheckerMemoryCeiling_cdn_edge_shield_Probe_099"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_100",
            "region_failover_regressioncheck",
            "O_N_LINEAR_TOPOLOGYDAGCHECKER",
            "HyperScaleDB_TopologyDagChecker",
            130,
            1,
            1.15,
            91.7,
            "TopologyDagCheckerRegressionCheck_region_failover_Probe_100"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_spof_detect_edge_101",
            "spof_detect_edge_zerodowntime",
            "O_N_LOG_N_TOPOLOGYDAGCHECKER",
            "DevProductivity_TopologyDagChecker",
            168,
            2,
            1.3,
            87.0,
            "TopologyDagCheckerZeroDowntime_spof_detect_edge_Probe_101"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_async_queue_decouple_102",
            "async_queue_decouple_staffreview",
            "O_N_SQRT_N_TOPOLOGYDAGCHECKER",
            "RealTimeAds_TopologyDagChecker",
            125,
            3,
            1.45,
            81.1,
            "TopologyDagCheckerStaffReview_async_queue_decouple_Probe_102"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_read_replica_split_103",
            "read_replica_split_edgeboundary",
            "O_N_2_QUAD_TOPOLOGYDAGCHECKER",
            "DistributedKV_TopologyDagChecker",
            195,
            4,
            1.6,
            72.4,
            "TopologyDagCheckerEdgeBoundary_read_replica_split_Probe_103"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_cdn_edge_shield_104",
            "cdn_edge_shield_faultrecovery",
            "O_1_CONST_TOPOLOGYDAGCHECKER",
            "CloudInfra_TopologyDagChecker",
            25,
            5,
            1.75,
            91.0,
            "TopologyDagCheckerFaultRecovery_cdn_edge_shield_Probe_104"
        ));
        batch.add(new TopologyDagCheckerScenarioSpec(
            "topology_dag_checker_region_failover_105",
            "region_failover_shardrebalance",
            "O_LOG_N_TOPOLOGYDAGCHECKER",
            "HyperScaleDB_TopologyDagChecker",
            43,
            1,
            1.9,
            96.0,
            "TopologyDagCheckerShardRebalance_region_failover_Probe_105"
        ));
        return batch;
    }

    public double computeTopologyDagCheckerSpofDetectEdgeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TopologyDagChecker.spof_detect_edge");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTopologyDagCheckerAsyncQueueDecoupleMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TopologyDagChecker.async_queue_decouple");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTopologyDagCheckerReadReplicaSplitMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TopologyDagChecker.read_replica_split");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTopologyDagCheckerCdnEdgeShieldMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TopologyDagChecker.cdn_edge_shield");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTopologyDagCheckerRegionFailoverMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TopologyDagChecker.region_failover");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
