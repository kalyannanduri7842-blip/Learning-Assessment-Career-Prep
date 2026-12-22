package com.skillforge.curriculum.dynamicprogramming;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TreeRerootingDpCurriculumModule {

    public record TreeRerootingDpScenarioSpec(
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

    public record TreeRerootingDpEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<TreeRerootingDpScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, TreeRerootingDpScenarioSpec> registryIndex = new LinkedHashMap<>();

    public TreeRerootingDpCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<TreeRerootingDpScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public TreeRerootingDpEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<TreeRerootingDpScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new TreeRerootingDpEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<TreeRerootingDpScenarioSpec> loadPhaseOneEntries() {
        List<TreeRerootingDpScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_001",
            "subtree_merge_edgeboundary",
            "O_LOG_N_TREEREROOTINGDP",
            "CloudInfra_TreeRerootingDp",
            33,
            2,
            1.15,
            96.0,
            "TreeRerootingDpEdgeBoundary_subtree_merge_Probe_001"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_002",
            "house_robber_tree_faultrecovery",
            "O_N_LINEAR_TREEREROOTINGDP",
            "HyperScaleDB_TreeRerootingDp",
            65,
            3,
            1.3,
            91.7,
            "TreeRerootingDpFaultRecovery_house_robber_tree_Probe_002"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_003",
            "diameter_dp_shardrebalance",
            "O_N_LOG_N_TREEREROOTINGDP",
            "DevProductivity_TreeRerootingDp",
            103,
            4,
            1.45,
            87.0,
            "TreeRerootingDpShardRebalance_diameter_dp_Probe_003"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_004",
            "independent_set_lockcontention",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "RealTimeAds_TreeRerootingDp",
            145,
            5,
            1.6,
            81.1,
            "TreeRerootingDpLockContention_independent_set_Probe_004"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_005",
            "centroid_cost_invariantaudit",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "DistributedKV_TreeRerootingDp",
            215,
            1,
            1.75,
            72.4,
            "TreeRerootingDpInvariantAudit_centroid_cost_Probe_005"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_006",
            "subtree_merge_failoverdrill",
            "O_1_CONST_TREEREROOTINGDP",
            "CloudInfra_TreeRerootingDp",
            45,
            2,
            1.9,
            91.0,
            "TreeRerootingDpFailoverDrill_subtree_merge_Probe_006"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_007",
            "house_robber_tree_productiontrace",
            "O_LOG_N_TREEREROOTINGDP",
            "HyperScaleDB_TreeRerootingDp",
            63,
            3,
            2.05,
            96.0,
            "TreeRerootingDpProductionTrace_house_robber_tree_Probe_007"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_008",
            "diameter_dp_baseline",
            "O_N_LINEAR_TREEREROOTINGDP",
            "DevProductivity_TreeRerootingDp",
            95,
            4,
            2.2,
            93.1,
            "TreeRerootingDpBaseline_diameter_dp_Probe_008"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_009",
            "independent_set_streamingload",
            "O_N_LOG_N_TREEREROOTINGDP",
            "RealTimeAds_TreeRerootingDp",
            133,
            5,
            1.0,
            88.4,
            "TreeRerootingDpStreamingLoad_independent_set_Probe_009"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_010",
            "centroid_cost_scaleout",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "DistributedKV_TreeRerootingDp",
            175,
            1,
            1.15,
            82.5,
            "TreeRerootingDpScaleOut_centroid_cost_Probe_010"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_011",
            "subtree_merge_latencybudget",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "CloudInfra_TreeRerootingDp",
            245,
            2,
            1.3,
            73.8,
            "TreeRerootingDpLatencyBudget_subtree_merge_Probe_011"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_012",
            "house_robber_tree_memoryceiling",
            "O_1_CONST_TREEREROOTINGDP",
            "HyperScaleDB_TreeRerootingDp",
            75,
            3,
            1.45,
            92.4,
            "TreeRerootingDpMemoryCeiling_house_robber_tree_Probe_012"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_013",
            "diameter_dp_regressioncheck",
            "O_LOG_N_TREEREROOTINGDP",
            "DevProductivity_TreeRerootingDp",
            93,
            4,
            1.6,
            89.4,
            "TreeRerootingDpRegressionCheck_diameter_dp_Probe_013"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_014",
            "independent_set_zerodowntime",
            "O_N_LINEAR_TREEREROOTINGDP",
            "RealTimeAds_TreeRerootingDp",
            125,
            5,
            1.75,
            94.5,
            "TreeRerootingDpZeroDowntime_independent_set_Probe_014"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_015",
            "centroid_cost_staffreview",
            "O_N_LOG_N_TREEREROOTINGDP",
            "DistributedKV_TreeRerootingDp",
            163,
            1,
            1.9,
            89.8,
            "TreeRerootingDpStaffReview_centroid_cost_Probe_015"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_016",
            "subtree_merge_edgeboundary",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "CloudInfra_TreeRerootingDp",
            205,
            2,
            2.05,
            83.9,
            "TreeRerootingDpEdgeBoundary_subtree_merge_Probe_016"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_017",
            "house_robber_tree_faultrecovery",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "HyperScaleDB_TreeRerootingDp",
            190,
            3,
            2.2,
            75.2,
            "TreeRerootingDpFaultRecovery_house_robber_tree_Probe_017"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_018",
            "diameter_dp_shardrebalance",
            "O_1_CONST_TREEREROOTINGDP",
            "DevProductivity_TreeRerootingDp",
            20,
            4,
            1.0,
            93.8,
            "TreeRerootingDpShardRebalance_diameter_dp_Probe_018"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_019",
            "independent_set_lockcontention",
            "O_LOG_N_TREEREROOTINGDP",
            "RealTimeAds_TreeRerootingDp",
            38,
            5,
            1.15,
            90.8,
            "TreeRerootingDpLockContention_independent_set_Probe_019"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_020",
            "centroid_cost_invariantaudit",
            "O_N_LINEAR_TREEREROOTINGDP",
            "DistributedKV_TreeRerootingDp",
            70,
            1,
            1.3,
            86.1,
            "TreeRerootingDpInvariantAudit_centroid_cost_Probe_020"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_021",
            "subtree_merge_failoverdrill",
            "O_N_LOG_N_TREEREROOTINGDP",
            "CloudInfra_TreeRerootingDp",
            108,
            2,
            1.45,
            91.2,
            "TreeRerootingDpFailoverDrill_subtree_merge_Probe_021"
        ));
        return batch;
    }

    private static List<TreeRerootingDpScenarioSpec> loadPhaseTwoEntries() {
        List<TreeRerootingDpScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_022",
            "house_robber_tree_lockcontention",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "FinTechLedger_TreeRerootingDp",
            215,
            3,
            1.6,
            78.0,
            "TreeRerootingDpLockContention_house_robber_tree_Probe_022"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_023",
            "diameter_dp_invariantaudit",
            "O_1_CONST_TREEREROOTINGDP",
            "EdgeSecurity_TreeRerootingDp",
            45,
            4,
            1.75,
            96.0,
            "TreeRerootingDpInvariantAudit_diameter_dp_Probe_023"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_024",
            "independent_set_failoverdrill",
            "O_LOG_N_TREEREROOTINGDP",
            "CorePlatform_TreeRerootingDp",
            63,
            5,
            1.9,
            93.6,
            "TreeRerootingDpFailoverDrill_independent_set_Probe_024"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_025",
            "centroid_cost_productiontrace",
            "O_N_LINEAR_TREEREROOTINGDP",
            "AutonomousML_TreeRerootingDp",
            95,
            1,
            2.05,
            88.9,
            "TreeRerootingDpProductionTrace_centroid_cost_Probe_025"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_026",
            "subtree_merge_baseline",
            "O_N_LOG_N_TREEREROOTINGDP",
            "StreamIngest_TreeRerootingDp",
            133,
            2,
            2.2,
            84.2,
            "TreeRerootingDpBaseline_subtree_merge_Probe_026"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_027",
            "house_robber_tree_streamingload",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "FinTechLedger_TreeRerootingDp",
            175,
            3,
            1.0,
            78.3,
            "TreeRerootingDpStreamingLoad_house_robber_tree_Probe_027"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_028",
            "diameter_dp_scaleout",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "EdgeSecurity_TreeRerootingDp",
            245,
            4,
            1.15,
            79.4,
            "TreeRerootingDpScaleOut_diameter_dp_Probe_028"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_029",
            "independent_set_latencybudget",
            "O_1_CONST_TREEREROOTINGDP",
            "CorePlatform_TreeRerootingDp",
            75,
            5,
            1.3,
            96.0,
            "TreeRerootingDpLatencyBudget_independent_set_Probe_029"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_030",
            "centroid_cost_memoryceiling",
            "O_LOG_N_TREEREROOTINGDP",
            "AutonomousML_TreeRerootingDp",
            93,
            1,
            1.45,
            95.0,
            "TreeRerootingDpMemoryCeiling_centroid_cost_Probe_030"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_031",
            "subtree_merge_regressioncheck",
            "O_N_LINEAR_TREEREROOTINGDP",
            "StreamIngest_TreeRerootingDp",
            125,
            2,
            1.6,
            90.3,
            "TreeRerootingDpRegressionCheck_subtree_merge_Probe_031"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_032",
            "house_robber_tree_zerodowntime",
            "O_N_LOG_N_TREEREROOTINGDP",
            "FinTechLedger_TreeRerootingDp",
            163,
            3,
            1.75,
            85.6,
            "TreeRerootingDpZeroDowntime_house_robber_tree_Probe_032"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_033",
            "diameter_dp_staffreview",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "EdgeSecurity_TreeRerootingDp",
            205,
            4,
            1.9,
            79.7,
            "TreeRerootingDpStaffReview_diameter_dp_Probe_033"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_034",
            "independent_set_edgeboundary",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "CorePlatform_TreeRerootingDp",
            190,
            5,
            2.05,
            71.0,
            "TreeRerootingDpEdgeBoundary_independent_set_Probe_034"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_035",
            "centroid_cost_faultrecovery",
            "O_1_CONST_TREEREROOTINGDP",
            "AutonomousML_TreeRerootingDp",
            20,
            1,
            2.2,
            96.0,
            "TreeRerootingDpFaultRecovery_centroid_cost_Probe_035"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_036",
            "subtree_merge_shardrebalance",
            "O_LOG_N_TREEREROOTINGDP",
            "StreamIngest_TreeRerootingDp",
            38,
            2,
            1.0,
            96.0,
            "TreeRerootingDpShardRebalance_subtree_merge_Probe_036"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_037",
            "house_robber_tree_lockcontention",
            "O_N_LINEAR_TREEREROOTINGDP",
            "FinTechLedger_TreeRerootingDp",
            70,
            3,
            1.15,
            91.7,
            "TreeRerootingDpLockContention_house_robber_tree_Probe_037"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_038",
            "diameter_dp_invariantaudit",
            "O_N_LOG_N_TREEREROOTINGDP",
            "EdgeSecurity_TreeRerootingDp",
            108,
            4,
            1.3,
            87.0,
            "TreeRerootingDpInvariantAudit_diameter_dp_Probe_038"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_039",
            "independent_set_failoverdrill",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "CorePlatform_TreeRerootingDp",
            150,
            5,
            1.45,
            81.1,
            "TreeRerootingDpFailoverDrill_independent_set_Probe_039"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_040",
            "centroid_cost_productiontrace",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "AutonomousML_TreeRerootingDp",
            220,
            1,
            1.6,
            72.4,
            "TreeRerootingDpProductionTrace_centroid_cost_Probe_040"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_041",
            "subtree_merge_baseline",
            "O_1_CONST_TREEREROOTINGDP",
            "StreamIngest_TreeRerootingDp",
            50,
            2,
            1.75,
            91.0,
            "TreeRerootingDpBaseline_subtree_merge_Probe_041"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_042",
            "house_robber_tree_streamingload",
            "O_LOG_N_TREEREROOTINGDP",
            "FinTechLedger_TreeRerootingDp",
            68,
            3,
            1.9,
            96.0,
            "TreeRerootingDpStreamingLoad_house_robber_tree_Probe_042"
        ));
        return batch;
    }

    private static List<TreeRerootingDpScenarioSpec> loadPhaseThreeEntries() {
        List<TreeRerootingDpScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_043",
            "diameter_dp_productiontrace",
            "O_N_LOG_N_TREEREROOTINGDP",
            "RealTimeAds_TreeRerootingDp",
            133,
            4,
            2.05,
            89.8,
            "TreeRerootingDpProductionTrace_diameter_dp_Probe_043"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_044",
            "independent_set_baseline",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "DistributedKV_TreeRerootingDp",
            175,
            5,
            2.2,
            83.9,
            "TreeRerootingDpBaseline_independent_set_Probe_044"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_045",
            "centroid_cost_streamingload",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "CloudInfra_TreeRerootingDp",
            245,
            1,
            1.0,
            75.2,
            "TreeRerootingDpStreamingLoad_centroid_cost_Probe_045"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_046",
            "subtree_merge_scaleout",
            "O_1_CONST_TREEREROOTINGDP",
            "HyperScaleDB_TreeRerootingDp",
            75,
            2,
            1.15,
            93.8,
            "TreeRerootingDpScaleOut_subtree_merge_Probe_046"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_047",
            "house_robber_tree_latencybudget",
            "O_LOG_N_TREEREROOTINGDP",
            "DevProductivity_TreeRerootingDp",
            93,
            3,
            1.3,
            90.8,
            "TreeRerootingDpLatencyBudget_house_robber_tree_Probe_047"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_048",
            "diameter_dp_memoryceiling",
            "O_N_LINEAR_TREEREROOTINGDP",
            "RealTimeAds_TreeRerootingDp",
            125,
            4,
            1.45,
            86.1,
            "TreeRerootingDpMemoryCeiling_diameter_dp_Probe_048"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_049",
            "independent_set_regressioncheck",
            "O_N_LOG_N_TREEREROOTINGDP",
            "DistributedKV_TreeRerootingDp",
            163,
            5,
            1.6,
            91.2,
            "TreeRerootingDpRegressionCheck_independent_set_Probe_049"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_050",
            "centroid_cost_zerodowntime",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "CloudInfra_TreeRerootingDp",
            205,
            1,
            1.75,
            85.3,
            "TreeRerootingDpZeroDowntime_centroid_cost_Probe_050"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_051",
            "subtree_merge_staffreview",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "HyperScaleDB_TreeRerootingDp",
            190,
            2,
            1.9,
            76.6,
            "TreeRerootingDpStaffReview_subtree_merge_Probe_051"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_052",
            "house_robber_tree_edgeboundary",
            "O_1_CONST_TREEREROOTINGDP",
            "DevProductivity_TreeRerootingDp",
            20,
            3,
            2.05,
            95.2,
            "TreeRerootingDpEdgeBoundary_house_robber_tree_Probe_052"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_053",
            "diameter_dp_faultrecovery",
            "O_LOG_N_TREEREROOTINGDP",
            "RealTimeAds_TreeRerootingDp",
            38,
            4,
            2.2,
            92.2,
            "TreeRerootingDpFaultRecovery_diameter_dp_Probe_053"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_054",
            "independent_set_shardrebalance",
            "O_N_LINEAR_TREEREROOTINGDP",
            "DistributedKV_TreeRerootingDp",
            70,
            5,
            1.0,
            87.5,
            "TreeRerootingDpShardRebalance_independent_set_Probe_054"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_055",
            "centroid_cost_lockcontention",
            "O_N_LOG_N_TREEREROOTINGDP",
            "CloudInfra_TreeRerootingDp",
            108,
            1,
            1.15,
            82.8,
            "TreeRerootingDpLockContention_centroid_cost_Probe_055"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_056",
            "subtree_merge_invariantaudit",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "HyperScaleDB_TreeRerootingDp",
            150,
            2,
            1.3,
            86.7,
            "TreeRerootingDpInvariantAudit_subtree_merge_Probe_056"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_057",
            "house_robber_tree_failoverdrill",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "DevProductivity_TreeRerootingDp",
            220,
            3,
            1.45,
            78.0,
            "TreeRerootingDpFailoverDrill_house_robber_tree_Probe_057"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_058",
            "diameter_dp_productiontrace",
            "O_1_CONST_TREEREROOTINGDP",
            "RealTimeAds_TreeRerootingDp",
            50,
            4,
            1.6,
            96.0,
            "TreeRerootingDpProductionTrace_diameter_dp_Probe_058"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_059",
            "independent_set_baseline",
            "O_LOG_N_TREEREROOTINGDP",
            "DistributedKV_TreeRerootingDp",
            68,
            5,
            1.75,
            93.6,
            "TreeRerootingDpBaseline_independent_set_Probe_059"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_060",
            "centroid_cost_streamingload",
            "O_N_LINEAR_TREEREROOTINGDP",
            "CloudInfra_TreeRerootingDp",
            100,
            1,
            1.9,
            88.9,
            "TreeRerootingDpStreamingLoad_centroid_cost_Probe_060"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_061",
            "subtree_merge_scaleout",
            "O_N_LOG_N_TREEREROOTINGDP",
            "HyperScaleDB_TreeRerootingDp",
            138,
            2,
            2.05,
            84.2,
            "TreeRerootingDpScaleOut_subtree_merge_Probe_061"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_062",
            "house_robber_tree_latencybudget",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "DevProductivity_TreeRerootingDp",
            180,
            3,
            2.2,
            78.3,
            "TreeRerootingDpLatencyBudget_house_robber_tree_Probe_062"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_063",
            "diameter_dp_memoryceiling",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "RealTimeAds_TreeRerootingDp",
            250,
            4,
            1.0,
            79.4,
            "TreeRerootingDpMemoryCeiling_diameter_dp_Probe_063"
        ));
        return batch;
    }

    private static List<TreeRerootingDpScenarioSpec> loadPhaseFourEntries() {
        List<TreeRerootingDpScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_064",
            "independent_set_scaleout",
            "O_LOG_N_TREEREROOTINGDP",
            "AutonomousML_TreeRerootingDp",
            93,
            5,
            1.15,
            96.0,
            "TreeRerootingDpScaleOut_independent_set_Probe_064"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_065",
            "centroid_cost_latencybudget",
            "O_N_LINEAR_TREEREROOTINGDP",
            "StreamIngest_TreeRerootingDp",
            125,
            1,
            1.3,
            91.7,
            "TreeRerootingDpLatencyBudget_centroid_cost_Probe_065"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_066",
            "subtree_merge_memoryceiling",
            "O_N_LOG_N_TREEREROOTINGDP",
            "FinTechLedger_TreeRerootingDp",
            163,
            2,
            1.45,
            87.0,
            "TreeRerootingDpMemoryCeiling_subtree_merge_Probe_066"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_067",
            "house_robber_tree_regressioncheck",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "EdgeSecurity_TreeRerootingDp",
            205,
            3,
            1.6,
            81.1,
            "TreeRerootingDpRegressionCheck_house_robber_tree_Probe_067"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_068",
            "diameter_dp_zerodowntime",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "CorePlatform_TreeRerootingDp",
            190,
            4,
            1.75,
            72.4,
            "TreeRerootingDpZeroDowntime_diameter_dp_Probe_068"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_069",
            "independent_set_staffreview",
            "O_1_CONST_TREEREROOTINGDP",
            "AutonomousML_TreeRerootingDp",
            20,
            5,
            1.9,
            91.0,
            "TreeRerootingDpStaffReview_independent_set_Probe_069"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_070",
            "centroid_cost_edgeboundary",
            "O_LOG_N_TREEREROOTINGDP",
            "StreamIngest_TreeRerootingDp",
            38,
            1,
            2.05,
            96.0,
            "TreeRerootingDpEdgeBoundary_centroid_cost_Probe_070"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_071",
            "subtree_merge_faultrecovery",
            "O_N_LINEAR_TREEREROOTINGDP",
            "FinTechLedger_TreeRerootingDp",
            70,
            2,
            2.2,
            93.1,
            "TreeRerootingDpFaultRecovery_subtree_merge_Probe_071"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_072",
            "house_robber_tree_shardrebalance",
            "O_N_LOG_N_TREEREROOTINGDP",
            "EdgeSecurity_TreeRerootingDp",
            108,
            3,
            1.0,
            88.4,
            "TreeRerootingDpShardRebalance_house_robber_tree_Probe_072"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_073",
            "diameter_dp_lockcontention",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "CorePlatform_TreeRerootingDp",
            150,
            4,
            1.15,
            82.5,
            "TreeRerootingDpLockContention_diameter_dp_Probe_073"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_074",
            "independent_set_invariantaudit",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "AutonomousML_TreeRerootingDp",
            220,
            5,
            1.3,
            73.8,
            "TreeRerootingDpInvariantAudit_independent_set_Probe_074"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_075",
            "centroid_cost_failoverdrill",
            "O_1_CONST_TREEREROOTINGDP",
            "StreamIngest_TreeRerootingDp",
            50,
            1,
            1.45,
            92.4,
            "TreeRerootingDpFailoverDrill_centroid_cost_Probe_075"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_076",
            "subtree_merge_productiontrace",
            "O_LOG_N_TREEREROOTINGDP",
            "FinTechLedger_TreeRerootingDp",
            68,
            2,
            1.6,
            89.4,
            "TreeRerootingDpProductionTrace_subtree_merge_Probe_076"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_077",
            "house_robber_tree_baseline",
            "O_N_LINEAR_TREEREROOTINGDP",
            "EdgeSecurity_TreeRerootingDp",
            100,
            3,
            1.75,
            94.5,
            "TreeRerootingDpBaseline_house_robber_tree_Probe_077"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_078",
            "diameter_dp_streamingload",
            "O_N_LOG_N_TREEREROOTINGDP",
            "CorePlatform_TreeRerootingDp",
            138,
            4,
            1.9,
            89.8,
            "TreeRerootingDpStreamingLoad_diameter_dp_Probe_078"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_079",
            "independent_set_scaleout",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "AutonomousML_TreeRerootingDp",
            180,
            5,
            2.05,
            83.9,
            "TreeRerootingDpScaleOut_independent_set_Probe_079"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_080",
            "centroid_cost_latencybudget",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "StreamIngest_TreeRerootingDp",
            250,
            1,
            2.2,
            75.2,
            "TreeRerootingDpLatencyBudget_centroid_cost_Probe_080"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_081",
            "subtree_merge_memoryceiling",
            "O_1_CONST_TREEREROOTINGDP",
            "FinTechLedger_TreeRerootingDp",
            80,
            2,
            1.0,
            93.8,
            "TreeRerootingDpMemoryCeiling_subtree_merge_Probe_081"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_082",
            "house_robber_tree_regressioncheck",
            "O_LOG_N_TREEREROOTINGDP",
            "EdgeSecurity_TreeRerootingDp",
            98,
            3,
            1.15,
            90.8,
            "TreeRerootingDpRegressionCheck_house_robber_tree_Probe_082"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_083",
            "diameter_dp_zerodowntime",
            "O_N_LINEAR_TREEREROOTINGDP",
            "CorePlatform_TreeRerootingDp",
            130,
            4,
            1.3,
            86.1,
            "TreeRerootingDpZeroDowntime_diameter_dp_Probe_083"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_084",
            "independent_set_staffreview",
            "O_N_LOG_N_TREEREROOTINGDP",
            "AutonomousML_TreeRerootingDp",
            168,
            5,
            1.45,
            91.2,
            "TreeRerootingDpStaffReview_independent_set_Probe_084"
        ));
        return batch;
    }

    private static List<TreeRerootingDpScenarioSpec> loadPhaseFiveEntries() {
        List<TreeRerootingDpScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_085",
            "centroid_cost_regressioncheck",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "HyperScaleDB_TreeRerootingDp",
            190,
            1,
            1.6,
            78.0,
            "TreeRerootingDpRegressionCheck_centroid_cost_Probe_085"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_086",
            "subtree_merge_zerodowntime",
            "O_1_CONST_TREEREROOTINGDP",
            "DevProductivity_TreeRerootingDp",
            20,
            2,
            1.75,
            96.0,
            "TreeRerootingDpZeroDowntime_subtree_merge_Probe_086"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_087",
            "house_robber_tree_staffreview",
            "O_LOG_N_TREEREROOTINGDP",
            "RealTimeAds_TreeRerootingDp",
            38,
            3,
            1.9,
            93.6,
            "TreeRerootingDpStaffReview_house_robber_tree_Probe_087"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_088",
            "diameter_dp_edgeboundary",
            "O_N_LINEAR_TREEREROOTINGDP",
            "DistributedKV_TreeRerootingDp",
            70,
            4,
            2.05,
            88.9,
            "TreeRerootingDpEdgeBoundary_diameter_dp_Probe_088"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_089",
            "independent_set_faultrecovery",
            "O_N_LOG_N_TREEREROOTINGDP",
            "CloudInfra_TreeRerootingDp",
            108,
            5,
            2.2,
            84.2,
            "TreeRerootingDpFaultRecovery_independent_set_Probe_089"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_090",
            "centroid_cost_shardrebalance",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "HyperScaleDB_TreeRerootingDp",
            150,
            1,
            1.0,
            78.3,
            "TreeRerootingDpShardRebalance_centroid_cost_Probe_090"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_091",
            "subtree_merge_lockcontention",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "DevProductivity_TreeRerootingDp",
            220,
            2,
            1.15,
            79.4,
            "TreeRerootingDpLockContention_subtree_merge_Probe_091"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_092",
            "house_robber_tree_invariantaudit",
            "O_1_CONST_TREEREROOTINGDP",
            "RealTimeAds_TreeRerootingDp",
            50,
            3,
            1.3,
            96.0,
            "TreeRerootingDpInvariantAudit_house_robber_tree_Probe_092"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_093",
            "diameter_dp_failoverdrill",
            "O_LOG_N_TREEREROOTINGDP",
            "DistributedKV_TreeRerootingDp",
            68,
            4,
            1.45,
            95.0,
            "TreeRerootingDpFailoverDrill_diameter_dp_Probe_093"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_094",
            "independent_set_productiontrace",
            "O_N_LINEAR_TREEREROOTINGDP",
            "CloudInfra_TreeRerootingDp",
            100,
            5,
            1.6,
            90.3,
            "TreeRerootingDpProductionTrace_independent_set_Probe_094"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_095",
            "centroid_cost_baseline",
            "O_N_LOG_N_TREEREROOTINGDP",
            "HyperScaleDB_TreeRerootingDp",
            138,
            1,
            1.75,
            85.6,
            "TreeRerootingDpBaseline_centroid_cost_Probe_095"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_096",
            "subtree_merge_streamingload",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "DevProductivity_TreeRerootingDp",
            180,
            2,
            1.9,
            79.7,
            "TreeRerootingDpStreamingLoad_subtree_merge_Probe_096"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_097",
            "house_robber_tree_scaleout",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "RealTimeAds_TreeRerootingDp",
            250,
            3,
            2.05,
            71.0,
            "TreeRerootingDpScaleOut_house_robber_tree_Probe_097"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_098",
            "diameter_dp_latencybudget",
            "O_1_CONST_TREEREROOTINGDP",
            "DistributedKV_TreeRerootingDp",
            80,
            4,
            2.2,
            96.0,
            "TreeRerootingDpLatencyBudget_diameter_dp_Probe_098"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_099",
            "independent_set_memoryceiling",
            "O_LOG_N_TREEREROOTINGDP",
            "CloudInfra_TreeRerootingDp",
            98,
            5,
            1.0,
            96.0,
            "TreeRerootingDpMemoryCeiling_independent_set_Probe_099"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_100",
            "centroid_cost_regressioncheck",
            "O_N_LINEAR_TREEREROOTINGDP",
            "HyperScaleDB_TreeRerootingDp",
            130,
            1,
            1.15,
            91.7,
            "TreeRerootingDpRegressionCheck_centroid_cost_Probe_100"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_subtree_merge_101",
            "subtree_merge_zerodowntime",
            "O_N_LOG_N_TREEREROOTINGDP",
            "DevProductivity_TreeRerootingDp",
            168,
            2,
            1.3,
            87.0,
            "TreeRerootingDpZeroDowntime_subtree_merge_Probe_101"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_house_robber_tree_102",
            "house_robber_tree_staffreview",
            "O_N_SQRT_N_TREEREROOTINGDP",
            "RealTimeAds_TreeRerootingDp",
            125,
            3,
            1.45,
            81.1,
            "TreeRerootingDpStaffReview_house_robber_tree_Probe_102"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_diameter_dp_103",
            "diameter_dp_edgeboundary",
            "O_N_2_QUAD_TREEREROOTINGDP",
            "DistributedKV_TreeRerootingDp",
            195,
            4,
            1.6,
            72.4,
            "TreeRerootingDpEdgeBoundary_diameter_dp_Probe_103"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_independent_set_104",
            "independent_set_faultrecovery",
            "O_1_CONST_TREEREROOTINGDP",
            "CloudInfra_TreeRerootingDp",
            25,
            5,
            1.75,
            91.0,
            "TreeRerootingDpFaultRecovery_independent_set_Probe_104"
        ));
        batch.add(new TreeRerootingDpScenarioSpec(
            "tree_rerooting_dp_centroid_cost_105",
            "centroid_cost_shardrebalance",
            "O_LOG_N_TREEREROOTINGDP",
            "HyperScaleDB_TreeRerootingDp",
            43,
            1,
            1.9,
            96.0,
            "TreeRerootingDpShardRebalance_centroid_cost_Probe_105"
        ));
        return batch;
    }

    public double computeTreeRerootingDpSubtreeMergeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TreeRerootingDp.subtree_merge");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTreeRerootingDpHouseRobberTreeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TreeRerootingDp.house_robber_tree");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTreeRerootingDpDiameterDpMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TreeRerootingDp.diameter_dp");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTreeRerootingDpIndependentSetMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TreeRerootingDp.independent_set");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTreeRerootingDpCentroidCostMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TreeRerootingDp.centroid_cost");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
