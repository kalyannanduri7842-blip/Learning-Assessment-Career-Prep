package com.skillforge.curriculum.careeranalytics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class OfferReadinessProbCurriculumModule {

    public record OfferReadinessProbScenarioSpec(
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

    public record OfferReadinessProbEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<OfferReadinessProbScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, OfferReadinessProbScenarioSpec> registryIndex = new LinkedHashMap<>();

    public OfferReadinessProbCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<OfferReadinessProbScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public OfferReadinessProbEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<OfferReadinessProbScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new OfferReadinessProbEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<OfferReadinessProbScenarioSpec> loadPhaseOneEntries() {
        List<OfferReadinessProbScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_001",
            "logistic_calibration_edgeboundary",
            "O_LOG_N_OFFERREADINESSPROB",
            "CloudInfra_OfferReadinessProb",
            33,
            2,
            1.15,
            96.0,
            "OfferReadinessProbEdgeBoundary_logistic_calibration_Probe_001"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_002",
            "dsa_speed_feature_faultrecovery",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "HyperScaleDB_OfferReadinessProb",
            65,
            3,
            1.3,
            91.7,
            "OfferReadinessProbFaultRecovery_dsa_speed_feature_Probe_002"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_003",
            "sysdesign_depth_shardrebalance",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "DevProductivity_OfferReadinessProb",
            103,
            4,
            1.45,
            87.0,
            "OfferReadinessProbShardRebalance_sysdesign_depth_Probe_003"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_004",
            "behavioral_floor_lockcontention",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "RealTimeAds_OfferReadinessProb",
            145,
            5,
            1.6,
            81.1,
            "OfferReadinessProbLockContention_behavioral_floor_Probe_004"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_005",
            "onsite_conversion_invariantaudit",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "DistributedKV_OfferReadinessProb",
            215,
            1,
            1.75,
            72.4,
            "OfferReadinessProbInvariantAudit_onsite_conversion_Probe_005"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_006",
            "logistic_calibration_failoverdrill",
            "O_1_CONST_OFFERREADINESSPROB",
            "CloudInfra_OfferReadinessProb",
            45,
            2,
            1.9,
            91.0,
            "OfferReadinessProbFailoverDrill_logistic_calibration_Probe_006"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_007",
            "dsa_speed_feature_productiontrace",
            "O_LOG_N_OFFERREADINESSPROB",
            "HyperScaleDB_OfferReadinessProb",
            63,
            3,
            2.05,
            96.0,
            "OfferReadinessProbProductionTrace_dsa_speed_feature_Probe_007"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_008",
            "sysdesign_depth_baseline",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "DevProductivity_OfferReadinessProb",
            95,
            4,
            2.2,
            93.1,
            "OfferReadinessProbBaseline_sysdesign_depth_Probe_008"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_009",
            "behavioral_floor_streamingload",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "RealTimeAds_OfferReadinessProb",
            133,
            5,
            1.0,
            88.4,
            "OfferReadinessProbStreamingLoad_behavioral_floor_Probe_009"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_010",
            "onsite_conversion_scaleout",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "DistributedKV_OfferReadinessProb",
            175,
            1,
            1.15,
            82.5,
            "OfferReadinessProbScaleOut_onsite_conversion_Probe_010"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_011",
            "logistic_calibration_latencybudget",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "CloudInfra_OfferReadinessProb",
            245,
            2,
            1.3,
            73.8,
            "OfferReadinessProbLatencyBudget_logistic_calibration_Probe_011"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_012",
            "dsa_speed_feature_memoryceiling",
            "O_1_CONST_OFFERREADINESSPROB",
            "HyperScaleDB_OfferReadinessProb",
            75,
            3,
            1.45,
            92.4,
            "OfferReadinessProbMemoryCeiling_dsa_speed_feature_Probe_012"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_013",
            "sysdesign_depth_regressioncheck",
            "O_LOG_N_OFFERREADINESSPROB",
            "DevProductivity_OfferReadinessProb",
            93,
            4,
            1.6,
            89.4,
            "OfferReadinessProbRegressionCheck_sysdesign_depth_Probe_013"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_014",
            "behavioral_floor_zerodowntime",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "RealTimeAds_OfferReadinessProb",
            125,
            5,
            1.75,
            94.5,
            "OfferReadinessProbZeroDowntime_behavioral_floor_Probe_014"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_015",
            "onsite_conversion_staffreview",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "DistributedKV_OfferReadinessProb",
            163,
            1,
            1.9,
            89.8,
            "OfferReadinessProbStaffReview_onsite_conversion_Probe_015"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_016",
            "logistic_calibration_edgeboundary",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "CloudInfra_OfferReadinessProb",
            205,
            2,
            2.05,
            83.9,
            "OfferReadinessProbEdgeBoundary_logistic_calibration_Probe_016"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_017",
            "dsa_speed_feature_faultrecovery",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "HyperScaleDB_OfferReadinessProb",
            190,
            3,
            2.2,
            75.2,
            "OfferReadinessProbFaultRecovery_dsa_speed_feature_Probe_017"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_018",
            "sysdesign_depth_shardrebalance",
            "O_1_CONST_OFFERREADINESSPROB",
            "DevProductivity_OfferReadinessProb",
            20,
            4,
            1.0,
            93.8,
            "OfferReadinessProbShardRebalance_sysdesign_depth_Probe_018"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_019",
            "behavioral_floor_lockcontention",
            "O_LOG_N_OFFERREADINESSPROB",
            "RealTimeAds_OfferReadinessProb",
            38,
            5,
            1.15,
            90.8,
            "OfferReadinessProbLockContention_behavioral_floor_Probe_019"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_020",
            "onsite_conversion_invariantaudit",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "DistributedKV_OfferReadinessProb",
            70,
            1,
            1.3,
            86.1,
            "OfferReadinessProbInvariantAudit_onsite_conversion_Probe_020"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_021",
            "logistic_calibration_failoverdrill",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "CloudInfra_OfferReadinessProb",
            108,
            2,
            1.45,
            91.2,
            "OfferReadinessProbFailoverDrill_logistic_calibration_Probe_021"
        ));
        return batch;
    }

    private static List<OfferReadinessProbScenarioSpec> loadPhaseTwoEntries() {
        List<OfferReadinessProbScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_022",
            "dsa_speed_feature_lockcontention",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "FinTechLedger_OfferReadinessProb",
            215,
            3,
            1.6,
            78.0,
            "OfferReadinessProbLockContention_dsa_speed_feature_Probe_022"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_023",
            "sysdesign_depth_invariantaudit",
            "O_1_CONST_OFFERREADINESSPROB",
            "EdgeSecurity_OfferReadinessProb",
            45,
            4,
            1.75,
            96.0,
            "OfferReadinessProbInvariantAudit_sysdesign_depth_Probe_023"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_024",
            "behavioral_floor_failoverdrill",
            "O_LOG_N_OFFERREADINESSPROB",
            "CorePlatform_OfferReadinessProb",
            63,
            5,
            1.9,
            93.6,
            "OfferReadinessProbFailoverDrill_behavioral_floor_Probe_024"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_025",
            "onsite_conversion_productiontrace",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "AutonomousML_OfferReadinessProb",
            95,
            1,
            2.05,
            88.9,
            "OfferReadinessProbProductionTrace_onsite_conversion_Probe_025"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_026",
            "logistic_calibration_baseline",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "StreamIngest_OfferReadinessProb",
            133,
            2,
            2.2,
            84.2,
            "OfferReadinessProbBaseline_logistic_calibration_Probe_026"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_027",
            "dsa_speed_feature_streamingload",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "FinTechLedger_OfferReadinessProb",
            175,
            3,
            1.0,
            78.3,
            "OfferReadinessProbStreamingLoad_dsa_speed_feature_Probe_027"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_028",
            "sysdesign_depth_scaleout",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "EdgeSecurity_OfferReadinessProb",
            245,
            4,
            1.15,
            79.4,
            "OfferReadinessProbScaleOut_sysdesign_depth_Probe_028"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_029",
            "behavioral_floor_latencybudget",
            "O_1_CONST_OFFERREADINESSPROB",
            "CorePlatform_OfferReadinessProb",
            75,
            5,
            1.3,
            96.0,
            "OfferReadinessProbLatencyBudget_behavioral_floor_Probe_029"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_030",
            "onsite_conversion_memoryceiling",
            "O_LOG_N_OFFERREADINESSPROB",
            "AutonomousML_OfferReadinessProb",
            93,
            1,
            1.45,
            95.0,
            "OfferReadinessProbMemoryCeiling_onsite_conversion_Probe_030"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_031",
            "logistic_calibration_regressioncheck",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "StreamIngest_OfferReadinessProb",
            125,
            2,
            1.6,
            90.3,
            "OfferReadinessProbRegressionCheck_logistic_calibration_Probe_031"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_032",
            "dsa_speed_feature_zerodowntime",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "FinTechLedger_OfferReadinessProb",
            163,
            3,
            1.75,
            85.6,
            "OfferReadinessProbZeroDowntime_dsa_speed_feature_Probe_032"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_033",
            "sysdesign_depth_staffreview",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "EdgeSecurity_OfferReadinessProb",
            205,
            4,
            1.9,
            79.7,
            "OfferReadinessProbStaffReview_sysdesign_depth_Probe_033"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_034",
            "behavioral_floor_edgeboundary",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "CorePlatform_OfferReadinessProb",
            190,
            5,
            2.05,
            71.0,
            "OfferReadinessProbEdgeBoundary_behavioral_floor_Probe_034"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_035",
            "onsite_conversion_faultrecovery",
            "O_1_CONST_OFFERREADINESSPROB",
            "AutonomousML_OfferReadinessProb",
            20,
            1,
            2.2,
            96.0,
            "OfferReadinessProbFaultRecovery_onsite_conversion_Probe_035"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_036",
            "logistic_calibration_shardrebalance",
            "O_LOG_N_OFFERREADINESSPROB",
            "StreamIngest_OfferReadinessProb",
            38,
            2,
            1.0,
            96.0,
            "OfferReadinessProbShardRebalance_logistic_calibration_Probe_036"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_037",
            "dsa_speed_feature_lockcontention",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "FinTechLedger_OfferReadinessProb",
            70,
            3,
            1.15,
            91.7,
            "OfferReadinessProbLockContention_dsa_speed_feature_Probe_037"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_038",
            "sysdesign_depth_invariantaudit",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "EdgeSecurity_OfferReadinessProb",
            108,
            4,
            1.3,
            87.0,
            "OfferReadinessProbInvariantAudit_sysdesign_depth_Probe_038"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_039",
            "behavioral_floor_failoverdrill",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "CorePlatform_OfferReadinessProb",
            150,
            5,
            1.45,
            81.1,
            "OfferReadinessProbFailoverDrill_behavioral_floor_Probe_039"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_040",
            "onsite_conversion_productiontrace",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "AutonomousML_OfferReadinessProb",
            220,
            1,
            1.6,
            72.4,
            "OfferReadinessProbProductionTrace_onsite_conversion_Probe_040"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_041",
            "logistic_calibration_baseline",
            "O_1_CONST_OFFERREADINESSPROB",
            "StreamIngest_OfferReadinessProb",
            50,
            2,
            1.75,
            91.0,
            "OfferReadinessProbBaseline_logistic_calibration_Probe_041"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_042",
            "dsa_speed_feature_streamingload",
            "O_LOG_N_OFFERREADINESSPROB",
            "FinTechLedger_OfferReadinessProb",
            68,
            3,
            1.9,
            96.0,
            "OfferReadinessProbStreamingLoad_dsa_speed_feature_Probe_042"
        ));
        return batch;
    }

    private static List<OfferReadinessProbScenarioSpec> loadPhaseThreeEntries() {
        List<OfferReadinessProbScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_043",
            "sysdesign_depth_productiontrace",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "RealTimeAds_OfferReadinessProb",
            133,
            4,
            2.05,
            89.8,
            "OfferReadinessProbProductionTrace_sysdesign_depth_Probe_043"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_044",
            "behavioral_floor_baseline",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "DistributedKV_OfferReadinessProb",
            175,
            5,
            2.2,
            83.9,
            "OfferReadinessProbBaseline_behavioral_floor_Probe_044"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_045",
            "onsite_conversion_streamingload",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "CloudInfra_OfferReadinessProb",
            245,
            1,
            1.0,
            75.2,
            "OfferReadinessProbStreamingLoad_onsite_conversion_Probe_045"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_046",
            "logistic_calibration_scaleout",
            "O_1_CONST_OFFERREADINESSPROB",
            "HyperScaleDB_OfferReadinessProb",
            75,
            2,
            1.15,
            93.8,
            "OfferReadinessProbScaleOut_logistic_calibration_Probe_046"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_047",
            "dsa_speed_feature_latencybudget",
            "O_LOG_N_OFFERREADINESSPROB",
            "DevProductivity_OfferReadinessProb",
            93,
            3,
            1.3,
            90.8,
            "OfferReadinessProbLatencyBudget_dsa_speed_feature_Probe_047"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_048",
            "sysdesign_depth_memoryceiling",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "RealTimeAds_OfferReadinessProb",
            125,
            4,
            1.45,
            86.1,
            "OfferReadinessProbMemoryCeiling_sysdesign_depth_Probe_048"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_049",
            "behavioral_floor_regressioncheck",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "DistributedKV_OfferReadinessProb",
            163,
            5,
            1.6,
            91.2,
            "OfferReadinessProbRegressionCheck_behavioral_floor_Probe_049"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_050",
            "onsite_conversion_zerodowntime",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "CloudInfra_OfferReadinessProb",
            205,
            1,
            1.75,
            85.3,
            "OfferReadinessProbZeroDowntime_onsite_conversion_Probe_050"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_051",
            "logistic_calibration_staffreview",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "HyperScaleDB_OfferReadinessProb",
            190,
            2,
            1.9,
            76.6,
            "OfferReadinessProbStaffReview_logistic_calibration_Probe_051"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_052",
            "dsa_speed_feature_edgeboundary",
            "O_1_CONST_OFFERREADINESSPROB",
            "DevProductivity_OfferReadinessProb",
            20,
            3,
            2.05,
            95.2,
            "OfferReadinessProbEdgeBoundary_dsa_speed_feature_Probe_052"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_053",
            "sysdesign_depth_faultrecovery",
            "O_LOG_N_OFFERREADINESSPROB",
            "RealTimeAds_OfferReadinessProb",
            38,
            4,
            2.2,
            92.2,
            "OfferReadinessProbFaultRecovery_sysdesign_depth_Probe_053"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_054",
            "behavioral_floor_shardrebalance",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "DistributedKV_OfferReadinessProb",
            70,
            5,
            1.0,
            87.5,
            "OfferReadinessProbShardRebalance_behavioral_floor_Probe_054"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_055",
            "onsite_conversion_lockcontention",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "CloudInfra_OfferReadinessProb",
            108,
            1,
            1.15,
            82.8,
            "OfferReadinessProbLockContention_onsite_conversion_Probe_055"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_056",
            "logistic_calibration_invariantaudit",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "HyperScaleDB_OfferReadinessProb",
            150,
            2,
            1.3,
            86.7,
            "OfferReadinessProbInvariantAudit_logistic_calibration_Probe_056"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_057",
            "dsa_speed_feature_failoverdrill",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "DevProductivity_OfferReadinessProb",
            220,
            3,
            1.45,
            78.0,
            "OfferReadinessProbFailoverDrill_dsa_speed_feature_Probe_057"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_058",
            "sysdesign_depth_productiontrace",
            "O_1_CONST_OFFERREADINESSPROB",
            "RealTimeAds_OfferReadinessProb",
            50,
            4,
            1.6,
            96.0,
            "OfferReadinessProbProductionTrace_sysdesign_depth_Probe_058"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_059",
            "behavioral_floor_baseline",
            "O_LOG_N_OFFERREADINESSPROB",
            "DistributedKV_OfferReadinessProb",
            68,
            5,
            1.75,
            93.6,
            "OfferReadinessProbBaseline_behavioral_floor_Probe_059"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_060",
            "onsite_conversion_streamingload",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "CloudInfra_OfferReadinessProb",
            100,
            1,
            1.9,
            88.9,
            "OfferReadinessProbStreamingLoad_onsite_conversion_Probe_060"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_061",
            "logistic_calibration_scaleout",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "HyperScaleDB_OfferReadinessProb",
            138,
            2,
            2.05,
            84.2,
            "OfferReadinessProbScaleOut_logistic_calibration_Probe_061"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_062",
            "dsa_speed_feature_latencybudget",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "DevProductivity_OfferReadinessProb",
            180,
            3,
            2.2,
            78.3,
            "OfferReadinessProbLatencyBudget_dsa_speed_feature_Probe_062"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_063",
            "sysdesign_depth_memoryceiling",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "RealTimeAds_OfferReadinessProb",
            250,
            4,
            1.0,
            79.4,
            "OfferReadinessProbMemoryCeiling_sysdesign_depth_Probe_063"
        ));
        return batch;
    }

    private static List<OfferReadinessProbScenarioSpec> loadPhaseFourEntries() {
        List<OfferReadinessProbScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_064",
            "behavioral_floor_scaleout",
            "O_LOG_N_OFFERREADINESSPROB",
            "AutonomousML_OfferReadinessProb",
            93,
            5,
            1.15,
            96.0,
            "OfferReadinessProbScaleOut_behavioral_floor_Probe_064"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_065",
            "onsite_conversion_latencybudget",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "StreamIngest_OfferReadinessProb",
            125,
            1,
            1.3,
            91.7,
            "OfferReadinessProbLatencyBudget_onsite_conversion_Probe_065"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_066",
            "logistic_calibration_memoryceiling",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "FinTechLedger_OfferReadinessProb",
            163,
            2,
            1.45,
            87.0,
            "OfferReadinessProbMemoryCeiling_logistic_calibration_Probe_066"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_067",
            "dsa_speed_feature_regressioncheck",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "EdgeSecurity_OfferReadinessProb",
            205,
            3,
            1.6,
            81.1,
            "OfferReadinessProbRegressionCheck_dsa_speed_feature_Probe_067"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_068",
            "sysdesign_depth_zerodowntime",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "CorePlatform_OfferReadinessProb",
            190,
            4,
            1.75,
            72.4,
            "OfferReadinessProbZeroDowntime_sysdesign_depth_Probe_068"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_069",
            "behavioral_floor_staffreview",
            "O_1_CONST_OFFERREADINESSPROB",
            "AutonomousML_OfferReadinessProb",
            20,
            5,
            1.9,
            91.0,
            "OfferReadinessProbStaffReview_behavioral_floor_Probe_069"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_070",
            "onsite_conversion_edgeboundary",
            "O_LOG_N_OFFERREADINESSPROB",
            "StreamIngest_OfferReadinessProb",
            38,
            1,
            2.05,
            96.0,
            "OfferReadinessProbEdgeBoundary_onsite_conversion_Probe_070"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_071",
            "logistic_calibration_faultrecovery",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "FinTechLedger_OfferReadinessProb",
            70,
            2,
            2.2,
            93.1,
            "OfferReadinessProbFaultRecovery_logistic_calibration_Probe_071"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_072",
            "dsa_speed_feature_shardrebalance",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "EdgeSecurity_OfferReadinessProb",
            108,
            3,
            1.0,
            88.4,
            "OfferReadinessProbShardRebalance_dsa_speed_feature_Probe_072"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_073",
            "sysdesign_depth_lockcontention",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "CorePlatform_OfferReadinessProb",
            150,
            4,
            1.15,
            82.5,
            "OfferReadinessProbLockContention_sysdesign_depth_Probe_073"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_074",
            "behavioral_floor_invariantaudit",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "AutonomousML_OfferReadinessProb",
            220,
            5,
            1.3,
            73.8,
            "OfferReadinessProbInvariantAudit_behavioral_floor_Probe_074"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_075",
            "onsite_conversion_failoverdrill",
            "O_1_CONST_OFFERREADINESSPROB",
            "StreamIngest_OfferReadinessProb",
            50,
            1,
            1.45,
            92.4,
            "OfferReadinessProbFailoverDrill_onsite_conversion_Probe_075"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_076",
            "logistic_calibration_productiontrace",
            "O_LOG_N_OFFERREADINESSPROB",
            "FinTechLedger_OfferReadinessProb",
            68,
            2,
            1.6,
            89.4,
            "OfferReadinessProbProductionTrace_logistic_calibration_Probe_076"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_077",
            "dsa_speed_feature_baseline",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "EdgeSecurity_OfferReadinessProb",
            100,
            3,
            1.75,
            94.5,
            "OfferReadinessProbBaseline_dsa_speed_feature_Probe_077"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_078",
            "sysdesign_depth_streamingload",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "CorePlatform_OfferReadinessProb",
            138,
            4,
            1.9,
            89.8,
            "OfferReadinessProbStreamingLoad_sysdesign_depth_Probe_078"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_079",
            "behavioral_floor_scaleout",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "AutonomousML_OfferReadinessProb",
            180,
            5,
            2.05,
            83.9,
            "OfferReadinessProbScaleOut_behavioral_floor_Probe_079"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_080",
            "onsite_conversion_latencybudget",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "StreamIngest_OfferReadinessProb",
            250,
            1,
            2.2,
            75.2,
            "OfferReadinessProbLatencyBudget_onsite_conversion_Probe_080"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_081",
            "logistic_calibration_memoryceiling",
            "O_1_CONST_OFFERREADINESSPROB",
            "FinTechLedger_OfferReadinessProb",
            80,
            2,
            1.0,
            93.8,
            "OfferReadinessProbMemoryCeiling_logistic_calibration_Probe_081"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_082",
            "dsa_speed_feature_regressioncheck",
            "O_LOG_N_OFFERREADINESSPROB",
            "EdgeSecurity_OfferReadinessProb",
            98,
            3,
            1.15,
            90.8,
            "OfferReadinessProbRegressionCheck_dsa_speed_feature_Probe_082"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_083",
            "sysdesign_depth_zerodowntime",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "CorePlatform_OfferReadinessProb",
            130,
            4,
            1.3,
            86.1,
            "OfferReadinessProbZeroDowntime_sysdesign_depth_Probe_083"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_084",
            "behavioral_floor_staffreview",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "AutonomousML_OfferReadinessProb",
            168,
            5,
            1.45,
            91.2,
            "OfferReadinessProbStaffReview_behavioral_floor_Probe_084"
        ));
        return batch;
    }

    private static List<OfferReadinessProbScenarioSpec> loadPhaseFiveEntries() {
        List<OfferReadinessProbScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_085",
            "onsite_conversion_regressioncheck",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "HyperScaleDB_OfferReadinessProb",
            190,
            1,
            1.6,
            78.0,
            "OfferReadinessProbRegressionCheck_onsite_conversion_Probe_085"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_086",
            "logistic_calibration_zerodowntime",
            "O_1_CONST_OFFERREADINESSPROB",
            "DevProductivity_OfferReadinessProb",
            20,
            2,
            1.75,
            96.0,
            "OfferReadinessProbZeroDowntime_logistic_calibration_Probe_086"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_087",
            "dsa_speed_feature_staffreview",
            "O_LOG_N_OFFERREADINESSPROB",
            "RealTimeAds_OfferReadinessProb",
            38,
            3,
            1.9,
            93.6,
            "OfferReadinessProbStaffReview_dsa_speed_feature_Probe_087"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_088",
            "sysdesign_depth_edgeboundary",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "DistributedKV_OfferReadinessProb",
            70,
            4,
            2.05,
            88.9,
            "OfferReadinessProbEdgeBoundary_sysdesign_depth_Probe_088"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_089",
            "behavioral_floor_faultrecovery",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "CloudInfra_OfferReadinessProb",
            108,
            5,
            2.2,
            84.2,
            "OfferReadinessProbFaultRecovery_behavioral_floor_Probe_089"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_090",
            "onsite_conversion_shardrebalance",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "HyperScaleDB_OfferReadinessProb",
            150,
            1,
            1.0,
            78.3,
            "OfferReadinessProbShardRebalance_onsite_conversion_Probe_090"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_091",
            "logistic_calibration_lockcontention",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "DevProductivity_OfferReadinessProb",
            220,
            2,
            1.15,
            79.4,
            "OfferReadinessProbLockContention_logistic_calibration_Probe_091"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_092",
            "dsa_speed_feature_invariantaudit",
            "O_1_CONST_OFFERREADINESSPROB",
            "RealTimeAds_OfferReadinessProb",
            50,
            3,
            1.3,
            96.0,
            "OfferReadinessProbInvariantAudit_dsa_speed_feature_Probe_092"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_093",
            "sysdesign_depth_failoverdrill",
            "O_LOG_N_OFFERREADINESSPROB",
            "DistributedKV_OfferReadinessProb",
            68,
            4,
            1.45,
            95.0,
            "OfferReadinessProbFailoverDrill_sysdesign_depth_Probe_093"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_094",
            "behavioral_floor_productiontrace",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "CloudInfra_OfferReadinessProb",
            100,
            5,
            1.6,
            90.3,
            "OfferReadinessProbProductionTrace_behavioral_floor_Probe_094"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_095",
            "onsite_conversion_baseline",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "HyperScaleDB_OfferReadinessProb",
            138,
            1,
            1.75,
            85.6,
            "OfferReadinessProbBaseline_onsite_conversion_Probe_095"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_096",
            "logistic_calibration_streamingload",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "DevProductivity_OfferReadinessProb",
            180,
            2,
            1.9,
            79.7,
            "OfferReadinessProbStreamingLoad_logistic_calibration_Probe_096"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_097",
            "dsa_speed_feature_scaleout",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "RealTimeAds_OfferReadinessProb",
            250,
            3,
            2.05,
            71.0,
            "OfferReadinessProbScaleOut_dsa_speed_feature_Probe_097"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_098",
            "sysdesign_depth_latencybudget",
            "O_1_CONST_OFFERREADINESSPROB",
            "DistributedKV_OfferReadinessProb",
            80,
            4,
            2.2,
            96.0,
            "OfferReadinessProbLatencyBudget_sysdesign_depth_Probe_098"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_099",
            "behavioral_floor_memoryceiling",
            "O_LOG_N_OFFERREADINESSPROB",
            "CloudInfra_OfferReadinessProb",
            98,
            5,
            1.0,
            96.0,
            "OfferReadinessProbMemoryCeiling_behavioral_floor_Probe_099"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_100",
            "onsite_conversion_regressioncheck",
            "O_N_LINEAR_OFFERREADINESSPROB",
            "HyperScaleDB_OfferReadinessProb",
            130,
            1,
            1.15,
            91.7,
            "OfferReadinessProbRegressionCheck_onsite_conversion_Probe_100"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_logistic_calibration_101",
            "logistic_calibration_zerodowntime",
            "O_N_LOG_N_OFFERREADINESSPROB",
            "DevProductivity_OfferReadinessProb",
            168,
            2,
            1.3,
            87.0,
            "OfferReadinessProbZeroDowntime_logistic_calibration_Probe_101"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_dsa_speed_feature_102",
            "dsa_speed_feature_staffreview",
            "O_N_SQRT_N_OFFERREADINESSPROB",
            "RealTimeAds_OfferReadinessProb",
            125,
            3,
            1.45,
            81.1,
            "OfferReadinessProbStaffReview_dsa_speed_feature_Probe_102"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_sysdesign_depth_103",
            "sysdesign_depth_edgeboundary",
            "O_N_2_QUAD_OFFERREADINESSPROB",
            "DistributedKV_OfferReadinessProb",
            195,
            4,
            1.6,
            72.4,
            "OfferReadinessProbEdgeBoundary_sysdesign_depth_Probe_103"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_behavioral_floor_104",
            "behavioral_floor_faultrecovery",
            "O_1_CONST_OFFERREADINESSPROB",
            "CloudInfra_OfferReadinessProb",
            25,
            5,
            1.75,
            91.0,
            "OfferReadinessProbFaultRecovery_behavioral_floor_Probe_104"
        ));
        batch.add(new OfferReadinessProbScenarioSpec(
            "offer_readiness_prob_onsite_conversion_105",
            "onsite_conversion_shardrebalance",
            "O_LOG_N_OFFERREADINESSPROB",
            "HyperScaleDB_OfferReadinessProb",
            43,
            1,
            1.9,
            96.0,
            "OfferReadinessProbShardRebalance_onsite_conversion_Probe_105"
        ));
        return batch;
    }

    public double computeOfferReadinessProbLogisticCalibrationMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for OfferReadinessProb.logistic_calibration");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeOfferReadinessProbDsaSpeedFeatureMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for OfferReadinessProb.dsa_speed_feature");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeOfferReadinessProbSysdesignDepthMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for OfferReadinessProb.sysdesign_depth");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeOfferReadinessProbBehavioralFloorMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for OfferReadinessProb.behavioral_floor");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeOfferReadinessProbOnsiteConversionMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for OfferReadinessProb.onsite_conversion");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
