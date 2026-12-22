package com.skillforge.curriculum.distributedcache;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class EvictionTinylfuLruCurriculumModule {

    public record EvictionTinylfuLruScenarioSpec(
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

    public record EvictionTinylfuLruEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<EvictionTinylfuLruScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, EvictionTinylfuLruScenarioSpec> registryIndex = new LinkedHashMap<>();

    public EvictionTinylfuLruCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<EvictionTinylfuLruScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public EvictionTinylfuLruEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<EvictionTinylfuLruScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new EvictionTinylfuLruEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<EvictionTinylfuLruScenarioSpec> loadPhaseOneEntries() {
        List<EvictionTinylfuLruScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_001",
            "window_lru_edgeboundary",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "CloudInfra_EvictionTinylfuLru",
            33,
            2,
            1.15,
            96.0,
            "EvictionTinylfuLruEdgeBoundary_window_lru_Probe_001"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_002",
            "count_min_sketch_faultrecovery",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "HyperScaleDB_EvictionTinylfuLru",
            65,
            3,
            1.3,
            91.7,
            "EvictionTinylfuLruFaultRecovery_count_min_sketch_Probe_002"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_003",
            "doorkeeper_filter_shardrebalance",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "DevProductivity_EvictionTinylfuLru",
            103,
            4,
            1.45,
            87.0,
            "EvictionTinylfuLruShardRebalance_doorkeeper_filter_Probe_003"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_004",
            "hit_ratio_slope_lockcontention",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "RealTimeAds_EvictionTinylfuLru",
            145,
            5,
            1.6,
            81.1,
            "EvictionTinylfuLruLockContention_hit_ratio_slope_Probe_004"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_005",
            "scan_resistance_invariantaudit",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "DistributedKV_EvictionTinylfuLru",
            215,
            1,
            1.75,
            72.4,
            "EvictionTinylfuLruInvariantAudit_scan_resistance_Probe_005"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_006",
            "window_lru_failoverdrill",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "CloudInfra_EvictionTinylfuLru",
            45,
            2,
            1.9,
            91.0,
            "EvictionTinylfuLruFailoverDrill_window_lru_Probe_006"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_007",
            "count_min_sketch_productiontrace",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "HyperScaleDB_EvictionTinylfuLru",
            63,
            3,
            2.05,
            96.0,
            "EvictionTinylfuLruProductionTrace_count_min_sketch_Probe_007"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_008",
            "doorkeeper_filter_baseline",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "DevProductivity_EvictionTinylfuLru",
            95,
            4,
            2.2,
            93.1,
            "EvictionTinylfuLruBaseline_doorkeeper_filter_Probe_008"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_009",
            "hit_ratio_slope_streamingload",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "RealTimeAds_EvictionTinylfuLru",
            133,
            5,
            1.0,
            88.4,
            "EvictionTinylfuLruStreamingLoad_hit_ratio_slope_Probe_009"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_010",
            "scan_resistance_scaleout",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "DistributedKV_EvictionTinylfuLru",
            175,
            1,
            1.15,
            82.5,
            "EvictionTinylfuLruScaleOut_scan_resistance_Probe_010"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_011",
            "window_lru_latencybudget",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "CloudInfra_EvictionTinylfuLru",
            245,
            2,
            1.3,
            73.8,
            "EvictionTinylfuLruLatencyBudget_window_lru_Probe_011"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_012",
            "count_min_sketch_memoryceiling",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "HyperScaleDB_EvictionTinylfuLru",
            75,
            3,
            1.45,
            92.4,
            "EvictionTinylfuLruMemoryCeiling_count_min_sketch_Probe_012"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_013",
            "doorkeeper_filter_regressioncheck",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "DevProductivity_EvictionTinylfuLru",
            93,
            4,
            1.6,
            89.4,
            "EvictionTinylfuLruRegressionCheck_doorkeeper_filter_Probe_013"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_014",
            "hit_ratio_slope_zerodowntime",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "RealTimeAds_EvictionTinylfuLru",
            125,
            5,
            1.75,
            94.5,
            "EvictionTinylfuLruZeroDowntime_hit_ratio_slope_Probe_014"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_015",
            "scan_resistance_staffreview",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "DistributedKV_EvictionTinylfuLru",
            163,
            1,
            1.9,
            89.8,
            "EvictionTinylfuLruStaffReview_scan_resistance_Probe_015"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_016",
            "window_lru_edgeboundary",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "CloudInfra_EvictionTinylfuLru",
            205,
            2,
            2.05,
            83.9,
            "EvictionTinylfuLruEdgeBoundary_window_lru_Probe_016"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_017",
            "count_min_sketch_faultrecovery",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "HyperScaleDB_EvictionTinylfuLru",
            190,
            3,
            2.2,
            75.2,
            "EvictionTinylfuLruFaultRecovery_count_min_sketch_Probe_017"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_018",
            "doorkeeper_filter_shardrebalance",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "DevProductivity_EvictionTinylfuLru",
            20,
            4,
            1.0,
            93.8,
            "EvictionTinylfuLruShardRebalance_doorkeeper_filter_Probe_018"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_019",
            "hit_ratio_slope_lockcontention",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "RealTimeAds_EvictionTinylfuLru",
            38,
            5,
            1.15,
            90.8,
            "EvictionTinylfuLruLockContention_hit_ratio_slope_Probe_019"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_020",
            "scan_resistance_invariantaudit",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "DistributedKV_EvictionTinylfuLru",
            70,
            1,
            1.3,
            86.1,
            "EvictionTinylfuLruInvariantAudit_scan_resistance_Probe_020"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_021",
            "window_lru_failoverdrill",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "CloudInfra_EvictionTinylfuLru",
            108,
            2,
            1.45,
            91.2,
            "EvictionTinylfuLruFailoverDrill_window_lru_Probe_021"
        ));
        return batch;
    }

    private static List<EvictionTinylfuLruScenarioSpec> loadPhaseTwoEntries() {
        List<EvictionTinylfuLruScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_022",
            "count_min_sketch_lockcontention",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "FinTechLedger_EvictionTinylfuLru",
            215,
            3,
            1.6,
            78.0,
            "EvictionTinylfuLruLockContention_count_min_sketch_Probe_022"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_023",
            "doorkeeper_filter_invariantaudit",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "EdgeSecurity_EvictionTinylfuLru",
            45,
            4,
            1.75,
            96.0,
            "EvictionTinylfuLruInvariantAudit_doorkeeper_filter_Probe_023"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_024",
            "hit_ratio_slope_failoverdrill",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "CorePlatform_EvictionTinylfuLru",
            63,
            5,
            1.9,
            93.6,
            "EvictionTinylfuLruFailoverDrill_hit_ratio_slope_Probe_024"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_025",
            "scan_resistance_productiontrace",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "AutonomousML_EvictionTinylfuLru",
            95,
            1,
            2.05,
            88.9,
            "EvictionTinylfuLruProductionTrace_scan_resistance_Probe_025"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_026",
            "window_lru_baseline",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "StreamIngest_EvictionTinylfuLru",
            133,
            2,
            2.2,
            84.2,
            "EvictionTinylfuLruBaseline_window_lru_Probe_026"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_027",
            "count_min_sketch_streamingload",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "FinTechLedger_EvictionTinylfuLru",
            175,
            3,
            1.0,
            78.3,
            "EvictionTinylfuLruStreamingLoad_count_min_sketch_Probe_027"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_028",
            "doorkeeper_filter_scaleout",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "EdgeSecurity_EvictionTinylfuLru",
            245,
            4,
            1.15,
            79.4,
            "EvictionTinylfuLruScaleOut_doorkeeper_filter_Probe_028"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_029",
            "hit_ratio_slope_latencybudget",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "CorePlatform_EvictionTinylfuLru",
            75,
            5,
            1.3,
            96.0,
            "EvictionTinylfuLruLatencyBudget_hit_ratio_slope_Probe_029"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_030",
            "scan_resistance_memoryceiling",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "AutonomousML_EvictionTinylfuLru",
            93,
            1,
            1.45,
            95.0,
            "EvictionTinylfuLruMemoryCeiling_scan_resistance_Probe_030"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_031",
            "window_lru_regressioncheck",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "StreamIngest_EvictionTinylfuLru",
            125,
            2,
            1.6,
            90.3,
            "EvictionTinylfuLruRegressionCheck_window_lru_Probe_031"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_032",
            "count_min_sketch_zerodowntime",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "FinTechLedger_EvictionTinylfuLru",
            163,
            3,
            1.75,
            85.6,
            "EvictionTinylfuLruZeroDowntime_count_min_sketch_Probe_032"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_033",
            "doorkeeper_filter_staffreview",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "EdgeSecurity_EvictionTinylfuLru",
            205,
            4,
            1.9,
            79.7,
            "EvictionTinylfuLruStaffReview_doorkeeper_filter_Probe_033"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_034",
            "hit_ratio_slope_edgeboundary",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "CorePlatform_EvictionTinylfuLru",
            190,
            5,
            2.05,
            71.0,
            "EvictionTinylfuLruEdgeBoundary_hit_ratio_slope_Probe_034"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_035",
            "scan_resistance_faultrecovery",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "AutonomousML_EvictionTinylfuLru",
            20,
            1,
            2.2,
            96.0,
            "EvictionTinylfuLruFaultRecovery_scan_resistance_Probe_035"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_036",
            "window_lru_shardrebalance",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "StreamIngest_EvictionTinylfuLru",
            38,
            2,
            1.0,
            96.0,
            "EvictionTinylfuLruShardRebalance_window_lru_Probe_036"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_037",
            "count_min_sketch_lockcontention",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "FinTechLedger_EvictionTinylfuLru",
            70,
            3,
            1.15,
            91.7,
            "EvictionTinylfuLruLockContention_count_min_sketch_Probe_037"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_038",
            "doorkeeper_filter_invariantaudit",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "EdgeSecurity_EvictionTinylfuLru",
            108,
            4,
            1.3,
            87.0,
            "EvictionTinylfuLruInvariantAudit_doorkeeper_filter_Probe_038"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_039",
            "hit_ratio_slope_failoverdrill",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "CorePlatform_EvictionTinylfuLru",
            150,
            5,
            1.45,
            81.1,
            "EvictionTinylfuLruFailoverDrill_hit_ratio_slope_Probe_039"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_040",
            "scan_resistance_productiontrace",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "AutonomousML_EvictionTinylfuLru",
            220,
            1,
            1.6,
            72.4,
            "EvictionTinylfuLruProductionTrace_scan_resistance_Probe_040"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_041",
            "window_lru_baseline",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "StreamIngest_EvictionTinylfuLru",
            50,
            2,
            1.75,
            91.0,
            "EvictionTinylfuLruBaseline_window_lru_Probe_041"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_042",
            "count_min_sketch_streamingload",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "FinTechLedger_EvictionTinylfuLru",
            68,
            3,
            1.9,
            96.0,
            "EvictionTinylfuLruStreamingLoad_count_min_sketch_Probe_042"
        ));
        return batch;
    }

    private static List<EvictionTinylfuLruScenarioSpec> loadPhaseThreeEntries() {
        List<EvictionTinylfuLruScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_043",
            "doorkeeper_filter_productiontrace",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "RealTimeAds_EvictionTinylfuLru",
            133,
            4,
            2.05,
            89.8,
            "EvictionTinylfuLruProductionTrace_doorkeeper_filter_Probe_043"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_044",
            "hit_ratio_slope_baseline",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "DistributedKV_EvictionTinylfuLru",
            175,
            5,
            2.2,
            83.9,
            "EvictionTinylfuLruBaseline_hit_ratio_slope_Probe_044"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_045",
            "scan_resistance_streamingload",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "CloudInfra_EvictionTinylfuLru",
            245,
            1,
            1.0,
            75.2,
            "EvictionTinylfuLruStreamingLoad_scan_resistance_Probe_045"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_046",
            "window_lru_scaleout",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "HyperScaleDB_EvictionTinylfuLru",
            75,
            2,
            1.15,
            93.8,
            "EvictionTinylfuLruScaleOut_window_lru_Probe_046"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_047",
            "count_min_sketch_latencybudget",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "DevProductivity_EvictionTinylfuLru",
            93,
            3,
            1.3,
            90.8,
            "EvictionTinylfuLruLatencyBudget_count_min_sketch_Probe_047"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_048",
            "doorkeeper_filter_memoryceiling",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "RealTimeAds_EvictionTinylfuLru",
            125,
            4,
            1.45,
            86.1,
            "EvictionTinylfuLruMemoryCeiling_doorkeeper_filter_Probe_048"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_049",
            "hit_ratio_slope_regressioncheck",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "DistributedKV_EvictionTinylfuLru",
            163,
            5,
            1.6,
            91.2,
            "EvictionTinylfuLruRegressionCheck_hit_ratio_slope_Probe_049"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_050",
            "scan_resistance_zerodowntime",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "CloudInfra_EvictionTinylfuLru",
            205,
            1,
            1.75,
            85.3,
            "EvictionTinylfuLruZeroDowntime_scan_resistance_Probe_050"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_051",
            "window_lru_staffreview",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "HyperScaleDB_EvictionTinylfuLru",
            190,
            2,
            1.9,
            76.6,
            "EvictionTinylfuLruStaffReview_window_lru_Probe_051"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_052",
            "count_min_sketch_edgeboundary",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "DevProductivity_EvictionTinylfuLru",
            20,
            3,
            2.05,
            95.2,
            "EvictionTinylfuLruEdgeBoundary_count_min_sketch_Probe_052"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_053",
            "doorkeeper_filter_faultrecovery",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "RealTimeAds_EvictionTinylfuLru",
            38,
            4,
            2.2,
            92.2,
            "EvictionTinylfuLruFaultRecovery_doorkeeper_filter_Probe_053"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_054",
            "hit_ratio_slope_shardrebalance",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "DistributedKV_EvictionTinylfuLru",
            70,
            5,
            1.0,
            87.5,
            "EvictionTinylfuLruShardRebalance_hit_ratio_slope_Probe_054"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_055",
            "scan_resistance_lockcontention",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "CloudInfra_EvictionTinylfuLru",
            108,
            1,
            1.15,
            82.8,
            "EvictionTinylfuLruLockContention_scan_resistance_Probe_055"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_056",
            "window_lru_invariantaudit",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "HyperScaleDB_EvictionTinylfuLru",
            150,
            2,
            1.3,
            86.7,
            "EvictionTinylfuLruInvariantAudit_window_lru_Probe_056"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_057",
            "count_min_sketch_failoverdrill",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "DevProductivity_EvictionTinylfuLru",
            220,
            3,
            1.45,
            78.0,
            "EvictionTinylfuLruFailoverDrill_count_min_sketch_Probe_057"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_058",
            "doorkeeper_filter_productiontrace",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "RealTimeAds_EvictionTinylfuLru",
            50,
            4,
            1.6,
            96.0,
            "EvictionTinylfuLruProductionTrace_doorkeeper_filter_Probe_058"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_059",
            "hit_ratio_slope_baseline",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "DistributedKV_EvictionTinylfuLru",
            68,
            5,
            1.75,
            93.6,
            "EvictionTinylfuLruBaseline_hit_ratio_slope_Probe_059"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_060",
            "scan_resistance_streamingload",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "CloudInfra_EvictionTinylfuLru",
            100,
            1,
            1.9,
            88.9,
            "EvictionTinylfuLruStreamingLoad_scan_resistance_Probe_060"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_061",
            "window_lru_scaleout",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "HyperScaleDB_EvictionTinylfuLru",
            138,
            2,
            2.05,
            84.2,
            "EvictionTinylfuLruScaleOut_window_lru_Probe_061"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_062",
            "count_min_sketch_latencybudget",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "DevProductivity_EvictionTinylfuLru",
            180,
            3,
            2.2,
            78.3,
            "EvictionTinylfuLruLatencyBudget_count_min_sketch_Probe_062"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_063",
            "doorkeeper_filter_memoryceiling",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "RealTimeAds_EvictionTinylfuLru",
            250,
            4,
            1.0,
            79.4,
            "EvictionTinylfuLruMemoryCeiling_doorkeeper_filter_Probe_063"
        ));
        return batch;
    }

    private static List<EvictionTinylfuLruScenarioSpec> loadPhaseFourEntries() {
        List<EvictionTinylfuLruScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_064",
            "hit_ratio_slope_scaleout",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "AutonomousML_EvictionTinylfuLru",
            93,
            5,
            1.15,
            96.0,
            "EvictionTinylfuLruScaleOut_hit_ratio_slope_Probe_064"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_065",
            "scan_resistance_latencybudget",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "StreamIngest_EvictionTinylfuLru",
            125,
            1,
            1.3,
            91.7,
            "EvictionTinylfuLruLatencyBudget_scan_resistance_Probe_065"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_066",
            "window_lru_memoryceiling",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "FinTechLedger_EvictionTinylfuLru",
            163,
            2,
            1.45,
            87.0,
            "EvictionTinylfuLruMemoryCeiling_window_lru_Probe_066"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_067",
            "count_min_sketch_regressioncheck",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "EdgeSecurity_EvictionTinylfuLru",
            205,
            3,
            1.6,
            81.1,
            "EvictionTinylfuLruRegressionCheck_count_min_sketch_Probe_067"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_068",
            "doorkeeper_filter_zerodowntime",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "CorePlatform_EvictionTinylfuLru",
            190,
            4,
            1.75,
            72.4,
            "EvictionTinylfuLruZeroDowntime_doorkeeper_filter_Probe_068"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_069",
            "hit_ratio_slope_staffreview",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "AutonomousML_EvictionTinylfuLru",
            20,
            5,
            1.9,
            91.0,
            "EvictionTinylfuLruStaffReview_hit_ratio_slope_Probe_069"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_070",
            "scan_resistance_edgeboundary",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "StreamIngest_EvictionTinylfuLru",
            38,
            1,
            2.05,
            96.0,
            "EvictionTinylfuLruEdgeBoundary_scan_resistance_Probe_070"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_071",
            "window_lru_faultrecovery",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "FinTechLedger_EvictionTinylfuLru",
            70,
            2,
            2.2,
            93.1,
            "EvictionTinylfuLruFaultRecovery_window_lru_Probe_071"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_072",
            "count_min_sketch_shardrebalance",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "EdgeSecurity_EvictionTinylfuLru",
            108,
            3,
            1.0,
            88.4,
            "EvictionTinylfuLruShardRebalance_count_min_sketch_Probe_072"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_073",
            "doorkeeper_filter_lockcontention",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "CorePlatform_EvictionTinylfuLru",
            150,
            4,
            1.15,
            82.5,
            "EvictionTinylfuLruLockContention_doorkeeper_filter_Probe_073"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_074",
            "hit_ratio_slope_invariantaudit",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "AutonomousML_EvictionTinylfuLru",
            220,
            5,
            1.3,
            73.8,
            "EvictionTinylfuLruInvariantAudit_hit_ratio_slope_Probe_074"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_075",
            "scan_resistance_failoverdrill",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "StreamIngest_EvictionTinylfuLru",
            50,
            1,
            1.45,
            92.4,
            "EvictionTinylfuLruFailoverDrill_scan_resistance_Probe_075"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_076",
            "window_lru_productiontrace",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "FinTechLedger_EvictionTinylfuLru",
            68,
            2,
            1.6,
            89.4,
            "EvictionTinylfuLruProductionTrace_window_lru_Probe_076"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_077",
            "count_min_sketch_baseline",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "EdgeSecurity_EvictionTinylfuLru",
            100,
            3,
            1.75,
            94.5,
            "EvictionTinylfuLruBaseline_count_min_sketch_Probe_077"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_078",
            "doorkeeper_filter_streamingload",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "CorePlatform_EvictionTinylfuLru",
            138,
            4,
            1.9,
            89.8,
            "EvictionTinylfuLruStreamingLoad_doorkeeper_filter_Probe_078"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_079",
            "hit_ratio_slope_scaleout",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "AutonomousML_EvictionTinylfuLru",
            180,
            5,
            2.05,
            83.9,
            "EvictionTinylfuLruScaleOut_hit_ratio_slope_Probe_079"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_080",
            "scan_resistance_latencybudget",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "StreamIngest_EvictionTinylfuLru",
            250,
            1,
            2.2,
            75.2,
            "EvictionTinylfuLruLatencyBudget_scan_resistance_Probe_080"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_081",
            "window_lru_memoryceiling",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "FinTechLedger_EvictionTinylfuLru",
            80,
            2,
            1.0,
            93.8,
            "EvictionTinylfuLruMemoryCeiling_window_lru_Probe_081"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_082",
            "count_min_sketch_regressioncheck",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "EdgeSecurity_EvictionTinylfuLru",
            98,
            3,
            1.15,
            90.8,
            "EvictionTinylfuLruRegressionCheck_count_min_sketch_Probe_082"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_083",
            "doorkeeper_filter_zerodowntime",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "CorePlatform_EvictionTinylfuLru",
            130,
            4,
            1.3,
            86.1,
            "EvictionTinylfuLruZeroDowntime_doorkeeper_filter_Probe_083"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_084",
            "hit_ratio_slope_staffreview",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "AutonomousML_EvictionTinylfuLru",
            168,
            5,
            1.45,
            91.2,
            "EvictionTinylfuLruStaffReview_hit_ratio_slope_Probe_084"
        ));
        return batch;
    }

    private static List<EvictionTinylfuLruScenarioSpec> loadPhaseFiveEntries() {
        List<EvictionTinylfuLruScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_085",
            "scan_resistance_regressioncheck",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "HyperScaleDB_EvictionTinylfuLru",
            190,
            1,
            1.6,
            78.0,
            "EvictionTinylfuLruRegressionCheck_scan_resistance_Probe_085"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_086",
            "window_lru_zerodowntime",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "DevProductivity_EvictionTinylfuLru",
            20,
            2,
            1.75,
            96.0,
            "EvictionTinylfuLruZeroDowntime_window_lru_Probe_086"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_087",
            "count_min_sketch_staffreview",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "RealTimeAds_EvictionTinylfuLru",
            38,
            3,
            1.9,
            93.6,
            "EvictionTinylfuLruStaffReview_count_min_sketch_Probe_087"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_088",
            "doorkeeper_filter_edgeboundary",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "DistributedKV_EvictionTinylfuLru",
            70,
            4,
            2.05,
            88.9,
            "EvictionTinylfuLruEdgeBoundary_doorkeeper_filter_Probe_088"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_089",
            "hit_ratio_slope_faultrecovery",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "CloudInfra_EvictionTinylfuLru",
            108,
            5,
            2.2,
            84.2,
            "EvictionTinylfuLruFaultRecovery_hit_ratio_slope_Probe_089"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_090",
            "scan_resistance_shardrebalance",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "HyperScaleDB_EvictionTinylfuLru",
            150,
            1,
            1.0,
            78.3,
            "EvictionTinylfuLruShardRebalance_scan_resistance_Probe_090"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_091",
            "window_lru_lockcontention",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "DevProductivity_EvictionTinylfuLru",
            220,
            2,
            1.15,
            79.4,
            "EvictionTinylfuLruLockContention_window_lru_Probe_091"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_092",
            "count_min_sketch_invariantaudit",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "RealTimeAds_EvictionTinylfuLru",
            50,
            3,
            1.3,
            96.0,
            "EvictionTinylfuLruInvariantAudit_count_min_sketch_Probe_092"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_093",
            "doorkeeper_filter_failoverdrill",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "DistributedKV_EvictionTinylfuLru",
            68,
            4,
            1.45,
            95.0,
            "EvictionTinylfuLruFailoverDrill_doorkeeper_filter_Probe_093"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_094",
            "hit_ratio_slope_productiontrace",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "CloudInfra_EvictionTinylfuLru",
            100,
            5,
            1.6,
            90.3,
            "EvictionTinylfuLruProductionTrace_hit_ratio_slope_Probe_094"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_095",
            "scan_resistance_baseline",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "HyperScaleDB_EvictionTinylfuLru",
            138,
            1,
            1.75,
            85.6,
            "EvictionTinylfuLruBaseline_scan_resistance_Probe_095"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_096",
            "window_lru_streamingload",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "DevProductivity_EvictionTinylfuLru",
            180,
            2,
            1.9,
            79.7,
            "EvictionTinylfuLruStreamingLoad_window_lru_Probe_096"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_097",
            "count_min_sketch_scaleout",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "RealTimeAds_EvictionTinylfuLru",
            250,
            3,
            2.05,
            71.0,
            "EvictionTinylfuLruScaleOut_count_min_sketch_Probe_097"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_098",
            "doorkeeper_filter_latencybudget",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "DistributedKV_EvictionTinylfuLru",
            80,
            4,
            2.2,
            96.0,
            "EvictionTinylfuLruLatencyBudget_doorkeeper_filter_Probe_098"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_099",
            "hit_ratio_slope_memoryceiling",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "CloudInfra_EvictionTinylfuLru",
            98,
            5,
            1.0,
            96.0,
            "EvictionTinylfuLruMemoryCeiling_hit_ratio_slope_Probe_099"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_100",
            "scan_resistance_regressioncheck",
            "O_N_LINEAR_EVICTIONTINYLFULRU",
            "HyperScaleDB_EvictionTinylfuLru",
            130,
            1,
            1.15,
            91.7,
            "EvictionTinylfuLruRegressionCheck_scan_resistance_Probe_100"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_window_lru_101",
            "window_lru_zerodowntime",
            "O_N_LOG_N_EVICTIONTINYLFULRU",
            "DevProductivity_EvictionTinylfuLru",
            168,
            2,
            1.3,
            87.0,
            "EvictionTinylfuLruZeroDowntime_window_lru_Probe_101"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_count_min_sketch_102",
            "count_min_sketch_staffreview",
            "O_N_SQRT_N_EVICTIONTINYLFULRU",
            "RealTimeAds_EvictionTinylfuLru",
            125,
            3,
            1.45,
            81.1,
            "EvictionTinylfuLruStaffReview_count_min_sketch_Probe_102"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_doorkeeper_filter_103",
            "doorkeeper_filter_edgeboundary",
            "O_N_2_QUAD_EVICTIONTINYLFULRU",
            "DistributedKV_EvictionTinylfuLru",
            195,
            4,
            1.6,
            72.4,
            "EvictionTinylfuLruEdgeBoundary_doorkeeper_filter_Probe_103"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_hit_ratio_slope_104",
            "hit_ratio_slope_faultrecovery",
            "O_1_CONST_EVICTIONTINYLFULRU",
            "CloudInfra_EvictionTinylfuLru",
            25,
            5,
            1.75,
            91.0,
            "EvictionTinylfuLruFaultRecovery_hit_ratio_slope_Probe_104"
        ));
        batch.add(new EvictionTinylfuLruScenarioSpec(
            "eviction_tinylfu_lru_scan_resistance_105",
            "scan_resistance_shardrebalance",
            "O_LOG_N_EVICTIONTINYLFULRU",
            "HyperScaleDB_EvictionTinylfuLru",
            43,
            1,
            1.9,
            96.0,
            "EvictionTinylfuLruShardRebalance_scan_resistance_Probe_105"
        ));
        return batch;
    }

    public double computeEvictionTinylfuLruWindowLruMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for EvictionTinylfuLru.window_lru");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeEvictionTinylfuLruCountMinSketchMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for EvictionTinylfuLru.count_min_sketch");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeEvictionTinylfuLruDoorkeeperFilterMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for EvictionTinylfuLru.doorkeeper_filter");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeEvictionTinylfuLruHitRatioSlopeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for EvictionTinylfuLru.hit_ratio_slope");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeEvictionTinylfuLruScanResistanceMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for EvictionTinylfuLru.scan_resistance");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
