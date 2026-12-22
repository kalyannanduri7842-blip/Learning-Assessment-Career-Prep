package com.skillforge.curriculum.gamification;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class VerifiedSkillBadgeCurriculumModule {

    public record VerifiedSkillBadgeScenarioSpec(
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

    public record VerifiedSkillBadgeEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<VerifiedSkillBadgeScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, VerifiedSkillBadgeScenarioSpec> registryIndex = new LinkedHashMap<>();

    public VerifiedSkillBadgeCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<VerifiedSkillBadgeScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public VerifiedSkillBadgeEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<VerifiedSkillBadgeScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new VerifiedSkillBadgeEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<VerifiedSkillBadgeScenarioSpec> loadPhaseOneEntries() {
        List<VerifiedSkillBadgeScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_001",
            "proctored_score_min_edgeboundary",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "CloudInfra_VerifiedSkillBadge",
            33,
            2,
            1.15,
            96.0,
            "VerifiedSkillBadgeEdgeBoundary_proctored_score_min_Probe_001"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_002",
            "credential_sha_id_faultrecovery",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "HyperScaleDB_VerifiedSkillBadge",
            65,
            3,
            1.3,
            91.7,
            "VerifiedSkillBadgeFaultRecovery_credential_sha_id_Probe_002"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_003",
            "expiry_recert_days_shardrebalance",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "DevProductivity_VerifiedSkillBadge",
            103,
            4,
            1.45,
            87.0,
            "VerifiedSkillBadgeShardRebalance_expiry_recert_days_Probe_003"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_004",
            "open_badge_jsonld_lockcontention",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "RealTimeAds_VerifiedSkillBadge",
            145,
            5,
            1.6,
            81.1,
            "VerifiedSkillBadgeLockContention_open_badge_jsonld_Probe_004"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_005",
            "endorsement_weight_invariantaudit",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "DistributedKV_VerifiedSkillBadge",
            215,
            1,
            1.75,
            72.4,
            "VerifiedSkillBadgeInvariantAudit_endorsement_weight_Probe_005"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_006",
            "proctored_score_min_failoverdrill",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "CloudInfra_VerifiedSkillBadge",
            45,
            2,
            1.9,
            91.0,
            "VerifiedSkillBadgeFailoverDrill_proctored_score_min_Probe_006"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_007",
            "credential_sha_id_productiontrace",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "HyperScaleDB_VerifiedSkillBadge",
            63,
            3,
            2.05,
            96.0,
            "VerifiedSkillBadgeProductionTrace_credential_sha_id_Probe_007"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_008",
            "expiry_recert_days_baseline",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "DevProductivity_VerifiedSkillBadge",
            95,
            4,
            2.2,
            93.1,
            "VerifiedSkillBadgeBaseline_expiry_recert_days_Probe_008"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_009",
            "open_badge_jsonld_streamingload",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "RealTimeAds_VerifiedSkillBadge",
            133,
            5,
            1.0,
            88.4,
            "VerifiedSkillBadgeStreamingLoad_open_badge_jsonld_Probe_009"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_010",
            "endorsement_weight_scaleout",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "DistributedKV_VerifiedSkillBadge",
            175,
            1,
            1.15,
            82.5,
            "VerifiedSkillBadgeScaleOut_endorsement_weight_Probe_010"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_011",
            "proctored_score_min_latencybudget",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "CloudInfra_VerifiedSkillBadge",
            245,
            2,
            1.3,
            73.8,
            "VerifiedSkillBadgeLatencyBudget_proctored_score_min_Probe_011"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_012",
            "credential_sha_id_memoryceiling",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "HyperScaleDB_VerifiedSkillBadge",
            75,
            3,
            1.45,
            92.4,
            "VerifiedSkillBadgeMemoryCeiling_credential_sha_id_Probe_012"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_013",
            "expiry_recert_days_regressioncheck",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "DevProductivity_VerifiedSkillBadge",
            93,
            4,
            1.6,
            89.4,
            "VerifiedSkillBadgeRegressionCheck_expiry_recert_days_Probe_013"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_014",
            "open_badge_jsonld_zerodowntime",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "RealTimeAds_VerifiedSkillBadge",
            125,
            5,
            1.75,
            94.5,
            "VerifiedSkillBadgeZeroDowntime_open_badge_jsonld_Probe_014"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_015",
            "endorsement_weight_staffreview",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "DistributedKV_VerifiedSkillBadge",
            163,
            1,
            1.9,
            89.8,
            "VerifiedSkillBadgeStaffReview_endorsement_weight_Probe_015"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_016",
            "proctored_score_min_edgeboundary",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "CloudInfra_VerifiedSkillBadge",
            205,
            2,
            2.05,
            83.9,
            "VerifiedSkillBadgeEdgeBoundary_proctored_score_min_Probe_016"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_017",
            "credential_sha_id_faultrecovery",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "HyperScaleDB_VerifiedSkillBadge",
            190,
            3,
            2.2,
            75.2,
            "VerifiedSkillBadgeFaultRecovery_credential_sha_id_Probe_017"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_018",
            "expiry_recert_days_shardrebalance",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "DevProductivity_VerifiedSkillBadge",
            20,
            4,
            1.0,
            93.8,
            "VerifiedSkillBadgeShardRebalance_expiry_recert_days_Probe_018"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_019",
            "open_badge_jsonld_lockcontention",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "RealTimeAds_VerifiedSkillBadge",
            38,
            5,
            1.15,
            90.8,
            "VerifiedSkillBadgeLockContention_open_badge_jsonld_Probe_019"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_020",
            "endorsement_weight_invariantaudit",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "DistributedKV_VerifiedSkillBadge",
            70,
            1,
            1.3,
            86.1,
            "VerifiedSkillBadgeInvariantAudit_endorsement_weight_Probe_020"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_021",
            "proctored_score_min_failoverdrill",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "CloudInfra_VerifiedSkillBadge",
            108,
            2,
            1.45,
            91.2,
            "VerifiedSkillBadgeFailoverDrill_proctored_score_min_Probe_021"
        ));
        return batch;
    }

    private static List<VerifiedSkillBadgeScenarioSpec> loadPhaseTwoEntries() {
        List<VerifiedSkillBadgeScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_022",
            "credential_sha_id_lockcontention",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "FinTechLedger_VerifiedSkillBadge",
            215,
            3,
            1.6,
            78.0,
            "VerifiedSkillBadgeLockContention_credential_sha_id_Probe_022"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_023",
            "expiry_recert_days_invariantaudit",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "EdgeSecurity_VerifiedSkillBadge",
            45,
            4,
            1.75,
            96.0,
            "VerifiedSkillBadgeInvariantAudit_expiry_recert_days_Probe_023"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_024",
            "open_badge_jsonld_failoverdrill",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "CorePlatform_VerifiedSkillBadge",
            63,
            5,
            1.9,
            93.6,
            "VerifiedSkillBadgeFailoverDrill_open_badge_jsonld_Probe_024"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_025",
            "endorsement_weight_productiontrace",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "AutonomousML_VerifiedSkillBadge",
            95,
            1,
            2.05,
            88.9,
            "VerifiedSkillBadgeProductionTrace_endorsement_weight_Probe_025"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_026",
            "proctored_score_min_baseline",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "StreamIngest_VerifiedSkillBadge",
            133,
            2,
            2.2,
            84.2,
            "VerifiedSkillBadgeBaseline_proctored_score_min_Probe_026"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_027",
            "credential_sha_id_streamingload",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "FinTechLedger_VerifiedSkillBadge",
            175,
            3,
            1.0,
            78.3,
            "VerifiedSkillBadgeStreamingLoad_credential_sha_id_Probe_027"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_028",
            "expiry_recert_days_scaleout",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "EdgeSecurity_VerifiedSkillBadge",
            245,
            4,
            1.15,
            79.4,
            "VerifiedSkillBadgeScaleOut_expiry_recert_days_Probe_028"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_029",
            "open_badge_jsonld_latencybudget",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "CorePlatform_VerifiedSkillBadge",
            75,
            5,
            1.3,
            96.0,
            "VerifiedSkillBadgeLatencyBudget_open_badge_jsonld_Probe_029"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_030",
            "endorsement_weight_memoryceiling",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "AutonomousML_VerifiedSkillBadge",
            93,
            1,
            1.45,
            95.0,
            "VerifiedSkillBadgeMemoryCeiling_endorsement_weight_Probe_030"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_031",
            "proctored_score_min_regressioncheck",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "StreamIngest_VerifiedSkillBadge",
            125,
            2,
            1.6,
            90.3,
            "VerifiedSkillBadgeRegressionCheck_proctored_score_min_Probe_031"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_032",
            "credential_sha_id_zerodowntime",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "FinTechLedger_VerifiedSkillBadge",
            163,
            3,
            1.75,
            85.6,
            "VerifiedSkillBadgeZeroDowntime_credential_sha_id_Probe_032"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_033",
            "expiry_recert_days_staffreview",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "EdgeSecurity_VerifiedSkillBadge",
            205,
            4,
            1.9,
            79.7,
            "VerifiedSkillBadgeStaffReview_expiry_recert_days_Probe_033"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_034",
            "open_badge_jsonld_edgeboundary",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "CorePlatform_VerifiedSkillBadge",
            190,
            5,
            2.05,
            71.0,
            "VerifiedSkillBadgeEdgeBoundary_open_badge_jsonld_Probe_034"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_035",
            "endorsement_weight_faultrecovery",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "AutonomousML_VerifiedSkillBadge",
            20,
            1,
            2.2,
            96.0,
            "VerifiedSkillBadgeFaultRecovery_endorsement_weight_Probe_035"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_036",
            "proctored_score_min_shardrebalance",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "StreamIngest_VerifiedSkillBadge",
            38,
            2,
            1.0,
            96.0,
            "VerifiedSkillBadgeShardRebalance_proctored_score_min_Probe_036"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_037",
            "credential_sha_id_lockcontention",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "FinTechLedger_VerifiedSkillBadge",
            70,
            3,
            1.15,
            91.7,
            "VerifiedSkillBadgeLockContention_credential_sha_id_Probe_037"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_038",
            "expiry_recert_days_invariantaudit",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "EdgeSecurity_VerifiedSkillBadge",
            108,
            4,
            1.3,
            87.0,
            "VerifiedSkillBadgeInvariantAudit_expiry_recert_days_Probe_038"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_039",
            "open_badge_jsonld_failoverdrill",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "CorePlatform_VerifiedSkillBadge",
            150,
            5,
            1.45,
            81.1,
            "VerifiedSkillBadgeFailoverDrill_open_badge_jsonld_Probe_039"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_040",
            "endorsement_weight_productiontrace",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "AutonomousML_VerifiedSkillBadge",
            220,
            1,
            1.6,
            72.4,
            "VerifiedSkillBadgeProductionTrace_endorsement_weight_Probe_040"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_041",
            "proctored_score_min_baseline",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "StreamIngest_VerifiedSkillBadge",
            50,
            2,
            1.75,
            91.0,
            "VerifiedSkillBadgeBaseline_proctored_score_min_Probe_041"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_042",
            "credential_sha_id_streamingload",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "FinTechLedger_VerifiedSkillBadge",
            68,
            3,
            1.9,
            96.0,
            "VerifiedSkillBadgeStreamingLoad_credential_sha_id_Probe_042"
        ));
        return batch;
    }

    private static List<VerifiedSkillBadgeScenarioSpec> loadPhaseThreeEntries() {
        List<VerifiedSkillBadgeScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_043",
            "expiry_recert_days_productiontrace",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "RealTimeAds_VerifiedSkillBadge",
            133,
            4,
            2.05,
            89.8,
            "VerifiedSkillBadgeProductionTrace_expiry_recert_days_Probe_043"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_044",
            "open_badge_jsonld_baseline",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "DistributedKV_VerifiedSkillBadge",
            175,
            5,
            2.2,
            83.9,
            "VerifiedSkillBadgeBaseline_open_badge_jsonld_Probe_044"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_045",
            "endorsement_weight_streamingload",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "CloudInfra_VerifiedSkillBadge",
            245,
            1,
            1.0,
            75.2,
            "VerifiedSkillBadgeStreamingLoad_endorsement_weight_Probe_045"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_046",
            "proctored_score_min_scaleout",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "HyperScaleDB_VerifiedSkillBadge",
            75,
            2,
            1.15,
            93.8,
            "VerifiedSkillBadgeScaleOut_proctored_score_min_Probe_046"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_047",
            "credential_sha_id_latencybudget",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "DevProductivity_VerifiedSkillBadge",
            93,
            3,
            1.3,
            90.8,
            "VerifiedSkillBadgeLatencyBudget_credential_sha_id_Probe_047"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_048",
            "expiry_recert_days_memoryceiling",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "RealTimeAds_VerifiedSkillBadge",
            125,
            4,
            1.45,
            86.1,
            "VerifiedSkillBadgeMemoryCeiling_expiry_recert_days_Probe_048"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_049",
            "open_badge_jsonld_regressioncheck",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "DistributedKV_VerifiedSkillBadge",
            163,
            5,
            1.6,
            91.2,
            "VerifiedSkillBadgeRegressionCheck_open_badge_jsonld_Probe_049"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_050",
            "endorsement_weight_zerodowntime",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "CloudInfra_VerifiedSkillBadge",
            205,
            1,
            1.75,
            85.3,
            "VerifiedSkillBadgeZeroDowntime_endorsement_weight_Probe_050"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_051",
            "proctored_score_min_staffreview",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "HyperScaleDB_VerifiedSkillBadge",
            190,
            2,
            1.9,
            76.6,
            "VerifiedSkillBadgeStaffReview_proctored_score_min_Probe_051"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_052",
            "credential_sha_id_edgeboundary",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "DevProductivity_VerifiedSkillBadge",
            20,
            3,
            2.05,
            95.2,
            "VerifiedSkillBadgeEdgeBoundary_credential_sha_id_Probe_052"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_053",
            "expiry_recert_days_faultrecovery",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "RealTimeAds_VerifiedSkillBadge",
            38,
            4,
            2.2,
            92.2,
            "VerifiedSkillBadgeFaultRecovery_expiry_recert_days_Probe_053"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_054",
            "open_badge_jsonld_shardrebalance",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "DistributedKV_VerifiedSkillBadge",
            70,
            5,
            1.0,
            87.5,
            "VerifiedSkillBadgeShardRebalance_open_badge_jsonld_Probe_054"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_055",
            "endorsement_weight_lockcontention",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "CloudInfra_VerifiedSkillBadge",
            108,
            1,
            1.15,
            82.8,
            "VerifiedSkillBadgeLockContention_endorsement_weight_Probe_055"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_056",
            "proctored_score_min_invariantaudit",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "HyperScaleDB_VerifiedSkillBadge",
            150,
            2,
            1.3,
            86.7,
            "VerifiedSkillBadgeInvariantAudit_proctored_score_min_Probe_056"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_057",
            "credential_sha_id_failoverdrill",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "DevProductivity_VerifiedSkillBadge",
            220,
            3,
            1.45,
            78.0,
            "VerifiedSkillBadgeFailoverDrill_credential_sha_id_Probe_057"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_058",
            "expiry_recert_days_productiontrace",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "RealTimeAds_VerifiedSkillBadge",
            50,
            4,
            1.6,
            96.0,
            "VerifiedSkillBadgeProductionTrace_expiry_recert_days_Probe_058"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_059",
            "open_badge_jsonld_baseline",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "DistributedKV_VerifiedSkillBadge",
            68,
            5,
            1.75,
            93.6,
            "VerifiedSkillBadgeBaseline_open_badge_jsonld_Probe_059"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_060",
            "endorsement_weight_streamingload",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "CloudInfra_VerifiedSkillBadge",
            100,
            1,
            1.9,
            88.9,
            "VerifiedSkillBadgeStreamingLoad_endorsement_weight_Probe_060"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_061",
            "proctored_score_min_scaleout",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "HyperScaleDB_VerifiedSkillBadge",
            138,
            2,
            2.05,
            84.2,
            "VerifiedSkillBadgeScaleOut_proctored_score_min_Probe_061"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_062",
            "credential_sha_id_latencybudget",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "DevProductivity_VerifiedSkillBadge",
            180,
            3,
            2.2,
            78.3,
            "VerifiedSkillBadgeLatencyBudget_credential_sha_id_Probe_062"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_063",
            "expiry_recert_days_memoryceiling",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "RealTimeAds_VerifiedSkillBadge",
            250,
            4,
            1.0,
            79.4,
            "VerifiedSkillBadgeMemoryCeiling_expiry_recert_days_Probe_063"
        ));
        return batch;
    }

    private static List<VerifiedSkillBadgeScenarioSpec> loadPhaseFourEntries() {
        List<VerifiedSkillBadgeScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_064",
            "open_badge_jsonld_scaleout",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "AutonomousML_VerifiedSkillBadge",
            93,
            5,
            1.15,
            96.0,
            "VerifiedSkillBadgeScaleOut_open_badge_jsonld_Probe_064"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_065",
            "endorsement_weight_latencybudget",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "StreamIngest_VerifiedSkillBadge",
            125,
            1,
            1.3,
            91.7,
            "VerifiedSkillBadgeLatencyBudget_endorsement_weight_Probe_065"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_066",
            "proctored_score_min_memoryceiling",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "FinTechLedger_VerifiedSkillBadge",
            163,
            2,
            1.45,
            87.0,
            "VerifiedSkillBadgeMemoryCeiling_proctored_score_min_Probe_066"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_067",
            "credential_sha_id_regressioncheck",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "EdgeSecurity_VerifiedSkillBadge",
            205,
            3,
            1.6,
            81.1,
            "VerifiedSkillBadgeRegressionCheck_credential_sha_id_Probe_067"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_068",
            "expiry_recert_days_zerodowntime",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "CorePlatform_VerifiedSkillBadge",
            190,
            4,
            1.75,
            72.4,
            "VerifiedSkillBadgeZeroDowntime_expiry_recert_days_Probe_068"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_069",
            "open_badge_jsonld_staffreview",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "AutonomousML_VerifiedSkillBadge",
            20,
            5,
            1.9,
            91.0,
            "VerifiedSkillBadgeStaffReview_open_badge_jsonld_Probe_069"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_070",
            "endorsement_weight_edgeboundary",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "StreamIngest_VerifiedSkillBadge",
            38,
            1,
            2.05,
            96.0,
            "VerifiedSkillBadgeEdgeBoundary_endorsement_weight_Probe_070"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_071",
            "proctored_score_min_faultrecovery",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "FinTechLedger_VerifiedSkillBadge",
            70,
            2,
            2.2,
            93.1,
            "VerifiedSkillBadgeFaultRecovery_proctored_score_min_Probe_071"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_072",
            "credential_sha_id_shardrebalance",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "EdgeSecurity_VerifiedSkillBadge",
            108,
            3,
            1.0,
            88.4,
            "VerifiedSkillBadgeShardRebalance_credential_sha_id_Probe_072"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_073",
            "expiry_recert_days_lockcontention",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "CorePlatform_VerifiedSkillBadge",
            150,
            4,
            1.15,
            82.5,
            "VerifiedSkillBadgeLockContention_expiry_recert_days_Probe_073"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_074",
            "open_badge_jsonld_invariantaudit",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "AutonomousML_VerifiedSkillBadge",
            220,
            5,
            1.3,
            73.8,
            "VerifiedSkillBadgeInvariantAudit_open_badge_jsonld_Probe_074"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_075",
            "endorsement_weight_failoverdrill",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "StreamIngest_VerifiedSkillBadge",
            50,
            1,
            1.45,
            92.4,
            "VerifiedSkillBadgeFailoverDrill_endorsement_weight_Probe_075"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_076",
            "proctored_score_min_productiontrace",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "FinTechLedger_VerifiedSkillBadge",
            68,
            2,
            1.6,
            89.4,
            "VerifiedSkillBadgeProductionTrace_proctored_score_min_Probe_076"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_077",
            "credential_sha_id_baseline",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "EdgeSecurity_VerifiedSkillBadge",
            100,
            3,
            1.75,
            94.5,
            "VerifiedSkillBadgeBaseline_credential_sha_id_Probe_077"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_078",
            "expiry_recert_days_streamingload",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "CorePlatform_VerifiedSkillBadge",
            138,
            4,
            1.9,
            89.8,
            "VerifiedSkillBadgeStreamingLoad_expiry_recert_days_Probe_078"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_079",
            "open_badge_jsonld_scaleout",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "AutonomousML_VerifiedSkillBadge",
            180,
            5,
            2.05,
            83.9,
            "VerifiedSkillBadgeScaleOut_open_badge_jsonld_Probe_079"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_080",
            "endorsement_weight_latencybudget",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "StreamIngest_VerifiedSkillBadge",
            250,
            1,
            2.2,
            75.2,
            "VerifiedSkillBadgeLatencyBudget_endorsement_weight_Probe_080"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_081",
            "proctored_score_min_memoryceiling",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "FinTechLedger_VerifiedSkillBadge",
            80,
            2,
            1.0,
            93.8,
            "VerifiedSkillBadgeMemoryCeiling_proctored_score_min_Probe_081"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_082",
            "credential_sha_id_regressioncheck",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "EdgeSecurity_VerifiedSkillBadge",
            98,
            3,
            1.15,
            90.8,
            "VerifiedSkillBadgeRegressionCheck_credential_sha_id_Probe_082"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_083",
            "expiry_recert_days_zerodowntime",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "CorePlatform_VerifiedSkillBadge",
            130,
            4,
            1.3,
            86.1,
            "VerifiedSkillBadgeZeroDowntime_expiry_recert_days_Probe_083"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_084",
            "open_badge_jsonld_staffreview",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "AutonomousML_VerifiedSkillBadge",
            168,
            5,
            1.45,
            91.2,
            "VerifiedSkillBadgeStaffReview_open_badge_jsonld_Probe_084"
        ));
        return batch;
    }

    private static List<VerifiedSkillBadgeScenarioSpec> loadPhaseFiveEntries() {
        List<VerifiedSkillBadgeScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_085",
            "endorsement_weight_regressioncheck",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "HyperScaleDB_VerifiedSkillBadge",
            190,
            1,
            1.6,
            78.0,
            "VerifiedSkillBadgeRegressionCheck_endorsement_weight_Probe_085"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_086",
            "proctored_score_min_zerodowntime",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "DevProductivity_VerifiedSkillBadge",
            20,
            2,
            1.75,
            96.0,
            "VerifiedSkillBadgeZeroDowntime_proctored_score_min_Probe_086"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_087",
            "credential_sha_id_staffreview",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "RealTimeAds_VerifiedSkillBadge",
            38,
            3,
            1.9,
            93.6,
            "VerifiedSkillBadgeStaffReview_credential_sha_id_Probe_087"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_088",
            "expiry_recert_days_edgeboundary",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "DistributedKV_VerifiedSkillBadge",
            70,
            4,
            2.05,
            88.9,
            "VerifiedSkillBadgeEdgeBoundary_expiry_recert_days_Probe_088"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_089",
            "open_badge_jsonld_faultrecovery",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "CloudInfra_VerifiedSkillBadge",
            108,
            5,
            2.2,
            84.2,
            "VerifiedSkillBadgeFaultRecovery_open_badge_jsonld_Probe_089"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_090",
            "endorsement_weight_shardrebalance",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "HyperScaleDB_VerifiedSkillBadge",
            150,
            1,
            1.0,
            78.3,
            "VerifiedSkillBadgeShardRebalance_endorsement_weight_Probe_090"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_091",
            "proctored_score_min_lockcontention",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "DevProductivity_VerifiedSkillBadge",
            220,
            2,
            1.15,
            79.4,
            "VerifiedSkillBadgeLockContention_proctored_score_min_Probe_091"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_092",
            "credential_sha_id_invariantaudit",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "RealTimeAds_VerifiedSkillBadge",
            50,
            3,
            1.3,
            96.0,
            "VerifiedSkillBadgeInvariantAudit_credential_sha_id_Probe_092"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_093",
            "expiry_recert_days_failoverdrill",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "DistributedKV_VerifiedSkillBadge",
            68,
            4,
            1.45,
            95.0,
            "VerifiedSkillBadgeFailoverDrill_expiry_recert_days_Probe_093"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_094",
            "open_badge_jsonld_productiontrace",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "CloudInfra_VerifiedSkillBadge",
            100,
            5,
            1.6,
            90.3,
            "VerifiedSkillBadgeProductionTrace_open_badge_jsonld_Probe_094"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_095",
            "endorsement_weight_baseline",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "HyperScaleDB_VerifiedSkillBadge",
            138,
            1,
            1.75,
            85.6,
            "VerifiedSkillBadgeBaseline_endorsement_weight_Probe_095"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_096",
            "proctored_score_min_streamingload",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "DevProductivity_VerifiedSkillBadge",
            180,
            2,
            1.9,
            79.7,
            "VerifiedSkillBadgeStreamingLoad_proctored_score_min_Probe_096"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_097",
            "credential_sha_id_scaleout",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "RealTimeAds_VerifiedSkillBadge",
            250,
            3,
            2.05,
            71.0,
            "VerifiedSkillBadgeScaleOut_credential_sha_id_Probe_097"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_098",
            "expiry_recert_days_latencybudget",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "DistributedKV_VerifiedSkillBadge",
            80,
            4,
            2.2,
            96.0,
            "VerifiedSkillBadgeLatencyBudget_expiry_recert_days_Probe_098"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_099",
            "open_badge_jsonld_memoryceiling",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "CloudInfra_VerifiedSkillBadge",
            98,
            5,
            1.0,
            96.0,
            "VerifiedSkillBadgeMemoryCeiling_open_badge_jsonld_Probe_099"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_100",
            "endorsement_weight_regressioncheck",
            "O_N_LINEAR_VERIFIEDSKILLBADGE",
            "HyperScaleDB_VerifiedSkillBadge",
            130,
            1,
            1.15,
            91.7,
            "VerifiedSkillBadgeRegressionCheck_endorsement_weight_Probe_100"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_proctored_score_min_101",
            "proctored_score_min_zerodowntime",
            "O_N_LOG_N_VERIFIEDSKILLBADGE",
            "DevProductivity_VerifiedSkillBadge",
            168,
            2,
            1.3,
            87.0,
            "VerifiedSkillBadgeZeroDowntime_proctored_score_min_Probe_101"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_credential_sha_id_102",
            "credential_sha_id_staffreview",
            "O_N_SQRT_N_VERIFIEDSKILLBADGE",
            "RealTimeAds_VerifiedSkillBadge",
            125,
            3,
            1.45,
            81.1,
            "VerifiedSkillBadgeStaffReview_credential_sha_id_Probe_102"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_expiry_recert_days_103",
            "expiry_recert_days_edgeboundary",
            "O_N_2_QUAD_VERIFIEDSKILLBADGE",
            "DistributedKV_VerifiedSkillBadge",
            195,
            4,
            1.6,
            72.4,
            "VerifiedSkillBadgeEdgeBoundary_expiry_recert_days_Probe_103"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_open_badge_jsonld_104",
            "open_badge_jsonld_faultrecovery",
            "O_1_CONST_VERIFIEDSKILLBADGE",
            "CloudInfra_VerifiedSkillBadge",
            25,
            5,
            1.75,
            91.0,
            "VerifiedSkillBadgeFaultRecovery_open_badge_jsonld_Probe_104"
        ));
        batch.add(new VerifiedSkillBadgeScenarioSpec(
            "verified_skill_badge_endorsement_weight_105",
            "endorsement_weight_shardrebalance",
            "O_LOG_N_VERIFIEDSKILLBADGE",
            "HyperScaleDB_VerifiedSkillBadge",
            43,
            1,
            1.9,
            96.0,
            "VerifiedSkillBadgeShardRebalance_endorsement_weight_Probe_105"
        ));
        return batch;
    }

    public double computeVerifiedSkillBadgeProctoredScoreMinMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for VerifiedSkillBadge.proctored_score_min");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeVerifiedSkillBadgeCredentialShaIdMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for VerifiedSkillBadge.credential_sha_id");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeVerifiedSkillBadgeExpiryRecertDaysMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for VerifiedSkillBadge.expiry_recert_days");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeVerifiedSkillBadgeOpenBadgeJsonldMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for VerifiedSkillBadge.open_badge_jsonld");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeVerifiedSkillBadgeEndorsementWeightMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for VerifiedSkillBadge.endorsement_weight");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
