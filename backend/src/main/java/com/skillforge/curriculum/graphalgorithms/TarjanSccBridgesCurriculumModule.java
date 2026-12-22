package com.skillforge.curriculum.graphalgorithms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TarjanSccBridgesCurriculumModule {

    public record TarjanSccBridgesScenarioSpec(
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

    public record TarjanSccBridgesEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<TarjanSccBridgesScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, TarjanSccBridgesScenarioSpec> registryIndex = new LinkedHashMap<>();

    public TarjanSccBridgesCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<TarjanSccBridgesScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public TarjanSccBridgesEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<TarjanSccBridgesScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new TarjanSccBridgesEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<TarjanSccBridgesScenarioSpec> loadPhaseOneEntries() {
        List<TarjanSccBridgesScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_001",
            "lowlink_dfs_edgeboundary",
            "O_LOG_N_TARJANSCCBRIDGES",
            "CloudInfra_TarjanSccBridges",
            33,
            2,
            1.15,
            96.0,
            "TarjanSccBridgesEdgeBoundary_lowlink_dfs_Probe_001"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_002",
            "articulation_point_faultrecovery",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "HyperScaleDB_TarjanSccBridges",
            65,
            3,
            1.3,
            91.7,
            "TarjanSccBridgesFaultRecovery_articulation_point_Probe_002"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_003",
            "bridge_edge_shardrebalance",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "DevProductivity_TarjanSccBridges",
            103,
            4,
            1.45,
            87.0,
            "TarjanSccBridgesShardRebalance_bridge_edge_Probe_003"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_004",
            "condensation_dag_lockcontention",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "RealTimeAds_TarjanSccBridges",
            145,
            5,
            1.6,
            81.1,
            "TarjanSccBridgesLockContention_condensation_dag_Probe_004"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_005",
            "two_sat_imply_invariantaudit",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "DistributedKV_TarjanSccBridges",
            215,
            1,
            1.75,
            72.4,
            "TarjanSccBridgesInvariantAudit_two_sat_imply_Probe_005"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_006",
            "lowlink_dfs_failoverdrill",
            "O_1_CONST_TARJANSCCBRIDGES",
            "CloudInfra_TarjanSccBridges",
            45,
            2,
            1.9,
            91.0,
            "TarjanSccBridgesFailoverDrill_lowlink_dfs_Probe_006"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_007",
            "articulation_point_productiontrace",
            "O_LOG_N_TARJANSCCBRIDGES",
            "HyperScaleDB_TarjanSccBridges",
            63,
            3,
            2.05,
            96.0,
            "TarjanSccBridgesProductionTrace_articulation_point_Probe_007"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_008",
            "bridge_edge_baseline",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "DevProductivity_TarjanSccBridges",
            95,
            4,
            2.2,
            93.1,
            "TarjanSccBridgesBaseline_bridge_edge_Probe_008"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_009",
            "condensation_dag_streamingload",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "RealTimeAds_TarjanSccBridges",
            133,
            5,
            1.0,
            88.4,
            "TarjanSccBridgesStreamingLoad_condensation_dag_Probe_009"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_010",
            "two_sat_imply_scaleout",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "DistributedKV_TarjanSccBridges",
            175,
            1,
            1.15,
            82.5,
            "TarjanSccBridgesScaleOut_two_sat_imply_Probe_010"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_011",
            "lowlink_dfs_latencybudget",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "CloudInfra_TarjanSccBridges",
            245,
            2,
            1.3,
            73.8,
            "TarjanSccBridgesLatencyBudget_lowlink_dfs_Probe_011"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_012",
            "articulation_point_memoryceiling",
            "O_1_CONST_TARJANSCCBRIDGES",
            "HyperScaleDB_TarjanSccBridges",
            75,
            3,
            1.45,
            92.4,
            "TarjanSccBridgesMemoryCeiling_articulation_point_Probe_012"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_013",
            "bridge_edge_regressioncheck",
            "O_LOG_N_TARJANSCCBRIDGES",
            "DevProductivity_TarjanSccBridges",
            93,
            4,
            1.6,
            89.4,
            "TarjanSccBridgesRegressionCheck_bridge_edge_Probe_013"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_014",
            "condensation_dag_zerodowntime",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "RealTimeAds_TarjanSccBridges",
            125,
            5,
            1.75,
            94.5,
            "TarjanSccBridgesZeroDowntime_condensation_dag_Probe_014"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_015",
            "two_sat_imply_staffreview",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "DistributedKV_TarjanSccBridges",
            163,
            1,
            1.9,
            89.8,
            "TarjanSccBridgesStaffReview_two_sat_imply_Probe_015"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_016",
            "lowlink_dfs_edgeboundary",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "CloudInfra_TarjanSccBridges",
            205,
            2,
            2.05,
            83.9,
            "TarjanSccBridgesEdgeBoundary_lowlink_dfs_Probe_016"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_017",
            "articulation_point_faultrecovery",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "HyperScaleDB_TarjanSccBridges",
            190,
            3,
            2.2,
            75.2,
            "TarjanSccBridgesFaultRecovery_articulation_point_Probe_017"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_018",
            "bridge_edge_shardrebalance",
            "O_1_CONST_TARJANSCCBRIDGES",
            "DevProductivity_TarjanSccBridges",
            20,
            4,
            1.0,
            93.8,
            "TarjanSccBridgesShardRebalance_bridge_edge_Probe_018"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_019",
            "condensation_dag_lockcontention",
            "O_LOG_N_TARJANSCCBRIDGES",
            "RealTimeAds_TarjanSccBridges",
            38,
            5,
            1.15,
            90.8,
            "TarjanSccBridgesLockContention_condensation_dag_Probe_019"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_020",
            "two_sat_imply_invariantaudit",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "DistributedKV_TarjanSccBridges",
            70,
            1,
            1.3,
            86.1,
            "TarjanSccBridgesInvariantAudit_two_sat_imply_Probe_020"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_021",
            "lowlink_dfs_failoverdrill",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "CloudInfra_TarjanSccBridges",
            108,
            2,
            1.45,
            91.2,
            "TarjanSccBridgesFailoverDrill_lowlink_dfs_Probe_021"
        ));
        return batch;
    }

    private static List<TarjanSccBridgesScenarioSpec> loadPhaseTwoEntries() {
        List<TarjanSccBridgesScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_022",
            "articulation_point_lockcontention",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "FinTechLedger_TarjanSccBridges",
            215,
            3,
            1.6,
            78.0,
            "TarjanSccBridgesLockContention_articulation_point_Probe_022"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_023",
            "bridge_edge_invariantaudit",
            "O_1_CONST_TARJANSCCBRIDGES",
            "EdgeSecurity_TarjanSccBridges",
            45,
            4,
            1.75,
            96.0,
            "TarjanSccBridgesInvariantAudit_bridge_edge_Probe_023"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_024",
            "condensation_dag_failoverdrill",
            "O_LOG_N_TARJANSCCBRIDGES",
            "CorePlatform_TarjanSccBridges",
            63,
            5,
            1.9,
            93.6,
            "TarjanSccBridgesFailoverDrill_condensation_dag_Probe_024"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_025",
            "two_sat_imply_productiontrace",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "AutonomousML_TarjanSccBridges",
            95,
            1,
            2.05,
            88.9,
            "TarjanSccBridgesProductionTrace_two_sat_imply_Probe_025"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_026",
            "lowlink_dfs_baseline",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "StreamIngest_TarjanSccBridges",
            133,
            2,
            2.2,
            84.2,
            "TarjanSccBridgesBaseline_lowlink_dfs_Probe_026"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_027",
            "articulation_point_streamingload",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "FinTechLedger_TarjanSccBridges",
            175,
            3,
            1.0,
            78.3,
            "TarjanSccBridgesStreamingLoad_articulation_point_Probe_027"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_028",
            "bridge_edge_scaleout",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "EdgeSecurity_TarjanSccBridges",
            245,
            4,
            1.15,
            79.4,
            "TarjanSccBridgesScaleOut_bridge_edge_Probe_028"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_029",
            "condensation_dag_latencybudget",
            "O_1_CONST_TARJANSCCBRIDGES",
            "CorePlatform_TarjanSccBridges",
            75,
            5,
            1.3,
            96.0,
            "TarjanSccBridgesLatencyBudget_condensation_dag_Probe_029"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_030",
            "two_sat_imply_memoryceiling",
            "O_LOG_N_TARJANSCCBRIDGES",
            "AutonomousML_TarjanSccBridges",
            93,
            1,
            1.45,
            95.0,
            "TarjanSccBridgesMemoryCeiling_two_sat_imply_Probe_030"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_031",
            "lowlink_dfs_regressioncheck",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "StreamIngest_TarjanSccBridges",
            125,
            2,
            1.6,
            90.3,
            "TarjanSccBridgesRegressionCheck_lowlink_dfs_Probe_031"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_032",
            "articulation_point_zerodowntime",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "FinTechLedger_TarjanSccBridges",
            163,
            3,
            1.75,
            85.6,
            "TarjanSccBridgesZeroDowntime_articulation_point_Probe_032"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_033",
            "bridge_edge_staffreview",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "EdgeSecurity_TarjanSccBridges",
            205,
            4,
            1.9,
            79.7,
            "TarjanSccBridgesStaffReview_bridge_edge_Probe_033"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_034",
            "condensation_dag_edgeboundary",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "CorePlatform_TarjanSccBridges",
            190,
            5,
            2.05,
            71.0,
            "TarjanSccBridgesEdgeBoundary_condensation_dag_Probe_034"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_035",
            "two_sat_imply_faultrecovery",
            "O_1_CONST_TARJANSCCBRIDGES",
            "AutonomousML_TarjanSccBridges",
            20,
            1,
            2.2,
            96.0,
            "TarjanSccBridgesFaultRecovery_two_sat_imply_Probe_035"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_036",
            "lowlink_dfs_shardrebalance",
            "O_LOG_N_TARJANSCCBRIDGES",
            "StreamIngest_TarjanSccBridges",
            38,
            2,
            1.0,
            96.0,
            "TarjanSccBridgesShardRebalance_lowlink_dfs_Probe_036"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_037",
            "articulation_point_lockcontention",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "FinTechLedger_TarjanSccBridges",
            70,
            3,
            1.15,
            91.7,
            "TarjanSccBridgesLockContention_articulation_point_Probe_037"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_038",
            "bridge_edge_invariantaudit",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "EdgeSecurity_TarjanSccBridges",
            108,
            4,
            1.3,
            87.0,
            "TarjanSccBridgesInvariantAudit_bridge_edge_Probe_038"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_039",
            "condensation_dag_failoverdrill",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "CorePlatform_TarjanSccBridges",
            150,
            5,
            1.45,
            81.1,
            "TarjanSccBridgesFailoverDrill_condensation_dag_Probe_039"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_040",
            "two_sat_imply_productiontrace",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "AutonomousML_TarjanSccBridges",
            220,
            1,
            1.6,
            72.4,
            "TarjanSccBridgesProductionTrace_two_sat_imply_Probe_040"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_041",
            "lowlink_dfs_baseline",
            "O_1_CONST_TARJANSCCBRIDGES",
            "StreamIngest_TarjanSccBridges",
            50,
            2,
            1.75,
            91.0,
            "TarjanSccBridgesBaseline_lowlink_dfs_Probe_041"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_042",
            "articulation_point_streamingload",
            "O_LOG_N_TARJANSCCBRIDGES",
            "FinTechLedger_TarjanSccBridges",
            68,
            3,
            1.9,
            96.0,
            "TarjanSccBridgesStreamingLoad_articulation_point_Probe_042"
        ));
        return batch;
    }

    private static List<TarjanSccBridgesScenarioSpec> loadPhaseThreeEntries() {
        List<TarjanSccBridgesScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_043",
            "bridge_edge_productiontrace",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "RealTimeAds_TarjanSccBridges",
            133,
            4,
            2.05,
            89.8,
            "TarjanSccBridgesProductionTrace_bridge_edge_Probe_043"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_044",
            "condensation_dag_baseline",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "DistributedKV_TarjanSccBridges",
            175,
            5,
            2.2,
            83.9,
            "TarjanSccBridgesBaseline_condensation_dag_Probe_044"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_045",
            "two_sat_imply_streamingload",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "CloudInfra_TarjanSccBridges",
            245,
            1,
            1.0,
            75.2,
            "TarjanSccBridgesStreamingLoad_two_sat_imply_Probe_045"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_046",
            "lowlink_dfs_scaleout",
            "O_1_CONST_TARJANSCCBRIDGES",
            "HyperScaleDB_TarjanSccBridges",
            75,
            2,
            1.15,
            93.8,
            "TarjanSccBridgesScaleOut_lowlink_dfs_Probe_046"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_047",
            "articulation_point_latencybudget",
            "O_LOG_N_TARJANSCCBRIDGES",
            "DevProductivity_TarjanSccBridges",
            93,
            3,
            1.3,
            90.8,
            "TarjanSccBridgesLatencyBudget_articulation_point_Probe_047"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_048",
            "bridge_edge_memoryceiling",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "RealTimeAds_TarjanSccBridges",
            125,
            4,
            1.45,
            86.1,
            "TarjanSccBridgesMemoryCeiling_bridge_edge_Probe_048"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_049",
            "condensation_dag_regressioncheck",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "DistributedKV_TarjanSccBridges",
            163,
            5,
            1.6,
            91.2,
            "TarjanSccBridgesRegressionCheck_condensation_dag_Probe_049"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_050",
            "two_sat_imply_zerodowntime",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "CloudInfra_TarjanSccBridges",
            205,
            1,
            1.75,
            85.3,
            "TarjanSccBridgesZeroDowntime_two_sat_imply_Probe_050"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_051",
            "lowlink_dfs_staffreview",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "HyperScaleDB_TarjanSccBridges",
            190,
            2,
            1.9,
            76.6,
            "TarjanSccBridgesStaffReview_lowlink_dfs_Probe_051"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_052",
            "articulation_point_edgeboundary",
            "O_1_CONST_TARJANSCCBRIDGES",
            "DevProductivity_TarjanSccBridges",
            20,
            3,
            2.05,
            95.2,
            "TarjanSccBridgesEdgeBoundary_articulation_point_Probe_052"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_053",
            "bridge_edge_faultrecovery",
            "O_LOG_N_TARJANSCCBRIDGES",
            "RealTimeAds_TarjanSccBridges",
            38,
            4,
            2.2,
            92.2,
            "TarjanSccBridgesFaultRecovery_bridge_edge_Probe_053"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_054",
            "condensation_dag_shardrebalance",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "DistributedKV_TarjanSccBridges",
            70,
            5,
            1.0,
            87.5,
            "TarjanSccBridgesShardRebalance_condensation_dag_Probe_054"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_055",
            "two_sat_imply_lockcontention",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "CloudInfra_TarjanSccBridges",
            108,
            1,
            1.15,
            82.8,
            "TarjanSccBridgesLockContention_two_sat_imply_Probe_055"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_056",
            "lowlink_dfs_invariantaudit",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "HyperScaleDB_TarjanSccBridges",
            150,
            2,
            1.3,
            86.7,
            "TarjanSccBridgesInvariantAudit_lowlink_dfs_Probe_056"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_057",
            "articulation_point_failoverdrill",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "DevProductivity_TarjanSccBridges",
            220,
            3,
            1.45,
            78.0,
            "TarjanSccBridgesFailoverDrill_articulation_point_Probe_057"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_058",
            "bridge_edge_productiontrace",
            "O_1_CONST_TARJANSCCBRIDGES",
            "RealTimeAds_TarjanSccBridges",
            50,
            4,
            1.6,
            96.0,
            "TarjanSccBridgesProductionTrace_bridge_edge_Probe_058"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_059",
            "condensation_dag_baseline",
            "O_LOG_N_TARJANSCCBRIDGES",
            "DistributedKV_TarjanSccBridges",
            68,
            5,
            1.75,
            93.6,
            "TarjanSccBridgesBaseline_condensation_dag_Probe_059"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_060",
            "two_sat_imply_streamingload",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "CloudInfra_TarjanSccBridges",
            100,
            1,
            1.9,
            88.9,
            "TarjanSccBridgesStreamingLoad_two_sat_imply_Probe_060"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_061",
            "lowlink_dfs_scaleout",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "HyperScaleDB_TarjanSccBridges",
            138,
            2,
            2.05,
            84.2,
            "TarjanSccBridgesScaleOut_lowlink_dfs_Probe_061"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_062",
            "articulation_point_latencybudget",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "DevProductivity_TarjanSccBridges",
            180,
            3,
            2.2,
            78.3,
            "TarjanSccBridgesLatencyBudget_articulation_point_Probe_062"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_063",
            "bridge_edge_memoryceiling",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "RealTimeAds_TarjanSccBridges",
            250,
            4,
            1.0,
            79.4,
            "TarjanSccBridgesMemoryCeiling_bridge_edge_Probe_063"
        ));
        return batch;
    }

    private static List<TarjanSccBridgesScenarioSpec> loadPhaseFourEntries() {
        List<TarjanSccBridgesScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_064",
            "condensation_dag_scaleout",
            "O_LOG_N_TARJANSCCBRIDGES",
            "AutonomousML_TarjanSccBridges",
            93,
            5,
            1.15,
            96.0,
            "TarjanSccBridgesScaleOut_condensation_dag_Probe_064"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_065",
            "two_sat_imply_latencybudget",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "StreamIngest_TarjanSccBridges",
            125,
            1,
            1.3,
            91.7,
            "TarjanSccBridgesLatencyBudget_two_sat_imply_Probe_065"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_066",
            "lowlink_dfs_memoryceiling",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "FinTechLedger_TarjanSccBridges",
            163,
            2,
            1.45,
            87.0,
            "TarjanSccBridgesMemoryCeiling_lowlink_dfs_Probe_066"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_067",
            "articulation_point_regressioncheck",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "EdgeSecurity_TarjanSccBridges",
            205,
            3,
            1.6,
            81.1,
            "TarjanSccBridgesRegressionCheck_articulation_point_Probe_067"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_068",
            "bridge_edge_zerodowntime",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "CorePlatform_TarjanSccBridges",
            190,
            4,
            1.75,
            72.4,
            "TarjanSccBridgesZeroDowntime_bridge_edge_Probe_068"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_069",
            "condensation_dag_staffreview",
            "O_1_CONST_TARJANSCCBRIDGES",
            "AutonomousML_TarjanSccBridges",
            20,
            5,
            1.9,
            91.0,
            "TarjanSccBridgesStaffReview_condensation_dag_Probe_069"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_070",
            "two_sat_imply_edgeboundary",
            "O_LOG_N_TARJANSCCBRIDGES",
            "StreamIngest_TarjanSccBridges",
            38,
            1,
            2.05,
            96.0,
            "TarjanSccBridgesEdgeBoundary_two_sat_imply_Probe_070"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_071",
            "lowlink_dfs_faultrecovery",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "FinTechLedger_TarjanSccBridges",
            70,
            2,
            2.2,
            93.1,
            "TarjanSccBridgesFaultRecovery_lowlink_dfs_Probe_071"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_072",
            "articulation_point_shardrebalance",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "EdgeSecurity_TarjanSccBridges",
            108,
            3,
            1.0,
            88.4,
            "TarjanSccBridgesShardRebalance_articulation_point_Probe_072"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_073",
            "bridge_edge_lockcontention",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "CorePlatform_TarjanSccBridges",
            150,
            4,
            1.15,
            82.5,
            "TarjanSccBridgesLockContention_bridge_edge_Probe_073"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_074",
            "condensation_dag_invariantaudit",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "AutonomousML_TarjanSccBridges",
            220,
            5,
            1.3,
            73.8,
            "TarjanSccBridgesInvariantAudit_condensation_dag_Probe_074"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_075",
            "two_sat_imply_failoverdrill",
            "O_1_CONST_TARJANSCCBRIDGES",
            "StreamIngest_TarjanSccBridges",
            50,
            1,
            1.45,
            92.4,
            "TarjanSccBridgesFailoverDrill_two_sat_imply_Probe_075"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_076",
            "lowlink_dfs_productiontrace",
            "O_LOG_N_TARJANSCCBRIDGES",
            "FinTechLedger_TarjanSccBridges",
            68,
            2,
            1.6,
            89.4,
            "TarjanSccBridgesProductionTrace_lowlink_dfs_Probe_076"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_077",
            "articulation_point_baseline",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "EdgeSecurity_TarjanSccBridges",
            100,
            3,
            1.75,
            94.5,
            "TarjanSccBridgesBaseline_articulation_point_Probe_077"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_078",
            "bridge_edge_streamingload",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "CorePlatform_TarjanSccBridges",
            138,
            4,
            1.9,
            89.8,
            "TarjanSccBridgesStreamingLoad_bridge_edge_Probe_078"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_079",
            "condensation_dag_scaleout",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "AutonomousML_TarjanSccBridges",
            180,
            5,
            2.05,
            83.9,
            "TarjanSccBridgesScaleOut_condensation_dag_Probe_079"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_080",
            "two_sat_imply_latencybudget",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "StreamIngest_TarjanSccBridges",
            250,
            1,
            2.2,
            75.2,
            "TarjanSccBridgesLatencyBudget_two_sat_imply_Probe_080"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_081",
            "lowlink_dfs_memoryceiling",
            "O_1_CONST_TARJANSCCBRIDGES",
            "FinTechLedger_TarjanSccBridges",
            80,
            2,
            1.0,
            93.8,
            "TarjanSccBridgesMemoryCeiling_lowlink_dfs_Probe_081"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_082",
            "articulation_point_regressioncheck",
            "O_LOG_N_TARJANSCCBRIDGES",
            "EdgeSecurity_TarjanSccBridges",
            98,
            3,
            1.15,
            90.8,
            "TarjanSccBridgesRegressionCheck_articulation_point_Probe_082"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_083",
            "bridge_edge_zerodowntime",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "CorePlatform_TarjanSccBridges",
            130,
            4,
            1.3,
            86.1,
            "TarjanSccBridgesZeroDowntime_bridge_edge_Probe_083"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_084",
            "condensation_dag_staffreview",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "AutonomousML_TarjanSccBridges",
            168,
            5,
            1.45,
            91.2,
            "TarjanSccBridgesStaffReview_condensation_dag_Probe_084"
        ));
        return batch;
    }

    private static List<TarjanSccBridgesScenarioSpec> loadPhaseFiveEntries() {
        List<TarjanSccBridgesScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_085",
            "two_sat_imply_regressioncheck",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "HyperScaleDB_TarjanSccBridges",
            190,
            1,
            1.6,
            78.0,
            "TarjanSccBridgesRegressionCheck_two_sat_imply_Probe_085"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_086",
            "lowlink_dfs_zerodowntime",
            "O_1_CONST_TARJANSCCBRIDGES",
            "DevProductivity_TarjanSccBridges",
            20,
            2,
            1.75,
            96.0,
            "TarjanSccBridgesZeroDowntime_lowlink_dfs_Probe_086"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_087",
            "articulation_point_staffreview",
            "O_LOG_N_TARJANSCCBRIDGES",
            "RealTimeAds_TarjanSccBridges",
            38,
            3,
            1.9,
            93.6,
            "TarjanSccBridgesStaffReview_articulation_point_Probe_087"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_088",
            "bridge_edge_edgeboundary",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "DistributedKV_TarjanSccBridges",
            70,
            4,
            2.05,
            88.9,
            "TarjanSccBridgesEdgeBoundary_bridge_edge_Probe_088"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_089",
            "condensation_dag_faultrecovery",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "CloudInfra_TarjanSccBridges",
            108,
            5,
            2.2,
            84.2,
            "TarjanSccBridgesFaultRecovery_condensation_dag_Probe_089"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_090",
            "two_sat_imply_shardrebalance",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "HyperScaleDB_TarjanSccBridges",
            150,
            1,
            1.0,
            78.3,
            "TarjanSccBridgesShardRebalance_two_sat_imply_Probe_090"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_091",
            "lowlink_dfs_lockcontention",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "DevProductivity_TarjanSccBridges",
            220,
            2,
            1.15,
            79.4,
            "TarjanSccBridgesLockContention_lowlink_dfs_Probe_091"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_092",
            "articulation_point_invariantaudit",
            "O_1_CONST_TARJANSCCBRIDGES",
            "RealTimeAds_TarjanSccBridges",
            50,
            3,
            1.3,
            96.0,
            "TarjanSccBridgesInvariantAudit_articulation_point_Probe_092"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_093",
            "bridge_edge_failoverdrill",
            "O_LOG_N_TARJANSCCBRIDGES",
            "DistributedKV_TarjanSccBridges",
            68,
            4,
            1.45,
            95.0,
            "TarjanSccBridgesFailoverDrill_bridge_edge_Probe_093"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_094",
            "condensation_dag_productiontrace",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "CloudInfra_TarjanSccBridges",
            100,
            5,
            1.6,
            90.3,
            "TarjanSccBridgesProductionTrace_condensation_dag_Probe_094"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_095",
            "two_sat_imply_baseline",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "HyperScaleDB_TarjanSccBridges",
            138,
            1,
            1.75,
            85.6,
            "TarjanSccBridgesBaseline_two_sat_imply_Probe_095"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_096",
            "lowlink_dfs_streamingload",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "DevProductivity_TarjanSccBridges",
            180,
            2,
            1.9,
            79.7,
            "TarjanSccBridgesStreamingLoad_lowlink_dfs_Probe_096"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_097",
            "articulation_point_scaleout",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "RealTimeAds_TarjanSccBridges",
            250,
            3,
            2.05,
            71.0,
            "TarjanSccBridgesScaleOut_articulation_point_Probe_097"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_098",
            "bridge_edge_latencybudget",
            "O_1_CONST_TARJANSCCBRIDGES",
            "DistributedKV_TarjanSccBridges",
            80,
            4,
            2.2,
            96.0,
            "TarjanSccBridgesLatencyBudget_bridge_edge_Probe_098"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_099",
            "condensation_dag_memoryceiling",
            "O_LOG_N_TARJANSCCBRIDGES",
            "CloudInfra_TarjanSccBridges",
            98,
            5,
            1.0,
            96.0,
            "TarjanSccBridgesMemoryCeiling_condensation_dag_Probe_099"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_100",
            "two_sat_imply_regressioncheck",
            "O_N_LINEAR_TARJANSCCBRIDGES",
            "HyperScaleDB_TarjanSccBridges",
            130,
            1,
            1.15,
            91.7,
            "TarjanSccBridgesRegressionCheck_two_sat_imply_Probe_100"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_lowlink_dfs_101",
            "lowlink_dfs_zerodowntime",
            "O_N_LOG_N_TARJANSCCBRIDGES",
            "DevProductivity_TarjanSccBridges",
            168,
            2,
            1.3,
            87.0,
            "TarjanSccBridgesZeroDowntime_lowlink_dfs_Probe_101"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_articulation_point_102",
            "articulation_point_staffreview",
            "O_N_SQRT_N_TARJANSCCBRIDGES",
            "RealTimeAds_TarjanSccBridges",
            125,
            3,
            1.45,
            81.1,
            "TarjanSccBridgesStaffReview_articulation_point_Probe_102"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_bridge_edge_103",
            "bridge_edge_edgeboundary",
            "O_N_2_QUAD_TARJANSCCBRIDGES",
            "DistributedKV_TarjanSccBridges",
            195,
            4,
            1.6,
            72.4,
            "TarjanSccBridgesEdgeBoundary_bridge_edge_Probe_103"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_condensation_dag_104",
            "condensation_dag_faultrecovery",
            "O_1_CONST_TARJANSCCBRIDGES",
            "CloudInfra_TarjanSccBridges",
            25,
            5,
            1.75,
            91.0,
            "TarjanSccBridgesFaultRecovery_condensation_dag_Probe_104"
        ));
        batch.add(new TarjanSccBridgesScenarioSpec(
            "tarjan_scc_bridges_two_sat_imply_105",
            "two_sat_imply_shardrebalance",
            "O_LOG_N_TARJANSCCBRIDGES",
            "HyperScaleDB_TarjanSccBridges",
            43,
            1,
            1.9,
            96.0,
            "TarjanSccBridgesShardRebalance_two_sat_imply_Probe_105"
        ));
        return batch;
    }

    public double computeTarjanSccBridgesLowlinkDfsMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TarjanSccBridges.lowlink_dfs");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTarjanSccBridgesArticulationPointMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TarjanSccBridges.articulation_point");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTarjanSccBridgesBridgeEdgeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TarjanSccBridges.bridge_edge");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTarjanSccBridgesCondensationDagMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TarjanSccBridges.condensation_dag");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTarjanSccBridgesTwoSatImplyMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TarjanSccBridges.two_sat_imply");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
