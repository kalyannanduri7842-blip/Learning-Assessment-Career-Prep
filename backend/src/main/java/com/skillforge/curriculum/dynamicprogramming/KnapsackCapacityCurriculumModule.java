package com.skillforge.curriculum.dynamicprogramming;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class KnapsackCapacityCurriculumModule {

    public record KnapsackCapacityScenarioSpec(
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

    public record KnapsackCapacityEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<KnapsackCapacityScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, KnapsackCapacityScenarioSpec> registryIndex = new LinkedHashMap<>();

    public KnapsackCapacityCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<KnapsackCapacityScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public KnapsackCapacityEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<KnapsackCapacityScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new KnapsackCapacityEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<KnapsackCapacityScenarioSpec> loadPhaseOneEntries() {
        List<KnapsackCapacityScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_001",
            "capacity_dp_edgeboundary",
            "O_LOG_N_KNAPSACKCAPACITY",
            "CloudInfra_KnapsackCapacity",
            33,
            2,
            1.15,
            96.0,
            "KnapsackCapacityEdgeBoundary_capacity_dp_Probe_001"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_002",
            "weight_bound_faultrecovery",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "HyperScaleDB_KnapsackCapacity",
            65,
            3,
            1.3,
            91.7,
            "KnapsackCapacityFaultRecovery_weight_bound_Probe_002"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_003",
            "value_maximize_shardrebalance",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "DevProductivity_KnapsackCapacity",
            103,
            4,
            1.45,
            87.0,
            "KnapsackCapacityShardRebalance_value_maximize_Probe_003"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_004",
            "unbounded_coin_lockcontention",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "RealTimeAds_KnapsackCapacity",
            145,
            5,
            1.6,
            81.1,
            "KnapsackCapacityLockContention_unbounded_coin_Probe_004"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_005",
            "subset_partition_invariantaudit",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "DistributedKV_KnapsackCapacity",
            215,
            1,
            1.75,
            72.4,
            "KnapsackCapacityInvariantAudit_subset_partition_Probe_005"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_006",
            "capacity_dp_failoverdrill",
            "O_1_CONST_KNAPSACKCAPACITY",
            "CloudInfra_KnapsackCapacity",
            45,
            2,
            1.9,
            91.0,
            "KnapsackCapacityFailoverDrill_capacity_dp_Probe_006"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_007",
            "weight_bound_productiontrace",
            "O_LOG_N_KNAPSACKCAPACITY",
            "HyperScaleDB_KnapsackCapacity",
            63,
            3,
            2.05,
            96.0,
            "KnapsackCapacityProductionTrace_weight_bound_Probe_007"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_008",
            "value_maximize_baseline",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "DevProductivity_KnapsackCapacity",
            95,
            4,
            2.2,
            93.1,
            "KnapsackCapacityBaseline_value_maximize_Probe_008"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_009",
            "unbounded_coin_streamingload",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "RealTimeAds_KnapsackCapacity",
            133,
            5,
            1.0,
            88.4,
            "KnapsackCapacityStreamingLoad_unbounded_coin_Probe_009"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_010",
            "subset_partition_scaleout",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "DistributedKV_KnapsackCapacity",
            175,
            1,
            1.15,
            82.5,
            "KnapsackCapacityScaleOut_subset_partition_Probe_010"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_011",
            "capacity_dp_latencybudget",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "CloudInfra_KnapsackCapacity",
            245,
            2,
            1.3,
            73.8,
            "KnapsackCapacityLatencyBudget_capacity_dp_Probe_011"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_012",
            "weight_bound_memoryceiling",
            "O_1_CONST_KNAPSACKCAPACITY",
            "HyperScaleDB_KnapsackCapacity",
            75,
            3,
            1.45,
            92.4,
            "KnapsackCapacityMemoryCeiling_weight_bound_Probe_012"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_013",
            "value_maximize_regressioncheck",
            "O_LOG_N_KNAPSACKCAPACITY",
            "DevProductivity_KnapsackCapacity",
            93,
            4,
            1.6,
            89.4,
            "KnapsackCapacityRegressionCheck_value_maximize_Probe_013"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_014",
            "unbounded_coin_zerodowntime",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "RealTimeAds_KnapsackCapacity",
            125,
            5,
            1.75,
            94.5,
            "KnapsackCapacityZeroDowntime_unbounded_coin_Probe_014"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_015",
            "subset_partition_staffreview",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "DistributedKV_KnapsackCapacity",
            163,
            1,
            1.9,
            89.8,
            "KnapsackCapacityStaffReview_subset_partition_Probe_015"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_016",
            "capacity_dp_edgeboundary",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "CloudInfra_KnapsackCapacity",
            205,
            2,
            2.05,
            83.9,
            "KnapsackCapacityEdgeBoundary_capacity_dp_Probe_016"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_017",
            "weight_bound_faultrecovery",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "HyperScaleDB_KnapsackCapacity",
            190,
            3,
            2.2,
            75.2,
            "KnapsackCapacityFaultRecovery_weight_bound_Probe_017"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_018",
            "value_maximize_shardrebalance",
            "O_1_CONST_KNAPSACKCAPACITY",
            "DevProductivity_KnapsackCapacity",
            20,
            4,
            1.0,
            93.8,
            "KnapsackCapacityShardRebalance_value_maximize_Probe_018"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_019",
            "unbounded_coin_lockcontention",
            "O_LOG_N_KNAPSACKCAPACITY",
            "RealTimeAds_KnapsackCapacity",
            38,
            5,
            1.15,
            90.8,
            "KnapsackCapacityLockContention_unbounded_coin_Probe_019"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_020",
            "subset_partition_invariantaudit",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "DistributedKV_KnapsackCapacity",
            70,
            1,
            1.3,
            86.1,
            "KnapsackCapacityInvariantAudit_subset_partition_Probe_020"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_021",
            "capacity_dp_failoverdrill",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "CloudInfra_KnapsackCapacity",
            108,
            2,
            1.45,
            91.2,
            "KnapsackCapacityFailoverDrill_capacity_dp_Probe_021"
        ));
        return batch;
    }

    private static List<KnapsackCapacityScenarioSpec> loadPhaseTwoEntries() {
        List<KnapsackCapacityScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_022",
            "weight_bound_lockcontention",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "FinTechLedger_KnapsackCapacity",
            215,
            3,
            1.6,
            78.0,
            "KnapsackCapacityLockContention_weight_bound_Probe_022"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_023",
            "value_maximize_invariantaudit",
            "O_1_CONST_KNAPSACKCAPACITY",
            "EdgeSecurity_KnapsackCapacity",
            45,
            4,
            1.75,
            96.0,
            "KnapsackCapacityInvariantAudit_value_maximize_Probe_023"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_024",
            "unbounded_coin_failoverdrill",
            "O_LOG_N_KNAPSACKCAPACITY",
            "CorePlatform_KnapsackCapacity",
            63,
            5,
            1.9,
            93.6,
            "KnapsackCapacityFailoverDrill_unbounded_coin_Probe_024"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_025",
            "subset_partition_productiontrace",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "AutonomousML_KnapsackCapacity",
            95,
            1,
            2.05,
            88.9,
            "KnapsackCapacityProductionTrace_subset_partition_Probe_025"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_026",
            "capacity_dp_baseline",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "StreamIngest_KnapsackCapacity",
            133,
            2,
            2.2,
            84.2,
            "KnapsackCapacityBaseline_capacity_dp_Probe_026"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_027",
            "weight_bound_streamingload",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "FinTechLedger_KnapsackCapacity",
            175,
            3,
            1.0,
            78.3,
            "KnapsackCapacityStreamingLoad_weight_bound_Probe_027"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_028",
            "value_maximize_scaleout",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "EdgeSecurity_KnapsackCapacity",
            245,
            4,
            1.15,
            79.4,
            "KnapsackCapacityScaleOut_value_maximize_Probe_028"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_029",
            "unbounded_coin_latencybudget",
            "O_1_CONST_KNAPSACKCAPACITY",
            "CorePlatform_KnapsackCapacity",
            75,
            5,
            1.3,
            96.0,
            "KnapsackCapacityLatencyBudget_unbounded_coin_Probe_029"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_030",
            "subset_partition_memoryceiling",
            "O_LOG_N_KNAPSACKCAPACITY",
            "AutonomousML_KnapsackCapacity",
            93,
            1,
            1.45,
            95.0,
            "KnapsackCapacityMemoryCeiling_subset_partition_Probe_030"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_031",
            "capacity_dp_regressioncheck",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "StreamIngest_KnapsackCapacity",
            125,
            2,
            1.6,
            90.3,
            "KnapsackCapacityRegressionCheck_capacity_dp_Probe_031"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_032",
            "weight_bound_zerodowntime",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "FinTechLedger_KnapsackCapacity",
            163,
            3,
            1.75,
            85.6,
            "KnapsackCapacityZeroDowntime_weight_bound_Probe_032"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_033",
            "value_maximize_staffreview",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "EdgeSecurity_KnapsackCapacity",
            205,
            4,
            1.9,
            79.7,
            "KnapsackCapacityStaffReview_value_maximize_Probe_033"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_034",
            "unbounded_coin_edgeboundary",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "CorePlatform_KnapsackCapacity",
            190,
            5,
            2.05,
            71.0,
            "KnapsackCapacityEdgeBoundary_unbounded_coin_Probe_034"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_035",
            "subset_partition_faultrecovery",
            "O_1_CONST_KNAPSACKCAPACITY",
            "AutonomousML_KnapsackCapacity",
            20,
            1,
            2.2,
            96.0,
            "KnapsackCapacityFaultRecovery_subset_partition_Probe_035"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_036",
            "capacity_dp_shardrebalance",
            "O_LOG_N_KNAPSACKCAPACITY",
            "StreamIngest_KnapsackCapacity",
            38,
            2,
            1.0,
            96.0,
            "KnapsackCapacityShardRebalance_capacity_dp_Probe_036"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_037",
            "weight_bound_lockcontention",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "FinTechLedger_KnapsackCapacity",
            70,
            3,
            1.15,
            91.7,
            "KnapsackCapacityLockContention_weight_bound_Probe_037"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_038",
            "value_maximize_invariantaudit",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "EdgeSecurity_KnapsackCapacity",
            108,
            4,
            1.3,
            87.0,
            "KnapsackCapacityInvariantAudit_value_maximize_Probe_038"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_039",
            "unbounded_coin_failoverdrill",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "CorePlatform_KnapsackCapacity",
            150,
            5,
            1.45,
            81.1,
            "KnapsackCapacityFailoverDrill_unbounded_coin_Probe_039"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_040",
            "subset_partition_productiontrace",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "AutonomousML_KnapsackCapacity",
            220,
            1,
            1.6,
            72.4,
            "KnapsackCapacityProductionTrace_subset_partition_Probe_040"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_041",
            "capacity_dp_baseline",
            "O_1_CONST_KNAPSACKCAPACITY",
            "StreamIngest_KnapsackCapacity",
            50,
            2,
            1.75,
            91.0,
            "KnapsackCapacityBaseline_capacity_dp_Probe_041"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_042",
            "weight_bound_streamingload",
            "O_LOG_N_KNAPSACKCAPACITY",
            "FinTechLedger_KnapsackCapacity",
            68,
            3,
            1.9,
            96.0,
            "KnapsackCapacityStreamingLoad_weight_bound_Probe_042"
        ));
        return batch;
    }

    private static List<KnapsackCapacityScenarioSpec> loadPhaseThreeEntries() {
        List<KnapsackCapacityScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_043",
            "value_maximize_productiontrace",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "RealTimeAds_KnapsackCapacity",
            133,
            4,
            2.05,
            89.8,
            "KnapsackCapacityProductionTrace_value_maximize_Probe_043"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_044",
            "unbounded_coin_baseline",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "DistributedKV_KnapsackCapacity",
            175,
            5,
            2.2,
            83.9,
            "KnapsackCapacityBaseline_unbounded_coin_Probe_044"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_045",
            "subset_partition_streamingload",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "CloudInfra_KnapsackCapacity",
            245,
            1,
            1.0,
            75.2,
            "KnapsackCapacityStreamingLoad_subset_partition_Probe_045"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_046",
            "capacity_dp_scaleout",
            "O_1_CONST_KNAPSACKCAPACITY",
            "HyperScaleDB_KnapsackCapacity",
            75,
            2,
            1.15,
            93.8,
            "KnapsackCapacityScaleOut_capacity_dp_Probe_046"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_047",
            "weight_bound_latencybudget",
            "O_LOG_N_KNAPSACKCAPACITY",
            "DevProductivity_KnapsackCapacity",
            93,
            3,
            1.3,
            90.8,
            "KnapsackCapacityLatencyBudget_weight_bound_Probe_047"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_048",
            "value_maximize_memoryceiling",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "RealTimeAds_KnapsackCapacity",
            125,
            4,
            1.45,
            86.1,
            "KnapsackCapacityMemoryCeiling_value_maximize_Probe_048"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_049",
            "unbounded_coin_regressioncheck",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "DistributedKV_KnapsackCapacity",
            163,
            5,
            1.6,
            91.2,
            "KnapsackCapacityRegressionCheck_unbounded_coin_Probe_049"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_050",
            "subset_partition_zerodowntime",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "CloudInfra_KnapsackCapacity",
            205,
            1,
            1.75,
            85.3,
            "KnapsackCapacityZeroDowntime_subset_partition_Probe_050"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_051",
            "capacity_dp_staffreview",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "HyperScaleDB_KnapsackCapacity",
            190,
            2,
            1.9,
            76.6,
            "KnapsackCapacityStaffReview_capacity_dp_Probe_051"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_052",
            "weight_bound_edgeboundary",
            "O_1_CONST_KNAPSACKCAPACITY",
            "DevProductivity_KnapsackCapacity",
            20,
            3,
            2.05,
            95.2,
            "KnapsackCapacityEdgeBoundary_weight_bound_Probe_052"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_053",
            "value_maximize_faultrecovery",
            "O_LOG_N_KNAPSACKCAPACITY",
            "RealTimeAds_KnapsackCapacity",
            38,
            4,
            2.2,
            92.2,
            "KnapsackCapacityFaultRecovery_value_maximize_Probe_053"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_054",
            "unbounded_coin_shardrebalance",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "DistributedKV_KnapsackCapacity",
            70,
            5,
            1.0,
            87.5,
            "KnapsackCapacityShardRebalance_unbounded_coin_Probe_054"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_055",
            "subset_partition_lockcontention",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "CloudInfra_KnapsackCapacity",
            108,
            1,
            1.15,
            82.8,
            "KnapsackCapacityLockContention_subset_partition_Probe_055"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_056",
            "capacity_dp_invariantaudit",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "HyperScaleDB_KnapsackCapacity",
            150,
            2,
            1.3,
            86.7,
            "KnapsackCapacityInvariantAudit_capacity_dp_Probe_056"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_057",
            "weight_bound_failoverdrill",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "DevProductivity_KnapsackCapacity",
            220,
            3,
            1.45,
            78.0,
            "KnapsackCapacityFailoverDrill_weight_bound_Probe_057"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_058",
            "value_maximize_productiontrace",
            "O_1_CONST_KNAPSACKCAPACITY",
            "RealTimeAds_KnapsackCapacity",
            50,
            4,
            1.6,
            96.0,
            "KnapsackCapacityProductionTrace_value_maximize_Probe_058"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_059",
            "unbounded_coin_baseline",
            "O_LOG_N_KNAPSACKCAPACITY",
            "DistributedKV_KnapsackCapacity",
            68,
            5,
            1.75,
            93.6,
            "KnapsackCapacityBaseline_unbounded_coin_Probe_059"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_060",
            "subset_partition_streamingload",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "CloudInfra_KnapsackCapacity",
            100,
            1,
            1.9,
            88.9,
            "KnapsackCapacityStreamingLoad_subset_partition_Probe_060"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_061",
            "capacity_dp_scaleout",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "HyperScaleDB_KnapsackCapacity",
            138,
            2,
            2.05,
            84.2,
            "KnapsackCapacityScaleOut_capacity_dp_Probe_061"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_062",
            "weight_bound_latencybudget",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "DevProductivity_KnapsackCapacity",
            180,
            3,
            2.2,
            78.3,
            "KnapsackCapacityLatencyBudget_weight_bound_Probe_062"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_063",
            "value_maximize_memoryceiling",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "RealTimeAds_KnapsackCapacity",
            250,
            4,
            1.0,
            79.4,
            "KnapsackCapacityMemoryCeiling_value_maximize_Probe_063"
        ));
        return batch;
    }

    private static List<KnapsackCapacityScenarioSpec> loadPhaseFourEntries() {
        List<KnapsackCapacityScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_064",
            "unbounded_coin_scaleout",
            "O_LOG_N_KNAPSACKCAPACITY",
            "AutonomousML_KnapsackCapacity",
            93,
            5,
            1.15,
            96.0,
            "KnapsackCapacityScaleOut_unbounded_coin_Probe_064"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_065",
            "subset_partition_latencybudget",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "StreamIngest_KnapsackCapacity",
            125,
            1,
            1.3,
            91.7,
            "KnapsackCapacityLatencyBudget_subset_partition_Probe_065"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_066",
            "capacity_dp_memoryceiling",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "FinTechLedger_KnapsackCapacity",
            163,
            2,
            1.45,
            87.0,
            "KnapsackCapacityMemoryCeiling_capacity_dp_Probe_066"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_067",
            "weight_bound_regressioncheck",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "EdgeSecurity_KnapsackCapacity",
            205,
            3,
            1.6,
            81.1,
            "KnapsackCapacityRegressionCheck_weight_bound_Probe_067"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_068",
            "value_maximize_zerodowntime",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "CorePlatform_KnapsackCapacity",
            190,
            4,
            1.75,
            72.4,
            "KnapsackCapacityZeroDowntime_value_maximize_Probe_068"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_069",
            "unbounded_coin_staffreview",
            "O_1_CONST_KNAPSACKCAPACITY",
            "AutonomousML_KnapsackCapacity",
            20,
            5,
            1.9,
            91.0,
            "KnapsackCapacityStaffReview_unbounded_coin_Probe_069"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_070",
            "subset_partition_edgeboundary",
            "O_LOG_N_KNAPSACKCAPACITY",
            "StreamIngest_KnapsackCapacity",
            38,
            1,
            2.05,
            96.0,
            "KnapsackCapacityEdgeBoundary_subset_partition_Probe_070"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_071",
            "capacity_dp_faultrecovery",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "FinTechLedger_KnapsackCapacity",
            70,
            2,
            2.2,
            93.1,
            "KnapsackCapacityFaultRecovery_capacity_dp_Probe_071"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_072",
            "weight_bound_shardrebalance",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "EdgeSecurity_KnapsackCapacity",
            108,
            3,
            1.0,
            88.4,
            "KnapsackCapacityShardRebalance_weight_bound_Probe_072"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_073",
            "value_maximize_lockcontention",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "CorePlatform_KnapsackCapacity",
            150,
            4,
            1.15,
            82.5,
            "KnapsackCapacityLockContention_value_maximize_Probe_073"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_074",
            "unbounded_coin_invariantaudit",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "AutonomousML_KnapsackCapacity",
            220,
            5,
            1.3,
            73.8,
            "KnapsackCapacityInvariantAudit_unbounded_coin_Probe_074"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_075",
            "subset_partition_failoverdrill",
            "O_1_CONST_KNAPSACKCAPACITY",
            "StreamIngest_KnapsackCapacity",
            50,
            1,
            1.45,
            92.4,
            "KnapsackCapacityFailoverDrill_subset_partition_Probe_075"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_076",
            "capacity_dp_productiontrace",
            "O_LOG_N_KNAPSACKCAPACITY",
            "FinTechLedger_KnapsackCapacity",
            68,
            2,
            1.6,
            89.4,
            "KnapsackCapacityProductionTrace_capacity_dp_Probe_076"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_077",
            "weight_bound_baseline",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "EdgeSecurity_KnapsackCapacity",
            100,
            3,
            1.75,
            94.5,
            "KnapsackCapacityBaseline_weight_bound_Probe_077"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_078",
            "value_maximize_streamingload",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "CorePlatform_KnapsackCapacity",
            138,
            4,
            1.9,
            89.8,
            "KnapsackCapacityStreamingLoad_value_maximize_Probe_078"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_079",
            "unbounded_coin_scaleout",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "AutonomousML_KnapsackCapacity",
            180,
            5,
            2.05,
            83.9,
            "KnapsackCapacityScaleOut_unbounded_coin_Probe_079"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_080",
            "subset_partition_latencybudget",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "StreamIngest_KnapsackCapacity",
            250,
            1,
            2.2,
            75.2,
            "KnapsackCapacityLatencyBudget_subset_partition_Probe_080"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_081",
            "capacity_dp_memoryceiling",
            "O_1_CONST_KNAPSACKCAPACITY",
            "FinTechLedger_KnapsackCapacity",
            80,
            2,
            1.0,
            93.8,
            "KnapsackCapacityMemoryCeiling_capacity_dp_Probe_081"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_082",
            "weight_bound_regressioncheck",
            "O_LOG_N_KNAPSACKCAPACITY",
            "EdgeSecurity_KnapsackCapacity",
            98,
            3,
            1.15,
            90.8,
            "KnapsackCapacityRegressionCheck_weight_bound_Probe_082"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_083",
            "value_maximize_zerodowntime",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "CorePlatform_KnapsackCapacity",
            130,
            4,
            1.3,
            86.1,
            "KnapsackCapacityZeroDowntime_value_maximize_Probe_083"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_084",
            "unbounded_coin_staffreview",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "AutonomousML_KnapsackCapacity",
            168,
            5,
            1.45,
            91.2,
            "KnapsackCapacityStaffReview_unbounded_coin_Probe_084"
        ));
        return batch;
    }

    private static List<KnapsackCapacityScenarioSpec> loadPhaseFiveEntries() {
        List<KnapsackCapacityScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_085",
            "subset_partition_regressioncheck",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "HyperScaleDB_KnapsackCapacity",
            190,
            1,
            1.6,
            78.0,
            "KnapsackCapacityRegressionCheck_subset_partition_Probe_085"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_086",
            "capacity_dp_zerodowntime",
            "O_1_CONST_KNAPSACKCAPACITY",
            "DevProductivity_KnapsackCapacity",
            20,
            2,
            1.75,
            96.0,
            "KnapsackCapacityZeroDowntime_capacity_dp_Probe_086"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_087",
            "weight_bound_staffreview",
            "O_LOG_N_KNAPSACKCAPACITY",
            "RealTimeAds_KnapsackCapacity",
            38,
            3,
            1.9,
            93.6,
            "KnapsackCapacityStaffReview_weight_bound_Probe_087"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_088",
            "value_maximize_edgeboundary",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "DistributedKV_KnapsackCapacity",
            70,
            4,
            2.05,
            88.9,
            "KnapsackCapacityEdgeBoundary_value_maximize_Probe_088"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_089",
            "unbounded_coin_faultrecovery",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "CloudInfra_KnapsackCapacity",
            108,
            5,
            2.2,
            84.2,
            "KnapsackCapacityFaultRecovery_unbounded_coin_Probe_089"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_090",
            "subset_partition_shardrebalance",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "HyperScaleDB_KnapsackCapacity",
            150,
            1,
            1.0,
            78.3,
            "KnapsackCapacityShardRebalance_subset_partition_Probe_090"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_091",
            "capacity_dp_lockcontention",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "DevProductivity_KnapsackCapacity",
            220,
            2,
            1.15,
            79.4,
            "KnapsackCapacityLockContention_capacity_dp_Probe_091"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_092",
            "weight_bound_invariantaudit",
            "O_1_CONST_KNAPSACKCAPACITY",
            "RealTimeAds_KnapsackCapacity",
            50,
            3,
            1.3,
            96.0,
            "KnapsackCapacityInvariantAudit_weight_bound_Probe_092"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_093",
            "value_maximize_failoverdrill",
            "O_LOG_N_KNAPSACKCAPACITY",
            "DistributedKV_KnapsackCapacity",
            68,
            4,
            1.45,
            95.0,
            "KnapsackCapacityFailoverDrill_value_maximize_Probe_093"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_094",
            "unbounded_coin_productiontrace",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "CloudInfra_KnapsackCapacity",
            100,
            5,
            1.6,
            90.3,
            "KnapsackCapacityProductionTrace_unbounded_coin_Probe_094"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_095",
            "subset_partition_baseline",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "HyperScaleDB_KnapsackCapacity",
            138,
            1,
            1.75,
            85.6,
            "KnapsackCapacityBaseline_subset_partition_Probe_095"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_096",
            "capacity_dp_streamingload",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "DevProductivity_KnapsackCapacity",
            180,
            2,
            1.9,
            79.7,
            "KnapsackCapacityStreamingLoad_capacity_dp_Probe_096"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_097",
            "weight_bound_scaleout",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "RealTimeAds_KnapsackCapacity",
            250,
            3,
            2.05,
            71.0,
            "KnapsackCapacityScaleOut_weight_bound_Probe_097"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_098",
            "value_maximize_latencybudget",
            "O_1_CONST_KNAPSACKCAPACITY",
            "DistributedKV_KnapsackCapacity",
            80,
            4,
            2.2,
            96.0,
            "KnapsackCapacityLatencyBudget_value_maximize_Probe_098"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_099",
            "unbounded_coin_memoryceiling",
            "O_LOG_N_KNAPSACKCAPACITY",
            "CloudInfra_KnapsackCapacity",
            98,
            5,
            1.0,
            96.0,
            "KnapsackCapacityMemoryCeiling_unbounded_coin_Probe_099"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_100",
            "subset_partition_regressioncheck",
            "O_N_LINEAR_KNAPSACKCAPACITY",
            "HyperScaleDB_KnapsackCapacity",
            130,
            1,
            1.15,
            91.7,
            "KnapsackCapacityRegressionCheck_subset_partition_Probe_100"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_capacity_dp_101",
            "capacity_dp_zerodowntime",
            "O_N_LOG_N_KNAPSACKCAPACITY",
            "DevProductivity_KnapsackCapacity",
            168,
            2,
            1.3,
            87.0,
            "KnapsackCapacityZeroDowntime_capacity_dp_Probe_101"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_weight_bound_102",
            "weight_bound_staffreview",
            "O_N_SQRT_N_KNAPSACKCAPACITY",
            "RealTimeAds_KnapsackCapacity",
            125,
            3,
            1.45,
            81.1,
            "KnapsackCapacityStaffReview_weight_bound_Probe_102"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_value_maximize_103",
            "value_maximize_edgeboundary",
            "O_N_2_QUAD_KNAPSACKCAPACITY",
            "DistributedKV_KnapsackCapacity",
            195,
            4,
            1.6,
            72.4,
            "KnapsackCapacityEdgeBoundary_value_maximize_Probe_103"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_unbounded_coin_104",
            "unbounded_coin_faultrecovery",
            "O_1_CONST_KNAPSACKCAPACITY",
            "CloudInfra_KnapsackCapacity",
            25,
            5,
            1.75,
            91.0,
            "KnapsackCapacityFaultRecovery_unbounded_coin_Probe_104"
        ));
        batch.add(new KnapsackCapacityScenarioSpec(
            "knapsack_capacity_subset_partition_105",
            "subset_partition_shardrebalance",
            "O_LOG_N_KNAPSACKCAPACITY",
            "HyperScaleDB_KnapsackCapacity",
            43,
            1,
            1.9,
            96.0,
            "KnapsackCapacityShardRebalance_subset_partition_Probe_105"
        ));
        return batch;
    }

    public double computeKnapsackCapacityCapacityDpMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KnapsackCapacity.capacity_dp");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKnapsackCapacityWeightBoundMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KnapsackCapacity.weight_bound");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKnapsackCapacityValueMaximizeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KnapsackCapacity.value_maximize");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKnapsackCapacityUnboundedCoinMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KnapsackCapacity.unbounded_coin");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKnapsackCapacitySubsetPartitionMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KnapsackCapacity.subset_partition");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
