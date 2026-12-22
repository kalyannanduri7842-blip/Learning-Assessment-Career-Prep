package com.skillforge.curriculum.careeranalytics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class MentorRoiAttributionCurriculumModule {

    public record MentorRoiAttributionScenarioSpec(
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

    public record MentorRoiAttributionEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<MentorRoiAttributionScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, MentorRoiAttributionScenarioSpec> registryIndex = new LinkedHashMap<>();

    public MentorRoiAttributionCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<MentorRoiAttributionScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public MentorRoiAttributionEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<MentorRoiAttributionScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new MentorRoiAttributionEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<MentorRoiAttributionScenarioSpec> loadPhaseOneEntries() {
        List<MentorRoiAttributionScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_001",
            "uplift_propensity_edgeboundary",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "CloudInfra_MentorRoiAttribution",
            33,
            2,
            1.15,
            96.0,
            "MentorRoiAttributionEdgeBoundary_uplift_propensity_Probe_001"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_002",
            "session_frequency_faultrecovery",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "HyperScaleDB_MentorRoiAttribution",
            65,
            3,
            1.3,
            91.7,
            "MentorRoiAttributionFaultRecovery_session_frequency_Probe_002"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_003",
            "action_item_close_shardrebalance",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "DevProductivity_MentorRoiAttribution",
            103,
            4,
            1.45,
            87.0,
            "MentorRoiAttributionShardRebalance_action_item_close_Probe_003"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_004",
            "rubric_delta_gain_lockcontention",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "RealTimeAds_MentorRoiAttribution",
            145,
            5,
            1.6,
            81.1,
            "MentorRoiAttributionLockContention_rubric_delta_gain_Probe_004"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_005",
            "satisfaction_nps_invariantaudit",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "DistributedKV_MentorRoiAttribution",
            215,
            1,
            1.75,
            72.4,
            "MentorRoiAttributionInvariantAudit_satisfaction_nps_Probe_005"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_006",
            "uplift_propensity_failoverdrill",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "CloudInfra_MentorRoiAttribution",
            45,
            2,
            1.9,
            91.0,
            "MentorRoiAttributionFailoverDrill_uplift_propensity_Probe_006"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_007",
            "session_frequency_productiontrace",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "HyperScaleDB_MentorRoiAttribution",
            63,
            3,
            2.05,
            96.0,
            "MentorRoiAttributionProductionTrace_session_frequency_Probe_007"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_008",
            "action_item_close_baseline",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "DevProductivity_MentorRoiAttribution",
            95,
            4,
            2.2,
            93.1,
            "MentorRoiAttributionBaseline_action_item_close_Probe_008"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_009",
            "rubric_delta_gain_streamingload",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "RealTimeAds_MentorRoiAttribution",
            133,
            5,
            1.0,
            88.4,
            "MentorRoiAttributionStreamingLoad_rubric_delta_gain_Probe_009"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_010",
            "satisfaction_nps_scaleout",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "DistributedKV_MentorRoiAttribution",
            175,
            1,
            1.15,
            82.5,
            "MentorRoiAttributionScaleOut_satisfaction_nps_Probe_010"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_011",
            "uplift_propensity_latencybudget",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "CloudInfra_MentorRoiAttribution",
            245,
            2,
            1.3,
            73.8,
            "MentorRoiAttributionLatencyBudget_uplift_propensity_Probe_011"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_012",
            "session_frequency_memoryceiling",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "HyperScaleDB_MentorRoiAttribution",
            75,
            3,
            1.45,
            92.4,
            "MentorRoiAttributionMemoryCeiling_session_frequency_Probe_012"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_013",
            "action_item_close_regressioncheck",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "DevProductivity_MentorRoiAttribution",
            93,
            4,
            1.6,
            89.4,
            "MentorRoiAttributionRegressionCheck_action_item_close_Probe_013"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_014",
            "rubric_delta_gain_zerodowntime",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "RealTimeAds_MentorRoiAttribution",
            125,
            5,
            1.75,
            94.5,
            "MentorRoiAttributionZeroDowntime_rubric_delta_gain_Probe_014"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_015",
            "satisfaction_nps_staffreview",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "DistributedKV_MentorRoiAttribution",
            163,
            1,
            1.9,
            89.8,
            "MentorRoiAttributionStaffReview_satisfaction_nps_Probe_015"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_016",
            "uplift_propensity_edgeboundary",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "CloudInfra_MentorRoiAttribution",
            205,
            2,
            2.05,
            83.9,
            "MentorRoiAttributionEdgeBoundary_uplift_propensity_Probe_016"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_017",
            "session_frequency_faultrecovery",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "HyperScaleDB_MentorRoiAttribution",
            190,
            3,
            2.2,
            75.2,
            "MentorRoiAttributionFaultRecovery_session_frequency_Probe_017"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_018",
            "action_item_close_shardrebalance",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "DevProductivity_MentorRoiAttribution",
            20,
            4,
            1.0,
            93.8,
            "MentorRoiAttributionShardRebalance_action_item_close_Probe_018"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_019",
            "rubric_delta_gain_lockcontention",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "RealTimeAds_MentorRoiAttribution",
            38,
            5,
            1.15,
            90.8,
            "MentorRoiAttributionLockContention_rubric_delta_gain_Probe_019"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_020",
            "satisfaction_nps_invariantaudit",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "DistributedKV_MentorRoiAttribution",
            70,
            1,
            1.3,
            86.1,
            "MentorRoiAttributionInvariantAudit_satisfaction_nps_Probe_020"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_021",
            "uplift_propensity_failoverdrill",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "CloudInfra_MentorRoiAttribution",
            108,
            2,
            1.45,
            91.2,
            "MentorRoiAttributionFailoverDrill_uplift_propensity_Probe_021"
        ));
        return batch;
    }

    private static List<MentorRoiAttributionScenarioSpec> loadPhaseTwoEntries() {
        List<MentorRoiAttributionScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_022",
            "session_frequency_lockcontention",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "FinTechLedger_MentorRoiAttribution",
            215,
            3,
            1.6,
            78.0,
            "MentorRoiAttributionLockContention_session_frequency_Probe_022"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_023",
            "action_item_close_invariantaudit",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "EdgeSecurity_MentorRoiAttribution",
            45,
            4,
            1.75,
            96.0,
            "MentorRoiAttributionInvariantAudit_action_item_close_Probe_023"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_024",
            "rubric_delta_gain_failoverdrill",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "CorePlatform_MentorRoiAttribution",
            63,
            5,
            1.9,
            93.6,
            "MentorRoiAttributionFailoverDrill_rubric_delta_gain_Probe_024"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_025",
            "satisfaction_nps_productiontrace",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "AutonomousML_MentorRoiAttribution",
            95,
            1,
            2.05,
            88.9,
            "MentorRoiAttributionProductionTrace_satisfaction_nps_Probe_025"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_026",
            "uplift_propensity_baseline",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "StreamIngest_MentorRoiAttribution",
            133,
            2,
            2.2,
            84.2,
            "MentorRoiAttributionBaseline_uplift_propensity_Probe_026"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_027",
            "session_frequency_streamingload",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "FinTechLedger_MentorRoiAttribution",
            175,
            3,
            1.0,
            78.3,
            "MentorRoiAttributionStreamingLoad_session_frequency_Probe_027"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_028",
            "action_item_close_scaleout",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "EdgeSecurity_MentorRoiAttribution",
            245,
            4,
            1.15,
            79.4,
            "MentorRoiAttributionScaleOut_action_item_close_Probe_028"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_029",
            "rubric_delta_gain_latencybudget",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "CorePlatform_MentorRoiAttribution",
            75,
            5,
            1.3,
            96.0,
            "MentorRoiAttributionLatencyBudget_rubric_delta_gain_Probe_029"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_030",
            "satisfaction_nps_memoryceiling",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "AutonomousML_MentorRoiAttribution",
            93,
            1,
            1.45,
            95.0,
            "MentorRoiAttributionMemoryCeiling_satisfaction_nps_Probe_030"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_031",
            "uplift_propensity_regressioncheck",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "StreamIngest_MentorRoiAttribution",
            125,
            2,
            1.6,
            90.3,
            "MentorRoiAttributionRegressionCheck_uplift_propensity_Probe_031"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_032",
            "session_frequency_zerodowntime",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "FinTechLedger_MentorRoiAttribution",
            163,
            3,
            1.75,
            85.6,
            "MentorRoiAttributionZeroDowntime_session_frequency_Probe_032"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_033",
            "action_item_close_staffreview",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "EdgeSecurity_MentorRoiAttribution",
            205,
            4,
            1.9,
            79.7,
            "MentorRoiAttributionStaffReview_action_item_close_Probe_033"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_034",
            "rubric_delta_gain_edgeboundary",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "CorePlatform_MentorRoiAttribution",
            190,
            5,
            2.05,
            71.0,
            "MentorRoiAttributionEdgeBoundary_rubric_delta_gain_Probe_034"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_035",
            "satisfaction_nps_faultrecovery",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "AutonomousML_MentorRoiAttribution",
            20,
            1,
            2.2,
            96.0,
            "MentorRoiAttributionFaultRecovery_satisfaction_nps_Probe_035"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_036",
            "uplift_propensity_shardrebalance",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "StreamIngest_MentorRoiAttribution",
            38,
            2,
            1.0,
            96.0,
            "MentorRoiAttributionShardRebalance_uplift_propensity_Probe_036"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_037",
            "session_frequency_lockcontention",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "FinTechLedger_MentorRoiAttribution",
            70,
            3,
            1.15,
            91.7,
            "MentorRoiAttributionLockContention_session_frequency_Probe_037"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_038",
            "action_item_close_invariantaudit",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "EdgeSecurity_MentorRoiAttribution",
            108,
            4,
            1.3,
            87.0,
            "MentorRoiAttributionInvariantAudit_action_item_close_Probe_038"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_039",
            "rubric_delta_gain_failoverdrill",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "CorePlatform_MentorRoiAttribution",
            150,
            5,
            1.45,
            81.1,
            "MentorRoiAttributionFailoverDrill_rubric_delta_gain_Probe_039"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_040",
            "satisfaction_nps_productiontrace",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "AutonomousML_MentorRoiAttribution",
            220,
            1,
            1.6,
            72.4,
            "MentorRoiAttributionProductionTrace_satisfaction_nps_Probe_040"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_041",
            "uplift_propensity_baseline",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "StreamIngest_MentorRoiAttribution",
            50,
            2,
            1.75,
            91.0,
            "MentorRoiAttributionBaseline_uplift_propensity_Probe_041"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_042",
            "session_frequency_streamingload",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "FinTechLedger_MentorRoiAttribution",
            68,
            3,
            1.9,
            96.0,
            "MentorRoiAttributionStreamingLoad_session_frequency_Probe_042"
        ));
        return batch;
    }

    private static List<MentorRoiAttributionScenarioSpec> loadPhaseThreeEntries() {
        List<MentorRoiAttributionScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_043",
            "action_item_close_productiontrace",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "RealTimeAds_MentorRoiAttribution",
            133,
            4,
            2.05,
            89.8,
            "MentorRoiAttributionProductionTrace_action_item_close_Probe_043"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_044",
            "rubric_delta_gain_baseline",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "DistributedKV_MentorRoiAttribution",
            175,
            5,
            2.2,
            83.9,
            "MentorRoiAttributionBaseline_rubric_delta_gain_Probe_044"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_045",
            "satisfaction_nps_streamingload",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "CloudInfra_MentorRoiAttribution",
            245,
            1,
            1.0,
            75.2,
            "MentorRoiAttributionStreamingLoad_satisfaction_nps_Probe_045"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_046",
            "uplift_propensity_scaleout",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "HyperScaleDB_MentorRoiAttribution",
            75,
            2,
            1.15,
            93.8,
            "MentorRoiAttributionScaleOut_uplift_propensity_Probe_046"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_047",
            "session_frequency_latencybudget",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "DevProductivity_MentorRoiAttribution",
            93,
            3,
            1.3,
            90.8,
            "MentorRoiAttributionLatencyBudget_session_frequency_Probe_047"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_048",
            "action_item_close_memoryceiling",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "RealTimeAds_MentorRoiAttribution",
            125,
            4,
            1.45,
            86.1,
            "MentorRoiAttributionMemoryCeiling_action_item_close_Probe_048"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_049",
            "rubric_delta_gain_regressioncheck",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "DistributedKV_MentorRoiAttribution",
            163,
            5,
            1.6,
            91.2,
            "MentorRoiAttributionRegressionCheck_rubric_delta_gain_Probe_049"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_050",
            "satisfaction_nps_zerodowntime",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "CloudInfra_MentorRoiAttribution",
            205,
            1,
            1.75,
            85.3,
            "MentorRoiAttributionZeroDowntime_satisfaction_nps_Probe_050"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_051",
            "uplift_propensity_staffreview",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "HyperScaleDB_MentorRoiAttribution",
            190,
            2,
            1.9,
            76.6,
            "MentorRoiAttributionStaffReview_uplift_propensity_Probe_051"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_052",
            "session_frequency_edgeboundary",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "DevProductivity_MentorRoiAttribution",
            20,
            3,
            2.05,
            95.2,
            "MentorRoiAttributionEdgeBoundary_session_frequency_Probe_052"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_053",
            "action_item_close_faultrecovery",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "RealTimeAds_MentorRoiAttribution",
            38,
            4,
            2.2,
            92.2,
            "MentorRoiAttributionFaultRecovery_action_item_close_Probe_053"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_054",
            "rubric_delta_gain_shardrebalance",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "DistributedKV_MentorRoiAttribution",
            70,
            5,
            1.0,
            87.5,
            "MentorRoiAttributionShardRebalance_rubric_delta_gain_Probe_054"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_055",
            "satisfaction_nps_lockcontention",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "CloudInfra_MentorRoiAttribution",
            108,
            1,
            1.15,
            82.8,
            "MentorRoiAttributionLockContention_satisfaction_nps_Probe_055"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_056",
            "uplift_propensity_invariantaudit",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "HyperScaleDB_MentorRoiAttribution",
            150,
            2,
            1.3,
            86.7,
            "MentorRoiAttributionInvariantAudit_uplift_propensity_Probe_056"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_057",
            "session_frequency_failoverdrill",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "DevProductivity_MentorRoiAttribution",
            220,
            3,
            1.45,
            78.0,
            "MentorRoiAttributionFailoverDrill_session_frequency_Probe_057"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_058",
            "action_item_close_productiontrace",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "RealTimeAds_MentorRoiAttribution",
            50,
            4,
            1.6,
            96.0,
            "MentorRoiAttributionProductionTrace_action_item_close_Probe_058"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_059",
            "rubric_delta_gain_baseline",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "DistributedKV_MentorRoiAttribution",
            68,
            5,
            1.75,
            93.6,
            "MentorRoiAttributionBaseline_rubric_delta_gain_Probe_059"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_060",
            "satisfaction_nps_streamingload",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "CloudInfra_MentorRoiAttribution",
            100,
            1,
            1.9,
            88.9,
            "MentorRoiAttributionStreamingLoad_satisfaction_nps_Probe_060"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_061",
            "uplift_propensity_scaleout",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "HyperScaleDB_MentorRoiAttribution",
            138,
            2,
            2.05,
            84.2,
            "MentorRoiAttributionScaleOut_uplift_propensity_Probe_061"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_062",
            "session_frequency_latencybudget",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "DevProductivity_MentorRoiAttribution",
            180,
            3,
            2.2,
            78.3,
            "MentorRoiAttributionLatencyBudget_session_frequency_Probe_062"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_063",
            "action_item_close_memoryceiling",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "RealTimeAds_MentorRoiAttribution",
            250,
            4,
            1.0,
            79.4,
            "MentorRoiAttributionMemoryCeiling_action_item_close_Probe_063"
        ));
        return batch;
    }

    private static List<MentorRoiAttributionScenarioSpec> loadPhaseFourEntries() {
        List<MentorRoiAttributionScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_064",
            "rubric_delta_gain_scaleout",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "AutonomousML_MentorRoiAttribution",
            93,
            5,
            1.15,
            96.0,
            "MentorRoiAttributionScaleOut_rubric_delta_gain_Probe_064"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_065",
            "satisfaction_nps_latencybudget",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "StreamIngest_MentorRoiAttribution",
            125,
            1,
            1.3,
            91.7,
            "MentorRoiAttributionLatencyBudget_satisfaction_nps_Probe_065"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_066",
            "uplift_propensity_memoryceiling",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "FinTechLedger_MentorRoiAttribution",
            163,
            2,
            1.45,
            87.0,
            "MentorRoiAttributionMemoryCeiling_uplift_propensity_Probe_066"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_067",
            "session_frequency_regressioncheck",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "EdgeSecurity_MentorRoiAttribution",
            205,
            3,
            1.6,
            81.1,
            "MentorRoiAttributionRegressionCheck_session_frequency_Probe_067"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_068",
            "action_item_close_zerodowntime",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "CorePlatform_MentorRoiAttribution",
            190,
            4,
            1.75,
            72.4,
            "MentorRoiAttributionZeroDowntime_action_item_close_Probe_068"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_069",
            "rubric_delta_gain_staffreview",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "AutonomousML_MentorRoiAttribution",
            20,
            5,
            1.9,
            91.0,
            "MentorRoiAttributionStaffReview_rubric_delta_gain_Probe_069"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_070",
            "satisfaction_nps_edgeboundary",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "StreamIngest_MentorRoiAttribution",
            38,
            1,
            2.05,
            96.0,
            "MentorRoiAttributionEdgeBoundary_satisfaction_nps_Probe_070"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_071",
            "uplift_propensity_faultrecovery",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "FinTechLedger_MentorRoiAttribution",
            70,
            2,
            2.2,
            93.1,
            "MentorRoiAttributionFaultRecovery_uplift_propensity_Probe_071"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_072",
            "session_frequency_shardrebalance",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "EdgeSecurity_MentorRoiAttribution",
            108,
            3,
            1.0,
            88.4,
            "MentorRoiAttributionShardRebalance_session_frequency_Probe_072"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_073",
            "action_item_close_lockcontention",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "CorePlatform_MentorRoiAttribution",
            150,
            4,
            1.15,
            82.5,
            "MentorRoiAttributionLockContention_action_item_close_Probe_073"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_074",
            "rubric_delta_gain_invariantaudit",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "AutonomousML_MentorRoiAttribution",
            220,
            5,
            1.3,
            73.8,
            "MentorRoiAttributionInvariantAudit_rubric_delta_gain_Probe_074"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_075",
            "satisfaction_nps_failoverdrill",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "StreamIngest_MentorRoiAttribution",
            50,
            1,
            1.45,
            92.4,
            "MentorRoiAttributionFailoverDrill_satisfaction_nps_Probe_075"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_076",
            "uplift_propensity_productiontrace",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "FinTechLedger_MentorRoiAttribution",
            68,
            2,
            1.6,
            89.4,
            "MentorRoiAttributionProductionTrace_uplift_propensity_Probe_076"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_077",
            "session_frequency_baseline",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "EdgeSecurity_MentorRoiAttribution",
            100,
            3,
            1.75,
            94.5,
            "MentorRoiAttributionBaseline_session_frequency_Probe_077"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_078",
            "action_item_close_streamingload",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "CorePlatform_MentorRoiAttribution",
            138,
            4,
            1.9,
            89.8,
            "MentorRoiAttributionStreamingLoad_action_item_close_Probe_078"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_079",
            "rubric_delta_gain_scaleout",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "AutonomousML_MentorRoiAttribution",
            180,
            5,
            2.05,
            83.9,
            "MentorRoiAttributionScaleOut_rubric_delta_gain_Probe_079"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_080",
            "satisfaction_nps_latencybudget",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "StreamIngest_MentorRoiAttribution",
            250,
            1,
            2.2,
            75.2,
            "MentorRoiAttributionLatencyBudget_satisfaction_nps_Probe_080"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_081",
            "uplift_propensity_memoryceiling",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "FinTechLedger_MentorRoiAttribution",
            80,
            2,
            1.0,
            93.8,
            "MentorRoiAttributionMemoryCeiling_uplift_propensity_Probe_081"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_082",
            "session_frequency_regressioncheck",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "EdgeSecurity_MentorRoiAttribution",
            98,
            3,
            1.15,
            90.8,
            "MentorRoiAttributionRegressionCheck_session_frequency_Probe_082"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_083",
            "action_item_close_zerodowntime",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "CorePlatform_MentorRoiAttribution",
            130,
            4,
            1.3,
            86.1,
            "MentorRoiAttributionZeroDowntime_action_item_close_Probe_083"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_084",
            "rubric_delta_gain_staffreview",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "AutonomousML_MentorRoiAttribution",
            168,
            5,
            1.45,
            91.2,
            "MentorRoiAttributionStaffReview_rubric_delta_gain_Probe_084"
        ));
        return batch;
    }

    private static List<MentorRoiAttributionScenarioSpec> loadPhaseFiveEntries() {
        List<MentorRoiAttributionScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_085",
            "satisfaction_nps_regressioncheck",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "HyperScaleDB_MentorRoiAttribution",
            190,
            1,
            1.6,
            78.0,
            "MentorRoiAttributionRegressionCheck_satisfaction_nps_Probe_085"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_086",
            "uplift_propensity_zerodowntime",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "DevProductivity_MentorRoiAttribution",
            20,
            2,
            1.75,
            96.0,
            "MentorRoiAttributionZeroDowntime_uplift_propensity_Probe_086"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_087",
            "session_frequency_staffreview",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "RealTimeAds_MentorRoiAttribution",
            38,
            3,
            1.9,
            93.6,
            "MentorRoiAttributionStaffReview_session_frequency_Probe_087"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_088",
            "action_item_close_edgeboundary",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "DistributedKV_MentorRoiAttribution",
            70,
            4,
            2.05,
            88.9,
            "MentorRoiAttributionEdgeBoundary_action_item_close_Probe_088"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_089",
            "rubric_delta_gain_faultrecovery",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "CloudInfra_MentorRoiAttribution",
            108,
            5,
            2.2,
            84.2,
            "MentorRoiAttributionFaultRecovery_rubric_delta_gain_Probe_089"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_090",
            "satisfaction_nps_shardrebalance",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "HyperScaleDB_MentorRoiAttribution",
            150,
            1,
            1.0,
            78.3,
            "MentorRoiAttributionShardRebalance_satisfaction_nps_Probe_090"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_091",
            "uplift_propensity_lockcontention",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "DevProductivity_MentorRoiAttribution",
            220,
            2,
            1.15,
            79.4,
            "MentorRoiAttributionLockContention_uplift_propensity_Probe_091"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_092",
            "session_frequency_invariantaudit",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "RealTimeAds_MentorRoiAttribution",
            50,
            3,
            1.3,
            96.0,
            "MentorRoiAttributionInvariantAudit_session_frequency_Probe_092"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_093",
            "action_item_close_failoverdrill",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "DistributedKV_MentorRoiAttribution",
            68,
            4,
            1.45,
            95.0,
            "MentorRoiAttributionFailoverDrill_action_item_close_Probe_093"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_094",
            "rubric_delta_gain_productiontrace",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "CloudInfra_MentorRoiAttribution",
            100,
            5,
            1.6,
            90.3,
            "MentorRoiAttributionProductionTrace_rubric_delta_gain_Probe_094"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_095",
            "satisfaction_nps_baseline",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "HyperScaleDB_MentorRoiAttribution",
            138,
            1,
            1.75,
            85.6,
            "MentorRoiAttributionBaseline_satisfaction_nps_Probe_095"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_096",
            "uplift_propensity_streamingload",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "DevProductivity_MentorRoiAttribution",
            180,
            2,
            1.9,
            79.7,
            "MentorRoiAttributionStreamingLoad_uplift_propensity_Probe_096"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_097",
            "session_frequency_scaleout",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "RealTimeAds_MentorRoiAttribution",
            250,
            3,
            2.05,
            71.0,
            "MentorRoiAttributionScaleOut_session_frequency_Probe_097"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_098",
            "action_item_close_latencybudget",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "DistributedKV_MentorRoiAttribution",
            80,
            4,
            2.2,
            96.0,
            "MentorRoiAttributionLatencyBudget_action_item_close_Probe_098"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_099",
            "rubric_delta_gain_memoryceiling",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "CloudInfra_MentorRoiAttribution",
            98,
            5,
            1.0,
            96.0,
            "MentorRoiAttributionMemoryCeiling_rubric_delta_gain_Probe_099"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_100",
            "satisfaction_nps_regressioncheck",
            "O_N_LINEAR_MENTORROIATTRIBUTION",
            "HyperScaleDB_MentorRoiAttribution",
            130,
            1,
            1.15,
            91.7,
            "MentorRoiAttributionRegressionCheck_satisfaction_nps_Probe_100"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_uplift_propensity_101",
            "uplift_propensity_zerodowntime",
            "O_N_LOG_N_MENTORROIATTRIBUTION",
            "DevProductivity_MentorRoiAttribution",
            168,
            2,
            1.3,
            87.0,
            "MentorRoiAttributionZeroDowntime_uplift_propensity_Probe_101"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_session_frequency_102",
            "session_frequency_staffreview",
            "O_N_SQRT_N_MENTORROIATTRIBUTION",
            "RealTimeAds_MentorRoiAttribution",
            125,
            3,
            1.45,
            81.1,
            "MentorRoiAttributionStaffReview_session_frequency_Probe_102"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_action_item_close_103",
            "action_item_close_edgeboundary",
            "O_N_2_QUAD_MENTORROIATTRIBUTION",
            "DistributedKV_MentorRoiAttribution",
            195,
            4,
            1.6,
            72.4,
            "MentorRoiAttributionEdgeBoundary_action_item_close_Probe_103"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_rubric_delta_gain_104",
            "rubric_delta_gain_faultrecovery",
            "O_1_CONST_MENTORROIATTRIBUTION",
            "CloudInfra_MentorRoiAttribution",
            25,
            5,
            1.75,
            91.0,
            "MentorRoiAttributionFaultRecovery_rubric_delta_gain_Probe_104"
        ));
        batch.add(new MentorRoiAttributionScenarioSpec(
            "mentor_roi_attribution_satisfaction_nps_105",
            "satisfaction_nps_shardrebalance",
            "O_LOG_N_MENTORROIATTRIBUTION",
            "HyperScaleDB_MentorRoiAttribution",
            43,
            1,
            1.9,
            96.0,
            "MentorRoiAttributionShardRebalance_satisfaction_nps_Probe_105"
        ));
        return batch;
    }

    public double computeMentorRoiAttributionUpliftPropensityMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MentorRoiAttribution.uplift_propensity");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMentorRoiAttributionSessionFrequencyMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MentorRoiAttribution.session_frequency");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMentorRoiAttributionActionItemCloseMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MentorRoiAttribution.action_item_close");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMentorRoiAttributionRubricDeltaGainMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MentorRoiAttribution.rubric_delta_gain");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMentorRoiAttributionSatisfactionNpsMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MentorRoiAttribution.satisfaction_nps");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
