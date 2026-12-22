package com.skillforge.curriculum.distributedcache;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CacheStampedeGuardCurriculumModule {

    public record CacheStampedeGuardScenarioSpec(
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

    public record CacheStampedeGuardEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<CacheStampedeGuardScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, CacheStampedeGuardScenarioSpec> registryIndex = new LinkedHashMap<>();

    public CacheStampedeGuardCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<CacheStampedeGuardScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public CacheStampedeGuardEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<CacheStampedeGuardScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new CacheStampedeGuardEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<CacheStampedeGuardScenarioSpec> loadPhaseOneEntries() {
        List<CacheStampedeGuardScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_001",
            "singleflight_mux_edgeboundary",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "CloudInfra_CacheStampedeGuard",
            33,
            2,
            1.15,
            96.0,
            "CacheStampedeGuardEdgeBoundary_singleflight_mux_Probe_001"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_002",
            "probabilistic_xfetch_faultrecovery",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "HyperScaleDB_CacheStampedeGuard",
            65,
            3,
            1.3,
            91.7,
            "CacheStampedeGuardFaultRecovery_probabilistic_xfetch_Probe_002"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_003",
            "lease_token_shardrebalance",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "DevProductivity_CacheStampedeGuard",
            103,
            4,
            1.45,
            87.0,
            "CacheStampedeGuardShardRebalance_lease_token_Probe_003"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_004",
            "negative_cache_lockcontention",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "RealTimeAds_CacheStampedeGuard",
            145,
            5,
            1.6,
            81.1,
            "CacheStampedeGuardLockContention_negative_cache_Probe_004"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_005",
            "hot_key_mirror_invariantaudit",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "DistributedKV_CacheStampedeGuard",
            215,
            1,
            1.75,
            72.4,
            "CacheStampedeGuardInvariantAudit_hot_key_mirror_Probe_005"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_006",
            "singleflight_mux_failoverdrill",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "CloudInfra_CacheStampedeGuard",
            45,
            2,
            1.9,
            91.0,
            "CacheStampedeGuardFailoverDrill_singleflight_mux_Probe_006"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_007",
            "probabilistic_xfetch_productiontrace",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "HyperScaleDB_CacheStampedeGuard",
            63,
            3,
            2.05,
            96.0,
            "CacheStampedeGuardProductionTrace_probabilistic_xfetch_Probe_007"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_008",
            "lease_token_baseline",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "DevProductivity_CacheStampedeGuard",
            95,
            4,
            2.2,
            93.1,
            "CacheStampedeGuardBaseline_lease_token_Probe_008"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_009",
            "negative_cache_streamingload",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "RealTimeAds_CacheStampedeGuard",
            133,
            5,
            1.0,
            88.4,
            "CacheStampedeGuardStreamingLoad_negative_cache_Probe_009"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_010",
            "hot_key_mirror_scaleout",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "DistributedKV_CacheStampedeGuard",
            175,
            1,
            1.15,
            82.5,
            "CacheStampedeGuardScaleOut_hot_key_mirror_Probe_010"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_011",
            "singleflight_mux_latencybudget",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "CloudInfra_CacheStampedeGuard",
            245,
            2,
            1.3,
            73.8,
            "CacheStampedeGuardLatencyBudget_singleflight_mux_Probe_011"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_012",
            "probabilistic_xfetch_memoryceiling",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "HyperScaleDB_CacheStampedeGuard",
            75,
            3,
            1.45,
            92.4,
            "CacheStampedeGuardMemoryCeiling_probabilistic_xfetch_Probe_012"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_013",
            "lease_token_regressioncheck",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "DevProductivity_CacheStampedeGuard",
            93,
            4,
            1.6,
            89.4,
            "CacheStampedeGuardRegressionCheck_lease_token_Probe_013"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_014",
            "negative_cache_zerodowntime",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "RealTimeAds_CacheStampedeGuard",
            125,
            5,
            1.75,
            94.5,
            "CacheStampedeGuardZeroDowntime_negative_cache_Probe_014"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_015",
            "hot_key_mirror_staffreview",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "DistributedKV_CacheStampedeGuard",
            163,
            1,
            1.9,
            89.8,
            "CacheStampedeGuardStaffReview_hot_key_mirror_Probe_015"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_016",
            "singleflight_mux_edgeboundary",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "CloudInfra_CacheStampedeGuard",
            205,
            2,
            2.05,
            83.9,
            "CacheStampedeGuardEdgeBoundary_singleflight_mux_Probe_016"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_017",
            "probabilistic_xfetch_faultrecovery",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "HyperScaleDB_CacheStampedeGuard",
            190,
            3,
            2.2,
            75.2,
            "CacheStampedeGuardFaultRecovery_probabilistic_xfetch_Probe_017"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_018",
            "lease_token_shardrebalance",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "DevProductivity_CacheStampedeGuard",
            20,
            4,
            1.0,
            93.8,
            "CacheStampedeGuardShardRebalance_lease_token_Probe_018"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_019",
            "negative_cache_lockcontention",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "RealTimeAds_CacheStampedeGuard",
            38,
            5,
            1.15,
            90.8,
            "CacheStampedeGuardLockContention_negative_cache_Probe_019"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_020",
            "hot_key_mirror_invariantaudit",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "DistributedKV_CacheStampedeGuard",
            70,
            1,
            1.3,
            86.1,
            "CacheStampedeGuardInvariantAudit_hot_key_mirror_Probe_020"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_021",
            "singleflight_mux_failoverdrill",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "CloudInfra_CacheStampedeGuard",
            108,
            2,
            1.45,
            91.2,
            "CacheStampedeGuardFailoverDrill_singleflight_mux_Probe_021"
        ));
        return batch;
    }

    private static List<CacheStampedeGuardScenarioSpec> loadPhaseTwoEntries() {
        List<CacheStampedeGuardScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_022",
            "probabilistic_xfetch_lockcontention",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "FinTechLedger_CacheStampedeGuard",
            215,
            3,
            1.6,
            78.0,
            "CacheStampedeGuardLockContention_probabilistic_xfetch_Probe_022"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_023",
            "lease_token_invariantaudit",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "EdgeSecurity_CacheStampedeGuard",
            45,
            4,
            1.75,
            96.0,
            "CacheStampedeGuardInvariantAudit_lease_token_Probe_023"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_024",
            "negative_cache_failoverdrill",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "CorePlatform_CacheStampedeGuard",
            63,
            5,
            1.9,
            93.6,
            "CacheStampedeGuardFailoverDrill_negative_cache_Probe_024"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_025",
            "hot_key_mirror_productiontrace",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "AutonomousML_CacheStampedeGuard",
            95,
            1,
            2.05,
            88.9,
            "CacheStampedeGuardProductionTrace_hot_key_mirror_Probe_025"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_026",
            "singleflight_mux_baseline",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "StreamIngest_CacheStampedeGuard",
            133,
            2,
            2.2,
            84.2,
            "CacheStampedeGuardBaseline_singleflight_mux_Probe_026"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_027",
            "probabilistic_xfetch_streamingload",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "FinTechLedger_CacheStampedeGuard",
            175,
            3,
            1.0,
            78.3,
            "CacheStampedeGuardStreamingLoad_probabilistic_xfetch_Probe_027"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_028",
            "lease_token_scaleout",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "EdgeSecurity_CacheStampedeGuard",
            245,
            4,
            1.15,
            79.4,
            "CacheStampedeGuardScaleOut_lease_token_Probe_028"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_029",
            "negative_cache_latencybudget",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "CorePlatform_CacheStampedeGuard",
            75,
            5,
            1.3,
            96.0,
            "CacheStampedeGuardLatencyBudget_negative_cache_Probe_029"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_030",
            "hot_key_mirror_memoryceiling",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "AutonomousML_CacheStampedeGuard",
            93,
            1,
            1.45,
            95.0,
            "CacheStampedeGuardMemoryCeiling_hot_key_mirror_Probe_030"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_031",
            "singleflight_mux_regressioncheck",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "StreamIngest_CacheStampedeGuard",
            125,
            2,
            1.6,
            90.3,
            "CacheStampedeGuardRegressionCheck_singleflight_mux_Probe_031"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_032",
            "probabilistic_xfetch_zerodowntime",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "FinTechLedger_CacheStampedeGuard",
            163,
            3,
            1.75,
            85.6,
            "CacheStampedeGuardZeroDowntime_probabilistic_xfetch_Probe_032"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_033",
            "lease_token_staffreview",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "EdgeSecurity_CacheStampedeGuard",
            205,
            4,
            1.9,
            79.7,
            "CacheStampedeGuardStaffReview_lease_token_Probe_033"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_034",
            "negative_cache_edgeboundary",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "CorePlatform_CacheStampedeGuard",
            190,
            5,
            2.05,
            71.0,
            "CacheStampedeGuardEdgeBoundary_negative_cache_Probe_034"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_035",
            "hot_key_mirror_faultrecovery",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "AutonomousML_CacheStampedeGuard",
            20,
            1,
            2.2,
            96.0,
            "CacheStampedeGuardFaultRecovery_hot_key_mirror_Probe_035"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_036",
            "singleflight_mux_shardrebalance",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "StreamIngest_CacheStampedeGuard",
            38,
            2,
            1.0,
            96.0,
            "CacheStampedeGuardShardRebalance_singleflight_mux_Probe_036"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_037",
            "probabilistic_xfetch_lockcontention",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "FinTechLedger_CacheStampedeGuard",
            70,
            3,
            1.15,
            91.7,
            "CacheStampedeGuardLockContention_probabilistic_xfetch_Probe_037"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_038",
            "lease_token_invariantaudit",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "EdgeSecurity_CacheStampedeGuard",
            108,
            4,
            1.3,
            87.0,
            "CacheStampedeGuardInvariantAudit_lease_token_Probe_038"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_039",
            "negative_cache_failoverdrill",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "CorePlatform_CacheStampedeGuard",
            150,
            5,
            1.45,
            81.1,
            "CacheStampedeGuardFailoverDrill_negative_cache_Probe_039"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_040",
            "hot_key_mirror_productiontrace",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "AutonomousML_CacheStampedeGuard",
            220,
            1,
            1.6,
            72.4,
            "CacheStampedeGuardProductionTrace_hot_key_mirror_Probe_040"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_041",
            "singleflight_mux_baseline",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "StreamIngest_CacheStampedeGuard",
            50,
            2,
            1.75,
            91.0,
            "CacheStampedeGuardBaseline_singleflight_mux_Probe_041"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_042",
            "probabilistic_xfetch_streamingload",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "FinTechLedger_CacheStampedeGuard",
            68,
            3,
            1.9,
            96.0,
            "CacheStampedeGuardStreamingLoad_probabilistic_xfetch_Probe_042"
        ));
        return batch;
    }

    private static List<CacheStampedeGuardScenarioSpec> loadPhaseThreeEntries() {
        List<CacheStampedeGuardScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_043",
            "lease_token_productiontrace",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "RealTimeAds_CacheStampedeGuard",
            133,
            4,
            2.05,
            89.8,
            "CacheStampedeGuardProductionTrace_lease_token_Probe_043"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_044",
            "negative_cache_baseline",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "DistributedKV_CacheStampedeGuard",
            175,
            5,
            2.2,
            83.9,
            "CacheStampedeGuardBaseline_negative_cache_Probe_044"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_045",
            "hot_key_mirror_streamingload",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "CloudInfra_CacheStampedeGuard",
            245,
            1,
            1.0,
            75.2,
            "CacheStampedeGuardStreamingLoad_hot_key_mirror_Probe_045"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_046",
            "singleflight_mux_scaleout",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "HyperScaleDB_CacheStampedeGuard",
            75,
            2,
            1.15,
            93.8,
            "CacheStampedeGuardScaleOut_singleflight_mux_Probe_046"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_047",
            "probabilistic_xfetch_latencybudget",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "DevProductivity_CacheStampedeGuard",
            93,
            3,
            1.3,
            90.8,
            "CacheStampedeGuardLatencyBudget_probabilistic_xfetch_Probe_047"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_048",
            "lease_token_memoryceiling",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "RealTimeAds_CacheStampedeGuard",
            125,
            4,
            1.45,
            86.1,
            "CacheStampedeGuardMemoryCeiling_lease_token_Probe_048"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_049",
            "negative_cache_regressioncheck",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "DistributedKV_CacheStampedeGuard",
            163,
            5,
            1.6,
            91.2,
            "CacheStampedeGuardRegressionCheck_negative_cache_Probe_049"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_050",
            "hot_key_mirror_zerodowntime",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "CloudInfra_CacheStampedeGuard",
            205,
            1,
            1.75,
            85.3,
            "CacheStampedeGuardZeroDowntime_hot_key_mirror_Probe_050"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_051",
            "singleflight_mux_staffreview",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "HyperScaleDB_CacheStampedeGuard",
            190,
            2,
            1.9,
            76.6,
            "CacheStampedeGuardStaffReview_singleflight_mux_Probe_051"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_052",
            "probabilistic_xfetch_edgeboundary",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "DevProductivity_CacheStampedeGuard",
            20,
            3,
            2.05,
            95.2,
            "CacheStampedeGuardEdgeBoundary_probabilistic_xfetch_Probe_052"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_053",
            "lease_token_faultrecovery",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "RealTimeAds_CacheStampedeGuard",
            38,
            4,
            2.2,
            92.2,
            "CacheStampedeGuardFaultRecovery_lease_token_Probe_053"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_054",
            "negative_cache_shardrebalance",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "DistributedKV_CacheStampedeGuard",
            70,
            5,
            1.0,
            87.5,
            "CacheStampedeGuardShardRebalance_negative_cache_Probe_054"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_055",
            "hot_key_mirror_lockcontention",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "CloudInfra_CacheStampedeGuard",
            108,
            1,
            1.15,
            82.8,
            "CacheStampedeGuardLockContention_hot_key_mirror_Probe_055"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_056",
            "singleflight_mux_invariantaudit",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "HyperScaleDB_CacheStampedeGuard",
            150,
            2,
            1.3,
            86.7,
            "CacheStampedeGuardInvariantAudit_singleflight_mux_Probe_056"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_057",
            "probabilistic_xfetch_failoverdrill",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "DevProductivity_CacheStampedeGuard",
            220,
            3,
            1.45,
            78.0,
            "CacheStampedeGuardFailoverDrill_probabilistic_xfetch_Probe_057"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_058",
            "lease_token_productiontrace",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "RealTimeAds_CacheStampedeGuard",
            50,
            4,
            1.6,
            96.0,
            "CacheStampedeGuardProductionTrace_lease_token_Probe_058"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_059",
            "negative_cache_baseline",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "DistributedKV_CacheStampedeGuard",
            68,
            5,
            1.75,
            93.6,
            "CacheStampedeGuardBaseline_negative_cache_Probe_059"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_060",
            "hot_key_mirror_streamingload",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "CloudInfra_CacheStampedeGuard",
            100,
            1,
            1.9,
            88.9,
            "CacheStampedeGuardStreamingLoad_hot_key_mirror_Probe_060"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_061",
            "singleflight_mux_scaleout",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "HyperScaleDB_CacheStampedeGuard",
            138,
            2,
            2.05,
            84.2,
            "CacheStampedeGuardScaleOut_singleflight_mux_Probe_061"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_062",
            "probabilistic_xfetch_latencybudget",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "DevProductivity_CacheStampedeGuard",
            180,
            3,
            2.2,
            78.3,
            "CacheStampedeGuardLatencyBudget_probabilistic_xfetch_Probe_062"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_063",
            "lease_token_memoryceiling",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "RealTimeAds_CacheStampedeGuard",
            250,
            4,
            1.0,
            79.4,
            "CacheStampedeGuardMemoryCeiling_lease_token_Probe_063"
        ));
        return batch;
    }

    private static List<CacheStampedeGuardScenarioSpec> loadPhaseFourEntries() {
        List<CacheStampedeGuardScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_064",
            "negative_cache_scaleout",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "AutonomousML_CacheStampedeGuard",
            93,
            5,
            1.15,
            96.0,
            "CacheStampedeGuardScaleOut_negative_cache_Probe_064"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_065",
            "hot_key_mirror_latencybudget",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "StreamIngest_CacheStampedeGuard",
            125,
            1,
            1.3,
            91.7,
            "CacheStampedeGuardLatencyBudget_hot_key_mirror_Probe_065"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_066",
            "singleflight_mux_memoryceiling",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "FinTechLedger_CacheStampedeGuard",
            163,
            2,
            1.45,
            87.0,
            "CacheStampedeGuardMemoryCeiling_singleflight_mux_Probe_066"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_067",
            "probabilistic_xfetch_regressioncheck",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "EdgeSecurity_CacheStampedeGuard",
            205,
            3,
            1.6,
            81.1,
            "CacheStampedeGuardRegressionCheck_probabilistic_xfetch_Probe_067"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_068",
            "lease_token_zerodowntime",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "CorePlatform_CacheStampedeGuard",
            190,
            4,
            1.75,
            72.4,
            "CacheStampedeGuardZeroDowntime_lease_token_Probe_068"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_069",
            "negative_cache_staffreview",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "AutonomousML_CacheStampedeGuard",
            20,
            5,
            1.9,
            91.0,
            "CacheStampedeGuardStaffReview_negative_cache_Probe_069"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_070",
            "hot_key_mirror_edgeboundary",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "StreamIngest_CacheStampedeGuard",
            38,
            1,
            2.05,
            96.0,
            "CacheStampedeGuardEdgeBoundary_hot_key_mirror_Probe_070"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_071",
            "singleflight_mux_faultrecovery",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "FinTechLedger_CacheStampedeGuard",
            70,
            2,
            2.2,
            93.1,
            "CacheStampedeGuardFaultRecovery_singleflight_mux_Probe_071"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_072",
            "probabilistic_xfetch_shardrebalance",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "EdgeSecurity_CacheStampedeGuard",
            108,
            3,
            1.0,
            88.4,
            "CacheStampedeGuardShardRebalance_probabilistic_xfetch_Probe_072"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_073",
            "lease_token_lockcontention",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "CorePlatform_CacheStampedeGuard",
            150,
            4,
            1.15,
            82.5,
            "CacheStampedeGuardLockContention_lease_token_Probe_073"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_074",
            "negative_cache_invariantaudit",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "AutonomousML_CacheStampedeGuard",
            220,
            5,
            1.3,
            73.8,
            "CacheStampedeGuardInvariantAudit_negative_cache_Probe_074"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_075",
            "hot_key_mirror_failoverdrill",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "StreamIngest_CacheStampedeGuard",
            50,
            1,
            1.45,
            92.4,
            "CacheStampedeGuardFailoverDrill_hot_key_mirror_Probe_075"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_076",
            "singleflight_mux_productiontrace",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "FinTechLedger_CacheStampedeGuard",
            68,
            2,
            1.6,
            89.4,
            "CacheStampedeGuardProductionTrace_singleflight_mux_Probe_076"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_077",
            "probabilistic_xfetch_baseline",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "EdgeSecurity_CacheStampedeGuard",
            100,
            3,
            1.75,
            94.5,
            "CacheStampedeGuardBaseline_probabilistic_xfetch_Probe_077"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_078",
            "lease_token_streamingload",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "CorePlatform_CacheStampedeGuard",
            138,
            4,
            1.9,
            89.8,
            "CacheStampedeGuardStreamingLoad_lease_token_Probe_078"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_079",
            "negative_cache_scaleout",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "AutonomousML_CacheStampedeGuard",
            180,
            5,
            2.05,
            83.9,
            "CacheStampedeGuardScaleOut_negative_cache_Probe_079"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_080",
            "hot_key_mirror_latencybudget",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "StreamIngest_CacheStampedeGuard",
            250,
            1,
            2.2,
            75.2,
            "CacheStampedeGuardLatencyBudget_hot_key_mirror_Probe_080"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_081",
            "singleflight_mux_memoryceiling",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "FinTechLedger_CacheStampedeGuard",
            80,
            2,
            1.0,
            93.8,
            "CacheStampedeGuardMemoryCeiling_singleflight_mux_Probe_081"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_082",
            "probabilistic_xfetch_regressioncheck",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "EdgeSecurity_CacheStampedeGuard",
            98,
            3,
            1.15,
            90.8,
            "CacheStampedeGuardRegressionCheck_probabilistic_xfetch_Probe_082"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_083",
            "lease_token_zerodowntime",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "CorePlatform_CacheStampedeGuard",
            130,
            4,
            1.3,
            86.1,
            "CacheStampedeGuardZeroDowntime_lease_token_Probe_083"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_084",
            "negative_cache_staffreview",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "AutonomousML_CacheStampedeGuard",
            168,
            5,
            1.45,
            91.2,
            "CacheStampedeGuardStaffReview_negative_cache_Probe_084"
        ));
        return batch;
    }

    private static List<CacheStampedeGuardScenarioSpec> loadPhaseFiveEntries() {
        List<CacheStampedeGuardScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_085",
            "hot_key_mirror_regressioncheck",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "HyperScaleDB_CacheStampedeGuard",
            190,
            1,
            1.6,
            78.0,
            "CacheStampedeGuardRegressionCheck_hot_key_mirror_Probe_085"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_086",
            "singleflight_mux_zerodowntime",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "DevProductivity_CacheStampedeGuard",
            20,
            2,
            1.75,
            96.0,
            "CacheStampedeGuardZeroDowntime_singleflight_mux_Probe_086"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_087",
            "probabilistic_xfetch_staffreview",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "RealTimeAds_CacheStampedeGuard",
            38,
            3,
            1.9,
            93.6,
            "CacheStampedeGuardStaffReview_probabilistic_xfetch_Probe_087"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_088",
            "lease_token_edgeboundary",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "DistributedKV_CacheStampedeGuard",
            70,
            4,
            2.05,
            88.9,
            "CacheStampedeGuardEdgeBoundary_lease_token_Probe_088"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_089",
            "negative_cache_faultrecovery",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "CloudInfra_CacheStampedeGuard",
            108,
            5,
            2.2,
            84.2,
            "CacheStampedeGuardFaultRecovery_negative_cache_Probe_089"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_090",
            "hot_key_mirror_shardrebalance",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "HyperScaleDB_CacheStampedeGuard",
            150,
            1,
            1.0,
            78.3,
            "CacheStampedeGuardShardRebalance_hot_key_mirror_Probe_090"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_091",
            "singleflight_mux_lockcontention",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "DevProductivity_CacheStampedeGuard",
            220,
            2,
            1.15,
            79.4,
            "CacheStampedeGuardLockContention_singleflight_mux_Probe_091"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_092",
            "probabilistic_xfetch_invariantaudit",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "RealTimeAds_CacheStampedeGuard",
            50,
            3,
            1.3,
            96.0,
            "CacheStampedeGuardInvariantAudit_probabilistic_xfetch_Probe_092"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_093",
            "lease_token_failoverdrill",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "DistributedKV_CacheStampedeGuard",
            68,
            4,
            1.45,
            95.0,
            "CacheStampedeGuardFailoverDrill_lease_token_Probe_093"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_094",
            "negative_cache_productiontrace",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "CloudInfra_CacheStampedeGuard",
            100,
            5,
            1.6,
            90.3,
            "CacheStampedeGuardProductionTrace_negative_cache_Probe_094"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_095",
            "hot_key_mirror_baseline",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "HyperScaleDB_CacheStampedeGuard",
            138,
            1,
            1.75,
            85.6,
            "CacheStampedeGuardBaseline_hot_key_mirror_Probe_095"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_096",
            "singleflight_mux_streamingload",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "DevProductivity_CacheStampedeGuard",
            180,
            2,
            1.9,
            79.7,
            "CacheStampedeGuardStreamingLoad_singleflight_mux_Probe_096"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_097",
            "probabilistic_xfetch_scaleout",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "RealTimeAds_CacheStampedeGuard",
            250,
            3,
            2.05,
            71.0,
            "CacheStampedeGuardScaleOut_probabilistic_xfetch_Probe_097"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_098",
            "lease_token_latencybudget",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "DistributedKV_CacheStampedeGuard",
            80,
            4,
            2.2,
            96.0,
            "CacheStampedeGuardLatencyBudget_lease_token_Probe_098"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_099",
            "negative_cache_memoryceiling",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "CloudInfra_CacheStampedeGuard",
            98,
            5,
            1.0,
            96.0,
            "CacheStampedeGuardMemoryCeiling_negative_cache_Probe_099"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_100",
            "hot_key_mirror_regressioncheck",
            "O_N_LINEAR_CACHESTAMPEDEGUARD",
            "HyperScaleDB_CacheStampedeGuard",
            130,
            1,
            1.15,
            91.7,
            "CacheStampedeGuardRegressionCheck_hot_key_mirror_Probe_100"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_singleflight_mux_101",
            "singleflight_mux_zerodowntime",
            "O_N_LOG_N_CACHESTAMPEDEGUARD",
            "DevProductivity_CacheStampedeGuard",
            168,
            2,
            1.3,
            87.0,
            "CacheStampedeGuardZeroDowntime_singleflight_mux_Probe_101"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_probabilistic_xfetch_102",
            "probabilistic_xfetch_staffreview",
            "O_N_SQRT_N_CACHESTAMPEDEGUARD",
            "RealTimeAds_CacheStampedeGuard",
            125,
            3,
            1.45,
            81.1,
            "CacheStampedeGuardStaffReview_probabilistic_xfetch_Probe_102"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_lease_token_103",
            "lease_token_edgeboundary",
            "O_N_2_QUAD_CACHESTAMPEDEGUARD",
            "DistributedKV_CacheStampedeGuard",
            195,
            4,
            1.6,
            72.4,
            "CacheStampedeGuardEdgeBoundary_lease_token_Probe_103"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_negative_cache_104",
            "negative_cache_faultrecovery",
            "O_1_CONST_CACHESTAMPEDEGUARD",
            "CloudInfra_CacheStampedeGuard",
            25,
            5,
            1.75,
            91.0,
            "CacheStampedeGuardFaultRecovery_negative_cache_Probe_104"
        ));
        batch.add(new CacheStampedeGuardScenarioSpec(
            "cache_stampede_guard_hot_key_mirror_105",
            "hot_key_mirror_shardrebalance",
            "O_LOG_N_CACHESTAMPEDEGUARD",
            "HyperScaleDB_CacheStampedeGuard",
            43,
            1,
            1.9,
            96.0,
            "CacheStampedeGuardShardRebalance_hot_key_mirror_Probe_105"
        ));
        return batch;
    }

    public double computeCacheStampedeGuardSingleflightMuxMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CacheStampedeGuard.singleflight_mux");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCacheStampedeGuardProbabilisticXfetchMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CacheStampedeGuard.probabilistic_xfetch");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCacheStampedeGuardLeaseTokenMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CacheStampedeGuard.lease_token");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCacheStampedeGuardNegativeCacheMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CacheStampedeGuard.negative_cache");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCacheStampedeGuardHotKeyMirrorMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CacheStampedeGuard.hot_key_mirror");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
