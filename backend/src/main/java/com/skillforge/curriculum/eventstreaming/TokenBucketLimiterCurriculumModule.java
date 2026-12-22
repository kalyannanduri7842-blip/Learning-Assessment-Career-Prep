package com.skillforge.curriculum.eventstreaming;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TokenBucketLimiterCurriculumModule {

    public record TokenBucketLimiterScenarioSpec(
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

    public record TokenBucketLimiterEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<TokenBucketLimiterScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, TokenBucketLimiterScenarioSpec> registryIndex = new LinkedHashMap<>();

    public TokenBucketLimiterCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<TokenBucketLimiterScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public TokenBucketLimiterEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<TokenBucketLimiterScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new TokenBucketLimiterEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<TokenBucketLimiterScenarioSpec> loadPhaseOneEntries() {
        List<TokenBucketLimiterScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_001",
            "sliding_log_redis_edgeboundary",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "CloudInfra_TokenBucketLimiter",
            33,
            2,
            1.15,
            96.0,
            "TokenBucketLimiterEdgeBoundary_sliding_log_redis_Probe_001"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_002",
            "leaky_bucket_smooth_faultrecovery",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "HyperScaleDB_TokenBucketLimiter",
            65,
            3,
            1.3,
            91.7,
            "TokenBucketLimiterFaultRecovery_leaky_bucket_smooth_Probe_002"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_003",
            "burst_refill_shardrebalance",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "DevProductivity_TokenBucketLimiter",
            103,
            4,
            1.45,
            87.0,
            "TokenBucketLimiterShardRebalance_burst_refill_Probe_003"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_004",
            "tenant_fair_quota_lockcontention",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "RealTimeAds_TokenBucketLimiter",
            145,
            5,
            1.6,
            81.1,
            "TokenBucketLimiterLockContention_tenant_fair_quota_Probe_004"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_005",
            "hedged_retry_invariantaudit",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "DistributedKV_TokenBucketLimiter",
            215,
            1,
            1.75,
            72.4,
            "TokenBucketLimiterInvariantAudit_hedged_retry_Probe_005"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_006",
            "sliding_log_redis_failoverdrill",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "CloudInfra_TokenBucketLimiter",
            45,
            2,
            1.9,
            91.0,
            "TokenBucketLimiterFailoverDrill_sliding_log_redis_Probe_006"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_007",
            "leaky_bucket_smooth_productiontrace",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "HyperScaleDB_TokenBucketLimiter",
            63,
            3,
            2.05,
            96.0,
            "TokenBucketLimiterProductionTrace_leaky_bucket_smooth_Probe_007"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_008",
            "burst_refill_baseline",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "DevProductivity_TokenBucketLimiter",
            95,
            4,
            2.2,
            93.1,
            "TokenBucketLimiterBaseline_burst_refill_Probe_008"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_009",
            "tenant_fair_quota_streamingload",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "RealTimeAds_TokenBucketLimiter",
            133,
            5,
            1.0,
            88.4,
            "TokenBucketLimiterStreamingLoad_tenant_fair_quota_Probe_009"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_010",
            "hedged_retry_scaleout",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "DistributedKV_TokenBucketLimiter",
            175,
            1,
            1.15,
            82.5,
            "TokenBucketLimiterScaleOut_hedged_retry_Probe_010"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_011",
            "sliding_log_redis_latencybudget",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "CloudInfra_TokenBucketLimiter",
            245,
            2,
            1.3,
            73.8,
            "TokenBucketLimiterLatencyBudget_sliding_log_redis_Probe_011"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_012",
            "leaky_bucket_smooth_memoryceiling",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "HyperScaleDB_TokenBucketLimiter",
            75,
            3,
            1.45,
            92.4,
            "TokenBucketLimiterMemoryCeiling_leaky_bucket_smooth_Probe_012"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_013",
            "burst_refill_regressioncheck",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "DevProductivity_TokenBucketLimiter",
            93,
            4,
            1.6,
            89.4,
            "TokenBucketLimiterRegressionCheck_burst_refill_Probe_013"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_014",
            "tenant_fair_quota_zerodowntime",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "RealTimeAds_TokenBucketLimiter",
            125,
            5,
            1.75,
            94.5,
            "TokenBucketLimiterZeroDowntime_tenant_fair_quota_Probe_014"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_015",
            "hedged_retry_staffreview",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "DistributedKV_TokenBucketLimiter",
            163,
            1,
            1.9,
            89.8,
            "TokenBucketLimiterStaffReview_hedged_retry_Probe_015"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_016",
            "sliding_log_redis_edgeboundary",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "CloudInfra_TokenBucketLimiter",
            205,
            2,
            2.05,
            83.9,
            "TokenBucketLimiterEdgeBoundary_sliding_log_redis_Probe_016"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_017",
            "leaky_bucket_smooth_faultrecovery",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "HyperScaleDB_TokenBucketLimiter",
            190,
            3,
            2.2,
            75.2,
            "TokenBucketLimiterFaultRecovery_leaky_bucket_smooth_Probe_017"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_018",
            "burst_refill_shardrebalance",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "DevProductivity_TokenBucketLimiter",
            20,
            4,
            1.0,
            93.8,
            "TokenBucketLimiterShardRebalance_burst_refill_Probe_018"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_019",
            "tenant_fair_quota_lockcontention",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "RealTimeAds_TokenBucketLimiter",
            38,
            5,
            1.15,
            90.8,
            "TokenBucketLimiterLockContention_tenant_fair_quota_Probe_019"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_020",
            "hedged_retry_invariantaudit",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "DistributedKV_TokenBucketLimiter",
            70,
            1,
            1.3,
            86.1,
            "TokenBucketLimiterInvariantAudit_hedged_retry_Probe_020"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_021",
            "sliding_log_redis_failoverdrill",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "CloudInfra_TokenBucketLimiter",
            108,
            2,
            1.45,
            91.2,
            "TokenBucketLimiterFailoverDrill_sliding_log_redis_Probe_021"
        ));
        return batch;
    }

    private static List<TokenBucketLimiterScenarioSpec> loadPhaseTwoEntries() {
        List<TokenBucketLimiterScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_022",
            "leaky_bucket_smooth_lockcontention",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "FinTechLedger_TokenBucketLimiter",
            215,
            3,
            1.6,
            78.0,
            "TokenBucketLimiterLockContention_leaky_bucket_smooth_Probe_022"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_023",
            "burst_refill_invariantaudit",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "EdgeSecurity_TokenBucketLimiter",
            45,
            4,
            1.75,
            96.0,
            "TokenBucketLimiterInvariantAudit_burst_refill_Probe_023"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_024",
            "tenant_fair_quota_failoverdrill",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "CorePlatform_TokenBucketLimiter",
            63,
            5,
            1.9,
            93.6,
            "TokenBucketLimiterFailoverDrill_tenant_fair_quota_Probe_024"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_025",
            "hedged_retry_productiontrace",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "AutonomousML_TokenBucketLimiter",
            95,
            1,
            2.05,
            88.9,
            "TokenBucketLimiterProductionTrace_hedged_retry_Probe_025"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_026",
            "sliding_log_redis_baseline",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "StreamIngest_TokenBucketLimiter",
            133,
            2,
            2.2,
            84.2,
            "TokenBucketLimiterBaseline_sliding_log_redis_Probe_026"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_027",
            "leaky_bucket_smooth_streamingload",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "FinTechLedger_TokenBucketLimiter",
            175,
            3,
            1.0,
            78.3,
            "TokenBucketLimiterStreamingLoad_leaky_bucket_smooth_Probe_027"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_028",
            "burst_refill_scaleout",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "EdgeSecurity_TokenBucketLimiter",
            245,
            4,
            1.15,
            79.4,
            "TokenBucketLimiterScaleOut_burst_refill_Probe_028"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_029",
            "tenant_fair_quota_latencybudget",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "CorePlatform_TokenBucketLimiter",
            75,
            5,
            1.3,
            96.0,
            "TokenBucketLimiterLatencyBudget_tenant_fair_quota_Probe_029"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_030",
            "hedged_retry_memoryceiling",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "AutonomousML_TokenBucketLimiter",
            93,
            1,
            1.45,
            95.0,
            "TokenBucketLimiterMemoryCeiling_hedged_retry_Probe_030"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_031",
            "sliding_log_redis_regressioncheck",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "StreamIngest_TokenBucketLimiter",
            125,
            2,
            1.6,
            90.3,
            "TokenBucketLimiterRegressionCheck_sliding_log_redis_Probe_031"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_032",
            "leaky_bucket_smooth_zerodowntime",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "FinTechLedger_TokenBucketLimiter",
            163,
            3,
            1.75,
            85.6,
            "TokenBucketLimiterZeroDowntime_leaky_bucket_smooth_Probe_032"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_033",
            "burst_refill_staffreview",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "EdgeSecurity_TokenBucketLimiter",
            205,
            4,
            1.9,
            79.7,
            "TokenBucketLimiterStaffReview_burst_refill_Probe_033"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_034",
            "tenant_fair_quota_edgeboundary",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "CorePlatform_TokenBucketLimiter",
            190,
            5,
            2.05,
            71.0,
            "TokenBucketLimiterEdgeBoundary_tenant_fair_quota_Probe_034"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_035",
            "hedged_retry_faultrecovery",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "AutonomousML_TokenBucketLimiter",
            20,
            1,
            2.2,
            96.0,
            "TokenBucketLimiterFaultRecovery_hedged_retry_Probe_035"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_036",
            "sliding_log_redis_shardrebalance",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "StreamIngest_TokenBucketLimiter",
            38,
            2,
            1.0,
            96.0,
            "TokenBucketLimiterShardRebalance_sliding_log_redis_Probe_036"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_037",
            "leaky_bucket_smooth_lockcontention",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "FinTechLedger_TokenBucketLimiter",
            70,
            3,
            1.15,
            91.7,
            "TokenBucketLimiterLockContention_leaky_bucket_smooth_Probe_037"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_038",
            "burst_refill_invariantaudit",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "EdgeSecurity_TokenBucketLimiter",
            108,
            4,
            1.3,
            87.0,
            "TokenBucketLimiterInvariantAudit_burst_refill_Probe_038"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_039",
            "tenant_fair_quota_failoverdrill",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "CorePlatform_TokenBucketLimiter",
            150,
            5,
            1.45,
            81.1,
            "TokenBucketLimiterFailoverDrill_tenant_fair_quota_Probe_039"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_040",
            "hedged_retry_productiontrace",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "AutonomousML_TokenBucketLimiter",
            220,
            1,
            1.6,
            72.4,
            "TokenBucketLimiterProductionTrace_hedged_retry_Probe_040"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_041",
            "sliding_log_redis_baseline",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "StreamIngest_TokenBucketLimiter",
            50,
            2,
            1.75,
            91.0,
            "TokenBucketLimiterBaseline_sliding_log_redis_Probe_041"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_042",
            "leaky_bucket_smooth_streamingload",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "FinTechLedger_TokenBucketLimiter",
            68,
            3,
            1.9,
            96.0,
            "TokenBucketLimiterStreamingLoad_leaky_bucket_smooth_Probe_042"
        ));
        return batch;
    }

    private static List<TokenBucketLimiterScenarioSpec> loadPhaseThreeEntries() {
        List<TokenBucketLimiterScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_043",
            "burst_refill_productiontrace",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "RealTimeAds_TokenBucketLimiter",
            133,
            4,
            2.05,
            89.8,
            "TokenBucketLimiterProductionTrace_burst_refill_Probe_043"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_044",
            "tenant_fair_quota_baseline",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "DistributedKV_TokenBucketLimiter",
            175,
            5,
            2.2,
            83.9,
            "TokenBucketLimiterBaseline_tenant_fair_quota_Probe_044"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_045",
            "hedged_retry_streamingload",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "CloudInfra_TokenBucketLimiter",
            245,
            1,
            1.0,
            75.2,
            "TokenBucketLimiterStreamingLoad_hedged_retry_Probe_045"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_046",
            "sliding_log_redis_scaleout",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "HyperScaleDB_TokenBucketLimiter",
            75,
            2,
            1.15,
            93.8,
            "TokenBucketLimiterScaleOut_sliding_log_redis_Probe_046"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_047",
            "leaky_bucket_smooth_latencybudget",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "DevProductivity_TokenBucketLimiter",
            93,
            3,
            1.3,
            90.8,
            "TokenBucketLimiterLatencyBudget_leaky_bucket_smooth_Probe_047"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_048",
            "burst_refill_memoryceiling",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "RealTimeAds_TokenBucketLimiter",
            125,
            4,
            1.45,
            86.1,
            "TokenBucketLimiterMemoryCeiling_burst_refill_Probe_048"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_049",
            "tenant_fair_quota_regressioncheck",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "DistributedKV_TokenBucketLimiter",
            163,
            5,
            1.6,
            91.2,
            "TokenBucketLimiterRegressionCheck_tenant_fair_quota_Probe_049"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_050",
            "hedged_retry_zerodowntime",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "CloudInfra_TokenBucketLimiter",
            205,
            1,
            1.75,
            85.3,
            "TokenBucketLimiterZeroDowntime_hedged_retry_Probe_050"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_051",
            "sliding_log_redis_staffreview",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "HyperScaleDB_TokenBucketLimiter",
            190,
            2,
            1.9,
            76.6,
            "TokenBucketLimiterStaffReview_sliding_log_redis_Probe_051"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_052",
            "leaky_bucket_smooth_edgeboundary",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "DevProductivity_TokenBucketLimiter",
            20,
            3,
            2.05,
            95.2,
            "TokenBucketLimiterEdgeBoundary_leaky_bucket_smooth_Probe_052"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_053",
            "burst_refill_faultrecovery",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "RealTimeAds_TokenBucketLimiter",
            38,
            4,
            2.2,
            92.2,
            "TokenBucketLimiterFaultRecovery_burst_refill_Probe_053"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_054",
            "tenant_fair_quota_shardrebalance",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "DistributedKV_TokenBucketLimiter",
            70,
            5,
            1.0,
            87.5,
            "TokenBucketLimiterShardRebalance_tenant_fair_quota_Probe_054"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_055",
            "hedged_retry_lockcontention",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "CloudInfra_TokenBucketLimiter",
            108,
            1,
            1.15,
            82.8,
            "TokenBucketLimiterLockContention_hedged_retry_Probe_055"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_056",
            "sliding_log_redis_invariantaudit",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "HyperScaleDB_TokenBucketLimiter",
            150,
            2,
            1.3,
            86.7,
            "TokenBucketLimiterInvariantAudit_sliding_log_redis_Probe_056"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_057",
            "leaky_bucket_smooth_failoverdrill",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "DevProductivity_TokenBucketLimiter",
            220,
            3,
            1.45,
            78.0,
            "TokenBucketLimiterFailoverDrill_leaky_bucket_smooth_Probe_057"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_058",
            "burst_refill_productiontrace",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "RealTimeAds_TokenBucketLimiter",
            50,
            4,
            1.6,
            96.0,
            "TokenBucketLimiterProductionTrace_burst_refill_Probe_058"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_059",
            "tenant_fair_quota_baseline",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "DistributedKV_TokenBucketLimiter",
            68,
            5,
            1.75,
            93.6,
            "TokenBucketLimiterBaseline_tenant_fair_quota_Probe_059"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_060",
            "hedged_retry_streamingload",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "CloudInfra_TokenBucketLimiter",
            100,
            1,
            1.9,
            88.9,
            "TokenBucketLimiterStreamingLoad_hedged_retry_Probe_060"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_061",
            "sliding_log_redis_scaleout",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "HyperScaleDB_TokenBucketLimiter",
            138,
            2,
            2.05,
            84.2,
            "TokenBucketLimiterScaleOut_sliding_log_redis_Probe_061"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_062",
            "leaky_bucket_smooth_latencybudget",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "DevProductivity_TokenBucketLimiter",
            180,
            3,
            2.2,
            78.3,
            "TokenBucketLimiterLatencyBudget_leaky_bucket_smooth_Probe_062"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_063",
            "burst_refill_memoryceiling",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "RealTimeAds_TokenBucketLimiter",
            250,
            4,
            1.0,
            79.4,
            "TokenBucketLimiterMemoryCeiling_burst_refill_Probe_063"
        ));
        return batch;
    }

    private static List<TokenBucketLimiterScenarioSpec> loadPhaseFourEntries() {
        List<TokenBucketLimiterScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_064",
            "tenant_fair_quota_scaleout",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "AutonomousML_TokenBucketLimiter",
            93,
            5,
            1.15,
            96.0,
            "TokenBucketLimiterScaleOut_tenant_fair_quota_Probe_064"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_065",
            "hedged_retry_latencybudget",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "StreamIngest_TokenBucketLimiter",
            125,
            1,
            1.3,
            91.7,
            "TokenBucketLimiterLatencyBudget_hedged_retry_Probe_065"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_066",
            "sliding_log_redis_memoryceiling",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "FinTechLedger_TokenBucketLimiter",
            163,
            2,
            1.45,
            87.0,
            "TokenBucketLimiterMemoryCeiling_sliding_log_redis_Probe_066"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_067",
            "leaky_bucket_smooth_regressioncheck",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "EdgeSecurity_TokenBucketLimiter",
            205,
            3,
            1.6,
            81.1,
            "TokenBucketLimiterRegressionCheck_leaky_bucket_smooth_Probe_067"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_068",
            "burst_refill_zerodowntime",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "CorePlatform_TokenBucketLimiter",
            190,
            4,
            1.75,
            72.4,
            "TokenBucketLimiterZeroDowntime_burst_refill_Probe_068"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_069",
            "tenant_fair_quota_staffreview",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "AutonomousML_TokenBucketLimiter",
            20,
            5,
            1.9,
            91.0,
            "TokenBucketLimiterStaffReview_tenant_fair_quota_Probe_069"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_070",
            "hedged_retry_edgeboundary",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "StreamIngest_TokenBucketLimiter",
            38,
            1,
            2.05,
            96.0,
            "TokenBucketLimiterEdgeBoundary_hedged_retry_Probe_070"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_071",
            "sliding_log_redis_faultrecovery",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "FinTechLedger_TokenBucketLimiter",
            70,
            2,
            2.2,
            93.1,
            "TokenBucketLimiterFaultRecovery_sliding_log_redis_Probe_071"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_072",
            "leaky_bucket_smooth_shardrebalance",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "EdgeSecurity_TokenBucketLimiter",
            108,
            3,
            1.0,
            88.4,
            "TokenBucketLimiterShardRebalance_leaky_bucket_smooth_Probe_072"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_073",
            "burst_refill_lockcontention",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "CorePlatform_TokenBucketLimiter",
            150,
            4,
            1.15,
            82.5,
            "TokenBucketLimiterLockContention_burst_refill_Probe_073"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_074",
            "tenant_fair_quota_invariantaudit",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "AutonomousML_TokenBucketLimiter",
            220,
            5,
            1.3,
            73.8,
            "TokenBucketLimiterInvariantAudit_tenant_fair_quota_Probe_074"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_075",
            "hedged_retry_failoverdrill",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "StreamIngest_TokenBucketLimiter",
            50,
            1,
            1.45,
            92.4,
            "TokenBucketLimiterFailoverDrill_hedged_retry_Probe_075"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_076",
            "sliding_log_redis_productiontrace",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "FinTechLedger_TokenBucketLimiter",
            68,
            2,
            1.6,
            89.4,
            "TokenBucketLimiterProductionTrace_sliding_log_redis_Probe_076"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_077",
            "leaky_bucket_smooth_baseline",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "EdgeSecurity_TokenBucketLimiter",
            100,
            3,
            1.75,
            94.5,
            "TokenBucketLimiterBaseline_leaky_bucket_smooth_Probe_077"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_078",
            "burst_refill_streamingload",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "CorePlatform_TokenBucketLimiter",
            138,
            4,
            1.9,
            89.8,
            "TokenBucketLimiterStreamingLoad_burst_refill_Probe_078"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_079",
            "tenant_fair_quota_scaleout",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "AutonomousML_TokenBucketLimiter",
            180,
            5,
            2.05,
            83.9,
            "TokenBucketLimiterScaleOut_tenant_fair_quota_Probe_079"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_080",
            "hedged_retry_latencybudget",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "StreamIngest_TokenBucketLimiter",
            250,
            1,
            2.2,
            75.2,
            "TokenBucketLimiterLatencyBudget_hedged_retry_Probe_080"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_081",
            "sliding_log_redis_memoryceiling",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "FinTechLedger_TokenBucketLimiter",
            80,
            2,
            1.0,
            93.8,
            "TokenBucketLimiterMemoryCeiling_sliding_log_redis_Probe_081"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_082",
            "leaky_bucket_smooth_regressioncheck",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "EdgeSecurity_TokenBucketLimiter",
            98,
            3,
            1.15,
            90.8,
            "TokenBucketLimiterRegressionCheck_leaky_bucket_smooth_Probe_082"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_083",
            "burst_refill_zerodowntime",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "CorePlatform_TokenBucketLimiter",
            130,
            4,
            1.3,
            86.1,
            "TokenBucketLimiterZeroDowntime_burst_refill_Probe_083"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_084",
            "tenant_fair_quota_staffreview",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "AutonomousML_TokenBucketLimiter",
            168,
            5,
            1.45,
            91.2,
            "TokenBucketLimiterStaffReview_tenant_fair_quota_Probe_084"
        ));
        return batch;
    }

    private static List<TokenBucketLimiterScenarioSpec> loadPhaseFiveEntries() {
        List<TokenBucketLimiterScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_085",
            "hedged_retry_regressioncheck",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "HyperScaleDB_TokenBucketLimiter",
            190,
            1,
            1.6,
            78.0,
            "TokenBucketLimiterRegressionCheck_hedged_retry_Probe_085"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_086",
            "sliding_log_redis_zerodowntime",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "DevProductivity_TokenBucketLimiter",
            20,
            2,
            1.75,
            96.0,
            "TokenBucketLimiterZeroDowntime_sliding_log_redis_Probe_086"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_087",
            "leaky_bucket_smooth_staffreview",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "RealTimeAds_TokenBucketLimiter",
            38,
            3,
            1.9,
            93.6,
            "TokenBucketLimiterStaffReview_leaky_bucket_smooth_Probe_087"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_088",
            "burst_refill_edgeboundary",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "DistributedKV_TokenBucketLimiter",
            70,
            4,
            2.05,
            88.9,
            "TokenBucketLimiterEdgeBoundary_burst_refill_Probe_088"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_089",
            "tenant_fair_quota_faultrecovery",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "CloudInfra_TokenBucketLimiter",
            108,
            5,
            2.2,
            84.2,
            "TokenBucketLimiterFaultRecovery_tenant_fair_quota_Probe_089"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_090",
            "hedged_retry_shardrebalance",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "HyperScaleDB_TokenBucketLimiter",
            150,
            1,
            1.0,
            78.3,
            "TokenBucketLimiterShardRebalance_hedged_retry_Probe_090"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_091",
            "sliding_log_redis_lockcontention",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "DevProductivity_TokenBucketLimiter",
            220,
            2,
            1.15,
            79.4,
            "TokenBucketLimiterLockContention_sliding_log_redis_Probe_091"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_092",
            "leaky_bucket_smooth_invariantaudit",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "RealTimeAds_TokenBucketLimiter",
            50,
            3,
            1.3,
            96.0,
            "TokenBucketLimiterInvariantAudit_leaky_bucket_smooth_Probe_092"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_093",
            "burst_refill_failoverdrill",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "DistributedKV_TokenBucketLimiter",
            68,
            4,
            1.45,
            95.0,
            "TokenBucketLimiterFailoverDrill_burst_refill_Probe_093"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_094",
            "tenant_fair_quota_productiontrace",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "CloudInfra_TokenBucketLimiter",
            100,
            5,
            1.6,
            90.3,
            "TokenBucketLimiterProductionTrace_tenant_fair_quota_Probe_094"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_095",
            "hedged_retry_baseline",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "HyperScaleDB_TokenBucketLimiter",
            138,
            1,
            1.75,
            85.6,
            "TokenBucketLimiterBaseline_hedged_retry_Probe_095"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_096",
            "sliding_log_redis_streamingload",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "DevProductivity_TokenBucketLimiter",
            180,
            2,
            1.9,
            79.7,
            "TokenBucketLimiterStreamingLoad_sliding_log_redis_Probe_096"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_097",
            "leaky_bucket_smooth_scaleout",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "RealTimeAds_TokenBucketLimiter",
            250,
            3,
            2.05,
            71.0,
            "TokenBucketLimiterScaleOut_leaky_bucket_smooth_Probe_097"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_098",
            "burst_refill_latencybudget",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "DistributedKV_TokenBucketLimiter",
            80,
            4,
            2.2,
            96.0,
            "TokenBucketLimiterLatencyBudget_burst_refill_Probe_098"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_099",
            "tenant_fair_quota_memoryceiling",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "CloudInfra_TokenBucketLimiter",
            98,
            5,
            1.0,
            96.0,
            "TokenBucketLimiterMemoryCeiling_tenant_fair_quota_Probe_099"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_100",
            "hedged_retry_regressioncheck",
            "O_N_LINEAR_TOKENBUCKETLIMITER",
            "HyperScaleDB_TokenBucketLimiter",
            130,
            1,
            1.15,
            91.7,
            "TokenBucketLimiterRegressionCheck_hedged_retry_Probe_100"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_sliding_log_redis_101",
            "sliding_log_redis_zerodowntime",
            "O_N_LOG_N_TOKENBUCKETLIMITER",
            "DevProductivity_TokenBucketLimiter",
            168,
            2,
            1.3,
            87.0,
            "TokenBucketLimiterZeroDowntime_sliding_log_redis_Probe_101"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_leaky_bucket_smooth_102",
            "leaky_bucket_smooth_staffreview",
            "O_N_SQRT_N_TOKENBUCKETLIMITER",
            "RealTimeAds_TokenBucketLimiter",
            125,
            3,
            1.45,
            81.1,
            "TokenBucketLimiterStaffReview_leaky_bucket_smooth_Probe_102"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_burst_refill_103",
            "burst_refill_edgeboundary",
            "O_N_2_QUAD_TOKENBUCKETLIMITER",
            "DistributedKV_TokenBucketLimiter",
            195,
            4,
            1.6,
            72.4,
            "TokenBucketLimiterEdgeBoundary_burst_refill_Probe_103"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_tenant_fair_quota_104",
            "tenant_fair_quota_faultrecovery",
            "O_1_CONST_TOKENBUCKETLIMITER",
            "CloudInfra_TokenBucketLimiter",
            25,
            5,
            1.75,
            91.0,
            "TokenBucketLimiterFaultRecovery_tenant_fair_quota_Probe_104"
        ));
        batch.add(new TokenBucketLimiterScenarioSpec(
            "token_bucket_limiter_hedged_retry_105",
            "hedged_retry_shardrebalance",
            "O_LOG_N_TOKENBUCKETLIMITER",
            "HyperScaleDB_TokenBucketLimiter",
            43,
            1,
            1.9,
            96.0,
            "TokenBucketLimiterShardRebalance_hedged_retry_Probe_105"
        ));
        return batch;
    }

    public double computeTokenBucketLimiterSlidingLogRedisMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TokenBucketLimiter.sliding_log_redis");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTokenBucketLimiterLeakyBucketSmoothMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TokenBucketLimiter.leaky_bucket_smooth");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTokenBucketLimiterBurstRefillMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TokenBucketLimiter.burst_refill");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTokenBucketLimiterTenantFairQuotaMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TokenBucketLimiter.tenant_fair_quota");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTokenBucketLimiterHedgedRetryMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TokenBucketLimiter.hedged_retry");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
