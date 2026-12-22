package com.skillforge.curriculum.rangequeries;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class BalancedTreapSplitCurriculumModule {

    public record BalancedTreapSplitScenarioSpec(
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

    public record BalancedTreapSplitEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<BalancedTreapSplitScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, BalancedTreapSplitScenarioSpec> registryIndex = new LinkedHashMap<>();

    public BalancedTreapSplitCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<BalancedTreapSplitScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public BalancedTreapSplitEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<BalancedTreapSplitScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new BalancedTreapSplitEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<BalancedTreapSplitScenarioSpec> loadPhaseOneEntries() {
        List<BalancedTreapSplitScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_001",
            "randomized_heap_edgeboundary",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "CloudInfra_BalancedTreapSplit",
            33,
            2,
            1.15,
            96.0,
            "BalancedTreapSplitEdgeBoundary_randomized_heap_Probe_001"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_002",
            "implicit_rope_faultrecovery",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "HyperScaleDB_BalancedTreapSplit",
            65,
            3,
            1.3,
            91.7,
            "BalancedTreapSplitFaultRecovery_implicit_rope_Probe_002"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_003",
            "split_merge_op_shardrebalance",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "DevProductivity_BalancedTreapSplit",
            103,
            4,
            1.45,
            87.0,
            "BalancedTreapSplitShardRebalance_split_merge_op_Probe_003"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_004",
            "order_kth_key_lockcontention",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "RealTimeAds_BalancedTreapSplit",
            145,
            5,
            1.6,
            81.1,
            "BalancedTreapSplitLockContention_order_kth_key_Probe_004"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_005",
            "lazy_reverse_invariantaudit",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "DistributedKV_BalancedTreapSplit",
            215,
            1,
            1.75,
            72.4,
            "BalancedTreapSplitInvariantAudit_lazy_reverse_Probe_005"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_006",
            "randomized_heap_failoverdrill",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "CloudInfra_BalancedTreapSplit",
            45,
            2,
            1.9,
            91.0,
            "BalancedTreapSplitFailoverDrill_randomized_heap_Probe_006"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_007",
            "implicit_rope_productiontrace",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "HyperScaleDB_BalancedTreapSplit",
            63,
            3,
            2.05,
            96.0,
            "BalancedTreapSplitProductionTrace_implicit_rope_Probe_007"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_008",
            "split_merge_op_baseline",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "DevProductivity_BalancedTreapSplit",
            95,
            4,
            2.2,
            93.1,
            "BalancedTreapSplitBaseline_split_merge_op_Probe_008"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_009",
            "order_kth_key_streamingload",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "RealTimeAds_BalancedTreapSplit",
            133,
            5,
            1.0,
            88.4,
            "BalancedTreapSplitStreamingLoad_order_kth_key_Probe_009"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_010",
            "lazy_reverse_scaleout",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "DistributedKV_BalancedTreapSplit",
            175,
            1,
            1.15,
            82.5,
            "BalancedTreapSplitScaleOut_lazy_reverse_Probe_010"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_011",
            "randomized_heap_latencybudget",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "CloudInfra_BalancedTreapSplit",
            245,
            2,
            1.3,
            73.8,
            "BalancedTreapSplitLatencyBudget_randomized_heap_Probe_011"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_012",
            "implicit_rope_memoryceiling",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "HyperScaleDB_BalancedTreapSplit",
            75,
            3,
            1.45,
            92.4,
            "BalancedTreapSplitMemoryCeiling_implicit_rope_Probe_012"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_013",
            "split_merge_op_regressioncheck",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "DevProductivity_BalancedTreapSplit",
            93,
            4,
            1.6,
            89.4,
            "BalancedTreapSplitRegressionCheck_split_merge_op_Probe_013"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_014",
            "order_kth_key_zerodowntime",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "RealTimeAds_BalancedTreapSplit",
            125,
            5,
            1.75,
            94.5,
            "BalancedTreapSplitZeroDowntime_order_kth_key_Probe_014"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_015",
            "lazy_reverse_staffreview",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "DistributedKV_BalancedTreapSplit",
            163,
            1,
            1.9,
            89.8,
            "BalancedTreapSplitStaffReview_lazy_reverse_Probe_015"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_016",
            "randomized_heap_edgeboundary",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "CloudInfra_BalancedTreapSplit",
            205,
            2,
            2.05,
            83.9,
            "BalancedTreapSplitEdgeBoundary_randomized_heap_Probe_016"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_017",
            "implicit_rope_faultrecovery",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "HyperScaleDB_BalancedTreapSplit",
            190,
            3,
            2.2,
            75.2,
            "BalancedTreapSplitFaultRecovery_implicit_rope_Probe_017"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_018",
            "split_merge_op_shardrebalance",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "DevProductivity_BalancedTreapSplit",
            20,
            4,
            1.0,
            93.8,
            "BalancedTreapSplitShardRebalance_split_merge_op_Probe_018"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_019",
            "order_kth_key_lockcontention",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "RealTimeAds_BalancedTreapSplit",
            38,
            5,
            1.15,
            90.8,
            "BalancedTreapSplitLockContention_order_kth_key_Probe_019"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_020",
            "lazy_reverse_invariantaudit",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "DistributedKV_BalancedTreapSplit",
            70,
            1,
            1.3,
            86.1,
            "BalancedTreapSplitInvariantAudit_lazy_reverse_Probe_020"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_021",
            "randomized_heap_failoverdrill",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "CloudInfra_BalancedTreapSplit",
            108,
            2,
            1.45,
            91.2,
            "BalancedTreapSplitFailoverDrill_randomized_heap_Probe_021"
        ));
        return batch;
    }

    private static List<BalancedTreapSplitScenarioSpec> loadPhaseTwoEntries() {
        List<BalancedTreapSplitScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_022",
            "implicit_rope_lockcontention",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "FinTechLedger_BalancedTreapSplit",
            215,
            3,
            1.6,
            78.0,
            "BalancedTreapSplitLockContention_implicit_rope_Probe_022"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_023",
            "split_merge_op_invariantaudit",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "EdgeSecurity_BalancedTreapSplit",
            45,
            4,
            1.75,
            96.0,
            "BalancedTreapSplitInvariantAudit_split_merge_op_Probe_023"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_024",
            "order_kth_key_failoverdrill",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "CorePlatform_BalancedTreapSplit",
            63,
            5,
            1.9,
            93.6,
            "BalancedTreapSplitFailoverDrill_order_kth_key_Probe_024"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_025",
            "lazy_reverse_productiontrace",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "AutonomousML_BalancedTreapSplit",
            95,
            1,
            2.05,
            88.9,
            "BalancedTreapSplitProductionTrace_lazy_reverse_Probe_025"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_026",
            "randomized_heap_baseline",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "StreamIngest_BalancedTreapSplit",
            133,
            2,
            2.2,
            84.2,
            "BalancedTreapSplitBaseline_randomized_heap_Probe_026"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_027",
            "implicit_rope_streamingload",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "FinTechLedger_BalancedTreapSplit",
            175,
            3,
            1.0,
            78.3,
            "BalancedTreapSplitStreamingLoad_implicit_rope_Probe_027"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_028",
            "split_merge_op_scaleout",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "EdgeSecurity_BalancedTreapSplit",
            245,
            4,
            1.15,
            79.4,
            "BalancedTreapSplitScaleOut_split_merge_op_Probe_028"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_029",
            "order_kth_key_latencybudget",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "CorePlatform_BalancedTreapSplit",
            75,
            5,
            1.3,
            96.0,
            "BalancedTreapSplitLatencyBudget_order_kth_key_Probe_029"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_030",
            "lazy_reverse_memoryceiling",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "AutonomousML_BalancedTreapSplit",
            93,
            1,
            1.45,
            95.0,
            "BalancedTreapSplitMemoryCeiling_lazy_reverse_Probe_030"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_031",
            "randomized_heap_regressioncheck",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "StreamIngest_BalancedTreapSplit",
            125,
            2,
            1.6,
            90.3,
            "BalancedTreapSplitRegressionCheck_randomized_heap_Probe_031"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_032",
            "implicit_rope_zerodowntime",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "FinTechLedger_BalancedTreapSplit",
            163,
            3,
            1.75,
            85.6,
            "BalancedTreapSplitZeroDowntime_implicit_rope_Probe_032"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_033",
            "split_merge_op_staffreview",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "EdgeSecurity_BalancedTreapSplit",
            205,
            4,
            1.9,
            79.7,
            "BalancedTreapSplitStaffReview_split_merge_op_Probe_033"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_034",
            "order_kth_key_edgeboundary",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "CorePlatform_BalancedTreapSplit",
            190,
            5,
            2.05,
            71.0,
            "BalancedTreapSplitEdgeBoundary_order_kth_key_Probe_034"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_035",
            "lazy_reverse_faultrecovery",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "AutonomousML_BalancedTreapSplit",
            20,
            1,
            2.2,
            96.0,
            "BalancedTreapSplitFaultRecovery_lazy_reverse_Probe_035"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_036",
            "randomized_heap_shardrebalance",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "StreamIngest_BalancedTreapSplit",
            38,
            2,
            1.0,
            96.0,
            "BalancedTreapSplitShardRebalance_randomized_heap_Probe_036"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_037",
            "implicit_rope_lockcontention",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "FinTechLedger_BalancedTreapSplit",
            70,
            3,
            1.15,
            91.7,
            "BalancedTreapSplitLockContention_implicit_rope_Probe_037"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_038",
            "split_merge_op_invariantaudit",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "EdgeSecurity_BalancedTreapSplit",
            108,
            4,
            1.3,
            87.0,
            "BalancedTreapSplitInvariantAudit_split_merge_op_Probe_038"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_039",
            "order_kth_key_failoverdrill",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "CorePlatform_BalancedTreapSplit",
            150,
            5,
            1.45,
            81.1,
            "BalancedTreapSplitFailoverDrill_order_kth_key_Probe_039"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_040",
            "lazy_reverse_productiontrace",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "AutonomousML_BalancedTreapSplit",
            220,
            1,
            1.6,
            72.4,
            "BalancedTreapSplitProductionTrace_lazy_reverse_Probe_040"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_041",
            "randomized_heap_baseline",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "StreamIngest_BalancedTreapSplit",
            50,
            2,
            1.75,
            91.0,
            "BalancedTreapSplitBaseline_randomized_heap_Probe_041"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_042",
            "implicit_rope_streamingload",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "FinTechLedger_BalancedTreapSplit",
            68,
            3,
            1.9,
            96.0,
            "BalancedTreapSplitStreamingLoad_implicit_rope_Probe_042"
        ));
        return batch;
    }

    private static List<BalancedTreapSplitScenarioSpec> loadPhaseThreeEntries() {
        List<BalancedTreapSplitScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_043",
            "split_merge_op_productiontrace",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "RealTimeAds_BalancedTreapSplit",
            133,
            4,
            2.05,
            89.8,
            "BalancedTreapSplitProductionTrace_split_merge_op_Probe_043"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_044",
            "order_kth_key_baseline",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "DistributedKV_BalancedTreapSplit",
            175,
            5,
            2.2,
            83.9,
            "BalancedTreapSplitBaseline_order_kth_key_Probe_044"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_045",
            "lazy_reverse_streamingload",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "CloudInfra_BalancedTreapSplit",
            245,
            1,
            1.0,
            75.2,
            "BalancedTreapSplitStreamingLoad_lazy_reverse_Probe_045"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_046",
            "randomized_heap_scaleout",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "HyperScaleDB_BalancedTreapSplit",
            75,
            2,
            1.15,
            93.8,
            "BalancedTreapSplitScaleOut_randomized_heap_Probe_046"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_047",
            "implicit_rope_latencybudget",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "DevProductivity_BalancedTreapSplit",
            93,
            3,
            1.3,
            90.8,
            "BalancedTreapSplitLatencyBudget_implicit_rope_Probe_047"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_048",
            "split_merge_op_memoryceiling",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "RealTimeAds_BalancedTreapSplit",
            125,
            4,
            1.45,
            86.1,
            "BalancedTreapSplitMemoryCeiling_split_merge_op_Probe_048"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_049",
            "order_kth_key_regressioncheck",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "DistributedKV_BalancedTreapSplit",
            163,
            5,
            1.6,
            91.2,
            "BalancedTreapSplitRegressionCheck_order_kth_key_Probe_049"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_050",
            "lazy_reverse_zerodowntime",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "CloudInfra_BalancedTreapSplit",
            205,
            1,
            1.75,
            85.3,
            "BalancedTreapSplitZeroDowntime_lazy_reverse_Probe_050"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_051",
            "randomized_heap_staffreview",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "HyperScaleDB_BalancedTreapSplit",
            190,
            2,
            1.9,
            76.6,
            "BalancedTreapSplitStaffReview_randomized_heap_Probe_051"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_052",
            "implicit_rope_edgeboundary",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "DevProductivity_BalancedTreapSplit",
            20,
            3,
            2.05,
            95.2,
            "BalancedTreapSplitEdgeBoundary_implicit_rope_Probe_052"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_053",
            "split_merge_op_faultrecovery",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "RealTimeAds_BalancedTreapSplit",
            38,
            4,
            2.2,
            92.2,
            "BalancedTreapSplitFaultRecovery_split_merge_op_Probe_053"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_054",
            "order_kth_key_shardrebalance",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "DistributedKV_BalancedTreapSplit",
            70,
            5,
            1.0,
            87.5,
            "BalancedTreapSplitShardRebalance_order_kth_key_Probe_054"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_055",
            "lazy_reverse_lockcontention",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "CloudInfra_BalancedTreapSplit",
            108,
            1,
            1.15,
            82.8,
            "BalancedTreapSplitLockContention_lazy_reverse_Probe_055"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_056",
            "randomized_heap_invariantaudit",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "HyperScaleDB_BalancedTreapSplit",
            150,
            2,
            1.3,
            86.7,
            "BalancedTreapSplitInvariantAudit_randomized_heap_Probe_056"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_057",
            "implicit_rope_failoverdrill",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "DevProductivity_BalancedTreapSplit",
            220,
            3,
            1.45,
            78.0,
            "BalancedTreapSplitFailoverDrill_implicit_rope_Probe_057"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_058",
            "split_merge_op_productiontrace",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "RealTimeAds_BalancedTreapSplit",
            50,
            4,
            1.6,
            96.0,
            "BalancedTreapSplitProductionTrace_split_merge_op_Probe_058"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_059",
            "order_kth_key_baseline",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "DistributedKV_BalancedTreapSplit",
            68,
            5,
            1.75,
            93.6,
            "BalancedTreapSplitBaseline_order_kth_key_Probe_059"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_060",
            "lazy_reverse_streamingload",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "CloudInfra_BalancedTreapSplit",
            100,
            1,
            1.9,
            88.9,
            "BalancedTreapSplitStreamingLoad_lazy_reverse_Probe_060"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_061",
            "randomized_heap_scaleout",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "HyperScaleDB_BalancedTreapSplit",
            138,
            2,
            2.05,
            84.2,
            "BalancedTreapSplitScaleOut_randomized_heap_Probe_061"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_062",
            "implicit_rope_latencybudget",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "DevProductivity_BalancedTreapSplit",
            180,
            3,
            2.2,
            78.3,
            "BalancedTreapSplitLatencyBudget_implicit_rope_Probe_062"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_063",
            "split_merge_op_memoryceiling",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "RealTimeAds_BalancedTreapSplit",
            250,
            4,
            1.0,
            79.4,
            "BalancedTreapSplitMemoryCeiling_split_merge_op_Probe_063"
        ));
        return batch;
    }

    private static List<BalancedTreapSplitScenarioSpec> loadPhaseFourEntries() {
        List<BalancedTreapSplitScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_064",
            "order_kth_key_scaleout",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "AutonomousML_BalancedTreapSplit",
            93,
            5,
            1.15,
            96.0,
            "BalancedTreapSplitScaleOut_order_kth_key_Probe_064"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_065",
            "lazy_reverse_latencybudget",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "StreamIngest_BalancedTreapSplit",
            125,
            1,
            1.3,
            91.7,
            "BalancedTreapSplitLatencyBudget_lazy_reverse_Probe_065"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_066",
            "randomized_heap_memoryceiling",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "FinTechLedger_BalancedTreapSplit",
            163,
            2,
            1.45,
            87.0,
            "BalancedTreapSplitMemoryCeiling_randomized_heap_Probe_066"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_067",
            "implicit_rope_regressioncheck",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "EdgeSecurity_BalancedTreapSplit",
            205,
            3,
            1.6,
            81.1,
            "BalancedTreapSplitRegressionCheck_implicit_rope_Probe_067"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_068",
            "split_merge_op_zerodowntime",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "CorePlatform_BalancedTreapSplit",
            190,
            4,
            1.75,
            72.4,
            "BalancedTreapSplitZeroDowntime_split_merge_op_Probe_068"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_069",
            "order_kth_key_staffreview",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "AutonomousML_BalancedTreapSplit",
            20,
            5,
            1.9,
            91.0,
            "BalancedTreapSplitStaffReview_order_kth_key_Probe_069"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_070",
            "lazy_reverse_edgeboundary",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "StreamIngest_BalancedTreapSplit",
            38,
            1,
            2.05,
            96.0,
            "BalancedTreapSplitEdgeBoundary_lazy_reverse_Probe_070"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_071",
            "randomized_heap_faultrecovery",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "FinTechLedger_BalancedTreapSplit",
            70,
            2,
            2.2,
            93.1,
            "BalancedTreapSplitFaultRecovery_randomized_heap_Probe_071"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_072",
            "implicit_rope_shardrebalance",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "EdgeSecurity_BalancedTreapSplit",
            108,
            3,
            1.0,
            88.4,
            "BalancedTreapSplitShardRebalance_implicit_rope_Probe_072"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_073",
            "split_merge_op_lockcontention",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "CorePlatform_BalancedTreapSplit",
            150,
            4,
            1.15,
            82.5,
            "BalancedTreapSplitLockContention_split_merge_op_Probe_073"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_074",
            "order_kth_key_invariantaudit",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "AutonomousML_BalancedTreapSplit",
            220,
            5,
            1.3,
            73.8,
            "BalancedTreapSplitInvariantAudit_order_kth_key_Probe_074"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_075",
            "lazy_reverse_failoverdrill",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "StreamIngest_BalancedTreapSplit",
            50,
            1,
            1.45,
            92.4,
            "BalancedTreapSplitFailoverDrill_lazy_reverse_Probe_075"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_076",
            "randomized_heap_productiontrace",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "FinTechLedger_BalancedTreapSplit",
            68,
            2,
            1.6,
            89.4,
            "BalancedTreapSplitProductionTrace_randomized_heap_Probe_076"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_077",
            "implicit_rope_baseline",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "EdgeSecurity_BalancedTreapSplit",
            100,
            3,
            1.75,
            94.5,
            "BalancedTreapSplitBaseline_implicit_rope_Probe_077"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_078",
            "split_merge_op_streamingload",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "CorePlatform_BalancedTreapSplit",
            138,
            4,
            1.9,
            89.8,
            "BalancedTreapSplitStreamingLoad_split_merge_op_Probe_078"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_079",
            "order_kth_key_scaleout",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "AutonomousML_BalancedTreapSplit",
            180,
            5,
            2.05,
            83.9,
            "BalancedTreapSplitScaleOut_order_kth_key_Probe_079"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_080",
            "lazy_reverse_latencybudget",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "StreamIngest_BalancedTreapSplit",
            250,
            1,
            2.2,
            75.2,
            "BalancedTreapSplitLatencyBudget_lazy_reverse_Probe_080"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_081",
            "randomized_heap_memoryceiling",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "FinTechLedger_BalancedTreapSplit",
            80,
            2,
            1.0,
            93.8,
            "BalancedTreapSplitMemoryCeiling_randomized_heap_Probe_081"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_082",
            "implicit_rope_regressioncheck",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "EdgeSecurity_BalancedTreapSplit",
            98,
            3,
            1.15,
            90.8,
            "BalancedTreapSplitRegressionCheck_implicit_rope_Probe_082"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_083",
            "split_merge_op_zerodowntime",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "CorePlatform_BalancedTreapSplit",
            130,
            4,
            1.3,
            86.1,
            "BalancedTreapSplitZeroDowntime_split_merge_op_Probe_083"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_084",
            "order_kth_key_staffreview",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "AutonomousML_BalancedTreapSplit",
            168,
            5,
            1.45,
            91.2,
            "BalancedTreapSplitStaffReview_order_kth_key_Probe_084"
        ));
        return batch;
    }

    private static List<BalancedTreapSplitScenarioSpec> loadPhaseFiveEntries() {
        List<BalancedTreapSplitScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_085",
            "lazy_reverse_regressioncheck",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "HyperScaleDB_BalancedTreapSplit",
            190,
            1,
            1.6,
            78.0,
            "BalancedTreapSplitRegressionCheck_lazy_reverse_Probe_085"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_086",
            "randomized_heap_zerodowntime",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "DevProductivity_BalancedTreapSplit",
            20,
            2,
            1.75,
            96.0,
            "BalancedTreapSplitZeroDowntime_randomized_heap_Probe_086"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_087",
            "implicit_rope_staffreview",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "RealTimeAds_BalancedTreapSplit",
            38,
            3,
            1.9,
            93.6,
            "BalancedTreapSplitStaffReview_implicit_rope_Probe_087"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_088",
            "split_merge_op_edgeboundary",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "DistributedKV_BalancedTreapSplit",
            70,
            4,
            2.05,
            88.9,
            "BalancedTreapSplitEdgeBoundary_split_merge_op_Probe_088"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_089",
            "order_kth_key_faultrecovery",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "CloudInfra_BalancedTreapSplit",
            108,
            5,
            2.2,
            84.2,
            "BalancedTreapSplitFaultRecovery_order_kth_key_Probe_089"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_090",
            "lazy_reverse_shardrebalance",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "HyperScaleDB_BalancedTreapSplit",
            150,
            1,
            1.0,
            78.3,
            "BalancedTreapSplitShardRebalance_lazy_reverse_Probe_090"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_091",
            "randomized_heap_lockcontention",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "DevProductivity_BalancedTreapSplit",
            220,
            2,
            1.15,
            79.4,
            "BalancedTreapSplitLockContention_randomized_heap_Probe_091"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_092",
            "implicit_rope_invariantaudit",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "RealTimeAds_BalancedTreapSplit",
            50,
            3,
            1.3,
            96.0,
            "BalancedTreapSplitInvariantAudit_implicit_rope_Probe_092"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_093",
            "split_merge_op_failoverdrill",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "DistributedKV_BalancedTreapSplit",
            68,
            4,
            1.45,
            95.0,
            "BalancedTreapSplitFailoverDrill_split_merge_op_Probe_093"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_094",
            "order_kth_key_productiontrace",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "CloudInfra_BalancedTreapSplit",
            100,
            5,
            1.6,
            90.3,
            "BalancedTreapSplitProductionTrace_order_kth_key_Probe_094"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_095",
            "lazy_reverse_baseline",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "HyperScaleDB_BalancedTreapSplit",
            138,
            1,
            1.75,
            85.6,
            "BalancedTreapSplitBaseline_lazy_reverse_Probe_095"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_096",
            "randomized_heap_streamingload",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "DevProductivity_BalancedTreapSplit",
            180,
            2,
            1.9,
            79.7,
            "BalancedTreapSplitStreamingLoad_randomized_heap_Probe_096"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_097",
            "implicit_rope_scaleout",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "RealTimeAds_BalancedTreapSplit",
            250,
            3,
            2.05,
            71.0,
            "BalancedTreapSplitScaleOut_implicit_rope_Probe_097"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_098",
            "split_merge_op_latencybudget",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "DistributedKV_BalancedTreapSplit",
            80,
            4,
            2.2,
            96.0,
            "BalancedTreapSplitLatencyBudget_split_merge_op_Probe_098"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_099",
            "order_kth_key_memoryceiling",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "CloudInfra_BalancedTreapSplit",
            98,
            5,
            1.0,
            96.0,
            "BalancedTreapSplitMemoryCeiling_order_kth_key_Probe_099"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_100",
            "lazy_reverse_regressioncheck",
            "O_N_LINEAR_BALANCEDTREAPSPLIT",
            "HyperScaleDB_BalancedTreapSplit",
            130,
            1,
            1.15,
            91.7,
            "BalancedTreapSplitRegressionCheck_lazy_reverse_Probe_100"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_randomized_heap_101",
            "randomized_heap_zerodowntime",
            "O_N_LOG_N_BALANCEDTREAPSPLIT",
            "DevProductivity_BalancedTreapSplit",
            168,
            2,
            1.3,
            87.0,
            "BalancedTreapSplitZeroDowntime_randomized_heap_Probe_101"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_implicit_rope_102",
            "implicit_rope_staffreview",
            "O_N_SQRT_N_BALANCEDTREAPSPLIT",
            "RealTimeAds_BalancedTreapSplit",
            125,
            3,
            1.45,
            81.1,
            "BalancedTreapSplitStaffReview_implicit_rope_Probe_102"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_split_merge_op_103",
            "split_merge_op_edgeboundary",
            "O_N_2_QUAD_BALANCEDTREAPSPLIT",
            "DistributedKV_BalancedTreapSplit",
            195,
            4,
            1.6,
            72.4,
            "BalancedTreapSplitEdgeBoundary_split_merge_op_Probe_103"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_order_kth_key_104",
            "order_kth_key_faultrecovery",
            "O_1_CONST_BALANCEDTREAPSPLIT",
            "CloudInfra_BalancedTreapSplit",
            25,
            5,
            1.75,
            91.0,
            "BalancedTreapSplitFaultRecovery_order_kth_key_Probe_104"
        ));
        batch.add(new BalancedTreapSplitScenarioSpec(
            "balanced_treap_split_lazy_reverse_105",
            "lazy_reverse_shardrebalance",
            "O_LOG_N_BALANCEDTREAPSPLIT",
            "HyperScaleDB_BalancedTreapSplit",
            43,
            1,
            1.9,
            96.0,
            "BalancedTreapSplitShardRebalance_lazy_reverse_Probe_105"
        ));
        return batch;
    }

    public double computeBalancedTreapSplitRandomizedHeapMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BalancedTreapSplit.randomized_heap");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBalancedTreapSplitImplicitRopeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BalancedTreapSplit.implicit_rope");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBalancedTreapSplitSplitMergeOpMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BalancedTreapSplit.split_merge_op");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBalancedTreapSplitOrderKthKeyMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BalancedTreapSplit.order_kth_key");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBalancedTreapSplitLazyReverseMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BalancedTreapSplit.lazy_reverse");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
