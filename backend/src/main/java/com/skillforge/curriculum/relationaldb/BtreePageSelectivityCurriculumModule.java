package com.skillforge.curriculum.relationaldb;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class BtreePageSelectivityCurriculumModule {

    public record BtreePageSelectivityScenarioSpec(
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

    public record BtreePageSelectivityEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<BtreePageSelectivityScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, BtreePageSelectivityScenarioSpec> registryIndex = new LinkedHashMap<>();

    public BtreePageSelectivityCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<BtreePageSelectivityScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public BtreePageSelectivityEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<BtreePageSelectivityScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new BtreePageSelectivityEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<BtreePageSelectivityScenarioSpec> loadPhaseOneEntries() {
        List<BtreePageSelectivityScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_001",
            "composite_leftmost_edgeboundary",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "CloudInfra_BtreePageSelectivity",
            33,
            2,
            1.15,
            96.0,
            "BtreePageSelectivityEdgeBoundary_composite_leftmost_Probe_001"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_002",
            "covering_include_faultrecovery",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "HyperScaleDB_BtreePageSelectivity",
            65,
            3,
            1.3,
            91.7,
            "BtreePageSelectivityFaultRecovery_covering_include_Probe_002"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_003",
            "index_only_scan_shardrebalance",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "DevProductivity_BtreePageSelectivity",
            103,
            4,
            1.45,
            87.0,
            "BtreePageSelectivityShardRebalance_index_only_scan_Probe_003"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_004",
            "clustering_factor_lockcontention",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "RealTimeAds_BtreePageSelectivity",
            145,
            5,
            1.6,
            81.1,
            "BtreePageSelectivityLockContention_clustering_factor_Probe_004"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_005",
            "bloom_brin_invariantaudit",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "DistributedKV_BtreePageSelectivity",
            215,
            1,
            1.75,
            72.4,
            "BtreePageSelectivityInvariantAudit_bloom_brin_Probe_005"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_006",
            "composite_leftmost_failoverdrill",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "CloudInfra_BtreePageSelectivity",
            45,
            2,
            1.9,
            91.0,
            "BtreePageSelectivityFailoverDrill_composite_leftmost_Probe_006"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_007",
            "covering_include_productiontrace",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "HyperScaleDB_BtreePageSelectivity",
            63,
            3,
            2.05,
            96.0,
            "BtreePageSelectivityProductionTrace_covering_include_Probe_007"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_008",
            "index_only_scan_baseline",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "DevProductivity_BtreePageSelectivity",
            95,
            4,
            2.2,
            93.1,
            "BtreePageSelectivityBaseline_index_only_scan_Probe_008"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_009",
            "clustering_factor_streamingload",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "RealTimeAds_BtreePageSelectivity",
            133,
            5,
            1.0,
            88.4,
            "BtreePageSelectivityStreamingLoad_clustering_factor_Probe_009"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_010",
            "bloom_brin_scaleout",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "DistributedKV_BtreePageSelectivity",
            175,
            1,
            1.15,
            82.5,
            "BtreePageSelectivityScaleOut_bloom_brin_Probe_010"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_011",
            "composite_leftmost_latencybudget",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "CloudInfra_BtreePageSelectivity",
            245,
            2,
            1.3,
            73.8,
            "BtreePageSelectivityLatencyBudget_composite_leftmost_Probe_011"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_012",
            "covering_include_memoryceiling",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "HyperScaleDB_BtreePageSelectivity",
            75,
            3,
            1.45,
            92.4,
            "BtreePageSelectivityMemoryCeiling_covering_include_Probe_012"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_013",
            "index_only_scan_regressioncheck",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "DevProductivity_BtreePageSelectivity",
            93,
            4,
            1.6,
            89.4,
            "BtreePageSelectivityRegressionCheck_index_only_scan_Probe_013"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_014",
            "clustering_factor_zerodowntime",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "RealTimeAds_BtreePageSelectivity",
            125,
            5,
            1.75,
            94.5,
            "BtreePageSelectivityZeroDowntime_clustering_factor_Probe_014"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_015",
            "bloom_brin_staffreview",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "DistributedKV_BtreePageSelectivity",
            163,
            1,
            1.9,
            89.8,
            "BtreePageSelectivityStaffReview_bloom_brin_Probe_015"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_016",
            "composite_leftmost_edgeboundary",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "CloudInfra_BtreePageSelectivity",
            205,
            2,
            2.05,
            83.9,
            "BtreePageSelectivityEdgeBoundary_composite_leftmost_Probe_016"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_017",
            "covering_include_faultrecovery",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "HyperScaleDB_BtreePageSelectivity",
            190,
            3,
            2.2,
            75.2,
            "BtreePageSelectivityFaultRecovery_covering_include_Probe_017"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_018",
            "index_only_scan_shardrebalance",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "DevProductivity_BtreePageSelectivity",
            20,
            4,
            1.0,
            93.8,
            "BtreePageSelectivityShardRebalance_index_only_scan_Probe_018"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_019",
            "clustering_factor_lockcontention",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "RealTimeAds_BtreePageSelectivity",
            38,
            5,
            1.15,
            90.8,
            "BtreePageSelectivityLockContention_clustering_factor_Probe_019"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_020",
            "bloom_brin_invariantaudit",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "DistributedKV_BtreePageSelectivity",
            70,
            1,
            1.3,
            86.1,
            "BtreePageSelectivityInvariantAudit_bloom_brin_Probe_020"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_021",
            "composite_leftmost_failoverdrill",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "CloudInfra_BtreePageSelectivity",
            108,
            2,
            1.45,
            91.2,
            "BtreePageSelectivityFailoverDrill_composite_leftmost_Probe_021"
        ));
        return batch;
    }

    private static List<BtreePageSelectivityScenarioSpec> loadPhaseTwoEntries() {
        List<BtreePageSelectivityScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_022",
            "covering_include_lockcontention",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "FinTechLedger_BtreePageSelectivity",
            215,
            3,
            1.6,
            78.0,
            "BtreePageSelectivityLockContention_covering_include_Probe_022"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_023",
            "index_only_scan_invariantaudit",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "EdgeSecurity_BtreePageSelectivity",
            45,
            4,
            1.75,
            96.0,
            "BtreePageSelectivityInvariantAudit_index_only_scan_Probe_023"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_024",
            "clustering_factor_failoverdrill",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "CorePlatform_BtreePageSelectivity",
            63,
            5,
            1.9,
            93.6,
            "BtreePageSelectivityFailoverDrill_clustering_factor_Probe_024"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_025",
            "bloom_brin_productiontrace",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "AutonomousML_BtreePageSelectivity",
            95,
            1,
            2.05,
            88.9,
            "BtreePageSelectivityProductionTrace_bloom_brin_Probe_025"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_026",
            "composite_leftmost_baseline",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "StreamIngest_BtreePageSelectivity",
            133,
            2,
            2.2,
            84.2,
            "BtreePageSelectivityBaseline_composite_leftmost_Probe_026"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_027",
            "covering_include_streamingload",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "FinTechLedger_BtreePageSelectivity",
            175,
            3,
            1.0,
            78.3,
            "BtreePageSelectivityStreamingLoad_covering_include_Probe_027"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_028",
            "index_only_scan_scaleout",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "EdgeSecurity_BtreePageSelectivity",
            245,
            4,
            1.15,
            79.4,
            "BtreePageSelectivityScaleOut_index_only_scan_Probe_028"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_029",
            "clustering_factor_latencybudget",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "CorePlatform_BtreePageSelectivity",
            75,
            5,
            1.3,
            96.0,
            "BtreePageSelectivityLatencyBudget_clustering_factor_Probe_029"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_030",
            "bloom_brin_memoryceiling",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "AutonomousML_BtreePageSelectivity",
            93,
            1,
            1.45,
            95.0,
            "BtreePageSelectivityMemoryCeiling_bloom_brin_Probe_030"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_031",
            "composite_leftmost_regressioncheck",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "StreamIngest_BtreePageSelectivity",
            125,
            2,
            1.6,
            90.3,
            "BtreePageSelectivityRegressionCheck_composite_leftmost_Probe_031"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_032",
            "covering_include_zerodowntime",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "FinTechLedger_BtreePageSelectivity",
            163,
            3,
            1.75,
            85.6,
            "BtreePageSelectivityZeroDowntime_covering_include_Probe_032"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_033",
            "index_only_scan_staffreview",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "EdgeSecurity_BtreePageSelectivity",
            205,
            4,
            1.9,
            79.7,
            "BtreePageSelectivityStaffReview_index_only_scan_Probe_033"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_034",
            "clustering_factor_edgeboundary",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "CorePlatform_BtreePageSelectivity",
            190,
            5,
            2.05,
            71.0,
            "BtreePageSelectivityEdgeBoundary_clustering_factor_Probe_034"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_035",
            "bloom_brin_faultrecovery",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "AutonomousML_BtreePageSelectivity",
            20,
            1,
            2.2,
            96.0,
            "BtreePageSelectivityFaultRecovery_bloom_brin_Probe_035"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_036",
            "composite_leftmost_shardrebalance",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "StreamIngest_BtreePageSelectivity",
            38,
            2,
            1.0,
            96.0,
            "BtreePageSelectivityShardRebalance_composite_leftmost_Probe_036"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_037",
            "covering_include_lockcontention",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "FinTechLedger_BtreePageSelectivity",
            70,
            3,
            1.15,
            91.7,
            "BtreePageSelectivityLockContention_covering_include_Probe_037"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_038",
            "index_only_scan_invariantaudit",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "EdgeSecurity_BtreePageSelectivity",
            108,
            4,
            1.3,
            87.0,
            "BtreePageSelectivityInvariantAudit_index_only_scan_Probe_038"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_039",
            "clustering_factor_failoverdrill",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "CorePlatform_BtreePageSelectivity",
            150,
            5,
            1.45,
            81.1,
            "BtreePageSelectivityFailoverDrill_clustering_factor_Probe_039"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_040",
            "bloom_brin_productiontrace",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "AutonomousML_BtreePageSelectivity",
            220,
            1,
            1.6,
            72.4,
            "BtreePageSelectivityProductionTrace_bloom_brin_Probe_040"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_041",
            "composite_leftmost_baseline",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "StreamIngest_BtreePageSelectivity",
            50,
            2,
            1.75,
            91.0,
            "BtreePageSelectivityBaseline_composite_leftmost_Probe_041"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_042",
            "covering_include_streamingload",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "FinTechLedger_BtreePageSelectivity",
            68,
            3,
            1.9,
            96.0,
            "BtreePageSelectivityStreamingLoad_covering_include_Probe_042"
        ));
        return batch;
    }

    private static List<BtreePageSelectivityScenarioSpec> loadPhaseThreeEntries() {
        List<BtreePageSelectivityScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_043",
            "index_only_scan_productiontrace",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "RealTimeAds_BtreePageSelectivity",
            133,
            4,
            2.05,
            89.8,
            "BtreePageSelectivityProductionTrace_index_only_scan_Probe_043"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_044",
            "clustering_factor_baseline",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "DistributedKV_BtreePageSelectivity",
            175,
            5,
            2.2,
            83.9,
            "BtreePageSelectivityBaseline_clustering_factor_Probe_044"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_045",
            "bloom_brin_streamingload",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "CloudInfra_BtreePageSelectivity",
            245,
            1,
            1.0,
            75.2,
            "BtreePageSelectivityStreamingLoad_bloom_brin_Probe_045"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_046",
            "composite_leftmost_scaleout",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "HyperScaleDB_BtreePageSelectivity",
            75,
            2,
            1.15,
            93.8,
            "BtreePageSelectivityScaleOut_composite_leftmost_Probe_046"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_047",
            "covering_include_latencybudget",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "DevProductivity_BtreePageSelectivity",
            93,
            3,
            1.3,
            90.8,
            "BtreePageSelectivityLatencyBudget_covering_include_Probe_047"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_048",
            "index_only_scan_memoryceiling",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "RealTimeAds_BtreePageSelectivity",
            125,
            4,
            1.45,
            86.1,
            "BtreePageSelectivityMemoryCeiling_index_only_scan_Probe_048"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_049",
            "clustering_factor_regressioncheck",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "DistributedKV_BtreePageSelectivity",
            163,
            5,
            1.6,
            91.2,
            "BtreePageSelectivityRegressionCheck_clustering_factor_Probe_049"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_050",
            "bloom_brin_zerodowntime",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "CloudInfra_BtreePageSelectivity",
            205,
            1,
            1.75,
            85.3,
            "BtreePageSelectivityZeroDowntime_bloom_brin_Probe_050"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_051",
            "composite_leftmost_staffreview",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "HyperScaleDB_BtreePageSelectivity",
            190,
            2,
            1.9,
            76.6,
            "BtreePageSelectivityStaffReview_composite_leftmost_Probe_051"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_052",
            "covering_include_edgeboundary",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "DevProductivity_BtreePageSelectivity",
            20,
            3,
            2.05,
            95.2,
            "BtreePageSelectivityEdgeBoundary_covering_include_Probe_052"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_053",
            "index_only_scan_faultrecovery",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "RealTimeAds_BtreePageSelectivity",
            38,
            4,
            2.2,
            92.2,
            "BtreePageSelectivityFaultRecovery_index_only_scan_Probe_053"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_054",
            "clustering_factor_shardrebalance",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "DistributedKV_BtreePageSelectivity",
            70,
            5,
            1.0,
            87.5,
            "BtreePageSelectivityShardRebalance_clustering_factor_Probe_054"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_055",
            "bloom_brin_lockcontention",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "CloudInfra_BtreePageSelectivity",
            108,
            1,
            1.15,
            82.8,
            "BtreePageSelectivityLockContention_bloom_brin_Probe_055"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_056",
            "composite_leftmost_invariantaudit",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "HyperScaleDB_BtreePageSelectivity",
            150,
            2,
            1.3,
            86.7,
            "BtreePageSelectivityInvariantAudit_composite_leftmost_Probe_056"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_057",
            "covering_include_failoverdrill",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "DevProductivity_BtreePageSelectivity",
            220,
            3,
            1.45,
            78.0,
            "BtreePageSelectivityFailoverDrill_covering_include_Probe_057"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_058",
            "index_only_scan_productiontrace",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "RealTimeAds_BtreePageSelectivity",
            50,
            4,
            1.6,
            96.0,
            "BtreePageSelectivityProductionTrace_index_only_scan_Probe_058"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_059",
            "clustering_factor_baseline",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "DistributedKV_BtreePageSelectivity",
            68,
            5,
            1.75,
            93.6,
            "BtreePageSelectivityBaseline_clustering_factor_Probe_059"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_060",
            "bloom_brin_streamingload",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "CloudInfra_BtreePageSelectivity",
            100,
            1,
            1.9,
            88.9,
            "BtreePageSelectivityStreamingLoad_bloom_brin_Probe_060"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_061",
            "composite_leftmost_scaleout",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "HyperScaleDB_BtreePageSelectivity",
            138,
            2,
            2.05,
            84.2,
            "BtreePageSelectivityScaleOut_composite_leftmost_Probe_061"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_062",
            "covering_include_latencybudget",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "DevProductivity_BtreePageSelectivity",
            180,
            3,
            2.2,
            78.3,
            "BtreePageSelectivityLatencyBudget_covering_include_Probe_062"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_063",
            "index_only_scan_memoryceiling",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "RealTimeAds_BtreePageSelectivity",
            250,
            4,
            1.0,
            79.4,
            "BtreePageSelectivityMemoryCeiling_index_only_scan_Probe_063"
        ));
        return batch;
    }

    private static List<BtreePageSelectivityScenarioSpec> loadPhaseFourEntries() {
        List<BtreePageSelectivityScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_064",
            "clustering_factor_scaleout",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "AutonomousML_BtreePageSelectivity",
            93,
            5,
            1.15,
            96.0,
            "BtreePageSelectivityScaleOut_clustering_factor_Probe_064"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_065",
            "bloom_brin_latencybudget",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "StreamIngest_BtreePageSelectivity",
            125,
            1,
            1.3,
            91.7,
            "BtreePageSelectivityLatencyBudget_bloom_brin_Probe_065"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_066",
            "composite_leftmost_memoryceiling",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "FinTechLedger_BtreePageSelectivity",
            163,
            2,
            1.45,
            87.0,
            "BtreePageSelectivityMemoryCeiling_composite_leftmost_Probe_066"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_067",
            "covering_include_regressioncheck",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "EdgeSecurity_BtreePageSelectivity",
            205,
            3,
            1.6,
            81.1,
            "BtreePageSelectivityRegressionCheck_covering_include_Probe_067"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_068",
            "index_only_scan_zerodowntime",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "CorePlatform_BtreePageSelectivity",
            190,
            4,
            1.75,
            72.4,
            "BtreePageSelectivityZeroDowntime_index_only_scan_Probe_068"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_069",
            "clustering_factor_staffreview",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "AutonomousML_BtreePageSelectivity",
            20,
            5,
            1.9,
            91.0,
            "BtreePageSelectivityStaffReview_clustering_factor_Probe_069"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_070",
            "bloom_brin_edgeboundary",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "StreamIngest_BtreePageSelectivity",
            38,
            1,
            2.05,
            96.0,
            "BtreePageSelectivityEdgeBoundary_bloom_brin_Probe_070"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_071",
            "composite_leftmost_faultrecovery",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "FinTechLedger_BtreePageSelectivity",
            70,
            2,
            2.2,
            93.1,
            "BtreePageSelectivityFaultRecovery_composite_leftmost_Probe_071"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_072",
            "covering_include_shardrebalance",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "EdgeSecurity_BtreePageSelectivity",
            108,
            3,
            1.0,
            88.4,
            "BtreePageSelectivityShardRebalance_covering_include_Probe_072"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_073",
            "index_only_scan_lockcontention",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "CorePlatform_BtreePageSelectivity",
            150,
            4,
            1.15,
            82.5,
            "BtreePageSelectivityLockContention_index_only_scan_Probe_073"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_074",
            "clustering_factor_invariantaudit",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "AutonomousML_BtreePageSelectivity",
            220,
            5,
            1.3,
            73.8,
            "BtreePageSelectivityInvariantAudit_clustering_factor_Probe_074"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_075",
            "bloom_brin_failoverdrill",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "StreamIngest_BtreePageSelectivity",
            50,
            1,
            1.45,
            92.4,
            "BtreePageSelectivityFailoverDrill_bloom_brin_Probe_075"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_076",
            "composite_leftmost_productiontrace",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "FinTechLedger_BtreePageSelectivity",
            68,
            2,
            1.6,
            89.4,
            "BtreePageSelectivityProductionTrace_composite_leftmost_Probe_076"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_077",
            "covering_include_baseline",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "EdgeSecurity_BtreePageSelectivity",
            100,
            3,
            1.75,
            94.5,
            "BtreePageSelectivityBaseline_covering_include_Probe_077"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_078",
            "index_only_scan_streamingload",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "CorePlatform_BtreePageSelectivity",
            138,
            4,
            1.9,
            89.8,
            "BtreePageSelectivityStreamingLoad_index_only_scan_Probe_078"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_079",
            "clustering_factor_scaleout",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "AutonomousML_BtreePageSelectivity",
            180,
            5,
            2.05,
            83.9,
            "BtreePageSelectivityScaleOut_clustering_factor_Probe_079"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_080",
            "bloom_brin_latencybudget",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "StreamIngest_BtreePageSelectivity",
            250,
            1,
            2.2,
            75.2,
            "BtreePageSelectivityLatencyBudget_bloom_brin_Probe_080"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_081",
            "composite_leftmost_memoryceiling",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "FinTechLedger_BtreePageSelectivity",
            80,
            2,
            1.0,
            93.8,
            "BtreePageSelectivityMemoryCeiling_composite_leftmost_Probe_081"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_082",
            "covering_include_regressioncheck",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "EdgeSecurity_BtreePageSelectivity",
            98,
            3,
            1.15,
            90.8,
            "BtreePageSelectivityRegressionCheck_covering_include_Probe_082"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_083",
            "index_only_scan_zerodowntime",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "CorePlatform_BtreePageSelectivity",
            130,
            4,
            1.3,
            86.1,
            "BtreePageSelectivityZeroDowntime_index_only_scan_Probe_083"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_084",
            "clustering_factor_staffreview",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "AutonomousML_BtreePageSelectivity",
            168,
            5,
            1.45,
            91.2,
            "BtreePageSelectivityStaffReview_clustering_factor_Probe_084"
        ));
        return batch;
    }

    private static List<BtreePageSelectivityScenarioSpec> loadPhaseFiveEntries() {
        List<BtreePageSelectivityScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_085",
            "bloom_brin_regressioncheck",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "HyperScaleDB_BtreePageSelectivity",
            190,
            1,
            1.6,
            78.0,
            "BtreePageSelectivityRegressionCheck_bloom_brin_Probe_085"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_086",
            "composite_leftmost_zerodowntime",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "DevProductivity_BtreePageSelectivity",
            20,
            2,
            1.75,
            96.0,
            "BtreePageSelectivityZeroDowntime_composite_leftmost_Probe_086"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_087",
            "covering_include_staffreview",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "RealTimeAds_BtreePageSelectivity",
            38,
            3,
            1.9,
            93.6,
            "BtreePageSelectivityStaffReview_covering_include_Probe_087"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_088",
            "index_only_scan_edgeboundary",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "DistributedKV_BtreePageSelectivity",
            70,
            4,
            2.05,
            88.9,
            "BtreePageSelectivityEdgeBoundary_index_only_scan_Probe_088"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_089",
            "clustering_factor_faultrecovery",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "CloudInfra_BtreePageSelectivity",
            108,
            5,
            2.2,
            84.2,
            "BtreePageSelectivityFaultRecovery_clustering_factor_Probe_089"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_090",
            "bloom_brin_shardrebalance",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "HyperScaleDB_BtreePageSelectivity",
            150,
            1,
            1.0,
            78.3,
            "BtreePageSelectivityShardRebalance_bloom_brin_Probe_090"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_091",
            "composite_leftmost_lockcontention",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "DevProductivity_BtreePageSelectivity",
            220,
            2,
            1.15,
            79.4,
            "BtreePageSelectivityLockContention_composite_leftmost_Probe_091"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_092",
            "covering_include_invariantaudit",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "RealTimeAds_BtreePageSelectivity",
            50,
            3,
            1.3,
            96.0,
            "BtreePageSelectivityInvariantAudit_covering_include_Probe_092"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_093",
            "index_only_scan_failoverdrill",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "DistributedKV_BtreePageSelectivity",
            68,
            4,
            1.45,
            95.0,
            "BtreePageSelectivityFailoverDrill_index_only_scan_Probe_093"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_094",
            "clustering_factor_productiontrace",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "CloudInfra_BtreePageSelectivity",
            100,
            5,
            1.6,
            90.3,
            "BtreePageSelectivityProductionTrace_clustering_factor_Probe_094"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_095",
            "bloom_brin_baseline",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "HyperScaleDB_BtreePageSelectivity",
            138,
            1,
            1.75,
            85.6,
            "BtreePageSelectivityBaseline_bloom_brin_Probe_095"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_096",
            "composite_leftmost_streamingload",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "DevProductivity_BtreePageSelectivity",
            180,
            2,
            1.9,
            79.7,
            "BtreePageSelectivityStreamingLoad_composite_leftmost_Probe_096"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_097",
            "covering_include_scaleout",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "RealTimeAds_BtreePageSelectivity",
            250,
            3,
            2.05,
            71.0,
            "BtreePageSelectivityScaleOut_covering_include_Probe_097"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_098",
            "index_only_scan_latencybudget",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "DistributedKV_BtreePageSelectivity",
            80,
            4,
            2.2,
            96.0,
            "BtreePageSelectivityLatencyBudget_index_only_scan_Probe_098"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_099",
            "clustering_factor_memoryceiling",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "CloudInfra_BtreePageSelectivity",
            98,
            5,
            1.0,
            96.0,
            "BtreePageSelectivityMemoryCeiling_clustering_factor_Probe_099"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_100",
            "bloom_brin_regressioncheck",
            "O_N_LINEAR_BTREEPAGESELECTIVITY",
            "HyperScaleDB_BtreePageSelectivity",
            130,
            1,
            1.15,
            91.7,
            "BtreePageSelectivityRegressionCheck_bloom_brin_Probe_100"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_composite_leftmost_101",
            "composite_leftmost_zerodowntime",
            "O_N_LOG_N_BTREEPAGESELECTIVITY",
            "DevProductivity_BtreePageSelectivity",
            168,
            2,
            1.3,
            87.0,
            "BtreePageSelectivityZeroDowntime_composite_leftmost_Probe_101"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_covering_include_102",
            "covering_include_staffreview",
            "O_N_SQRT_N_BTREEPAGESELECTIVITY",
            "RealTimeAds_BtreePageSelectivity",
            125,
            3,
            1.45,
            81.1,
            "BtreePageSelectivityStaffReview_covering_include_Probe_102"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_index_only_scan_103",
            "index_only_scan_edgeboundary",
            "O_N_2_QUAD_BTREEPAGESELECTIVITY",
            "DistributedKV_BtreePageSelectivity",
            195,
            4,
            1.6,
            72.4,
            "BtreePageSelectivityEdgeBoundary_index_only_scan_Probe_103"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_clustering_factor_104",
            "clustering_factor_faultrecovery",
            "O_1_CONST_BTREEPAGESELECTIVITY",
            "CloudInfra_BtreePageSelectivity",
            25,
            5,
            1.75,
            91.0,
            "BtreePageSelectivityFaultRecovery_clustering_factor_Probe_104"
        ));
        batch.add(new BtreePageSelectivityScenarioSpec(
            "btree_page_selectivity_bloom_brin_105",
            "bloom_brin_shardrebalance",
            "O_LOG_N_BTREEPAGESELECTIVITY",
            "HyperScaleDB_BtreePageSelectivity",
            43,
            1,
            1.9,
            96.0,
            "BtreePageSelectivityShardRebalance_bloom_brin_Probe_105"
        ));
        return batch;
    }

    public double computeBtreePageSelectivityCompositeLeftmostMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BtreePageSelectivity.composite_leftmost");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBtreePageSelectivityCoveringIncludeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BtreePageSelectivity.covering_include");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBtreePageSelectivityIndexOnlyScanMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BtreePageSelectivity.index_only_scan");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBtreePageSelectivityClusteringFactorMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BtreePageSelectivity.clustering_factor");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBtreePageSelectivityBloomBrinMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BtreePageSelectivity.bloom_brin");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
