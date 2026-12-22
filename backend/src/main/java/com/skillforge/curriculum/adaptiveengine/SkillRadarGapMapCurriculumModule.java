package com.skillforge.curriculum.adaptiveengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SkillRadarGapMapCurriculumModule {

    public record SkillRadarGapMapScenarioSpec(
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

    public record SkillRadarGapMapEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<SkillRadarGapMapScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, SkillRadarGapMapScenarioSpec> registryIndex = new LinkedHashMap<>();

    public SkillRadarGapMapCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<SkillRadarGapMapScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public SkillRadarGapMapEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<SkillRadarGapMapScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new SkillRadarGapMapEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<SkillRadarGapMapScenarioSpec> loadPhaseOneEntries() {
        List<SkillRadarGapMapScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_001",
            "target_jd_vector_edgeboundary",
            "O_LOG_N_SKILLRADARGAPMAP",
            "CloudInfra_SkillRadarGapMap",
            33,
            2,
            1.15,
            96.0,
            "SkillRadarGapMapEdgeBoundary_target_jd_vector_Probe_001"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_002",
            "decay_recency_wt_faultrecovery",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "HyperScaleDB_SkillRadarGapMap",
            65,
            3,
            1.3,
            91.7,
            "SkillRadarGapMapFaultRecovery_decay_recency_wt_Probe_002"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_003",
            "weak_prereq_chain_shardrebalance",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "DevProductivity_SkillRadarGapMap",
            103,
            4,
            1.45,
            87.0,
            "SkillRadarGapMapShardRebalance_weak_prereq_chain_Probe_003"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_004",
            "study_roi_hour_lockcontention",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "RealTimeAds_SkillRadarGapMap",
            145,
            5,
            1.6,
            81.1,
            "SkillRadarGapMapLockContention_study_roi_hour_Probe_004"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_005",
            "sprint_milestone_invariantaudit",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "DistributedKV_SkillRadarGapMap",
            215,
            1,
            1.75,
            72.4,
            "SkillRadarGapMapInvariantAudit_sprint_milestone_Probe_005"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_006",
            "target_jd_vector_failoverdrill",
            "O_1_CONST_SKILLRADARGAPMAP",
            "CloudInfra_SkillRadarGapMap",
            45,
            2,
            1.9,
            91.0,
            "SkillRadarGapMapFailoverDrill_target_jd_vector_Probe_006"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_007",
            "decay_recency_wt_productiontrace",
            "O_LOG_N_SKILLRADARGAPMAP",
            "HyperScaleDB_SkillRadarGapMap",
            63,
            3,
            2.05,
            96.0,
            "SkillRadarGapMapProductionTrace_decay_recency_wt_Probe_007"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_008",
            "weak_prereq_chain_baseline",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "DevProductivity_SkillRadarGapMap",
            95,
            4,
            2.2,
            93.1,
            "SkillRadarGapMapBaseline_weak_prereq_chain_Probe_008"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_009",
            "study_roi_hour_streamingload",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "RealTimeAds_SkillRadarGapMap",
            133,
            5,
            1.0,
            88.4,
            "SkillRadarGapMapStreamingLoad_study_roi_hour_Probe_009"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_010",
            "sprint_milestone_scaleout",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "DistributedKV_SkillRadarGapMap",
            175,
            1,
            1.15,
            82.5,
            "SkillRadarGapMapScaleOut_sprint_milestone_Probe_010"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_011",
            "target_jd_vector_latencybudget",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "CloudInfra_SkillRadarGapMap",
            245,
            2,
            1.3,
            73.8,
            "SkillRadarGapMapLatencyBudget_target_jd_vector_Probe_011"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_012",
            "decay_recency_wt_memoryceiling",
            "O_1_CONST_SKILLRADARGAPMAP",
            "HyperScaleDB_SkillRadarGapMap",
            75,
            3,
            1.45,
            92.4,
            "SkillRadarGapMapMemoryCeiling_decay_recency_wt_Probe_012"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_013",
            "weak_prereq_chain_regressioncheck",
            "O_LOG_N_SKILLRADARGAPMAP",
            "DevProductivity_SkillRadarGapMap",
            93,
            4,
            1.6,
            89.4,
            "SkillRadarGapMapRegressionCheck_weak_prereq_chain_Probe_013"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_014",
            "study_roi_hour_zerodowntime",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "RealTimeAds_SkillRadarGapMap",
            125,
            5,
            1.75,
            94.5,
            "SkillRadarGapMapZeroDowntime_study_roi_hour_Probe_014"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_015",
            "sprint_milestone_staffreview",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "DistributedKV_SkillRadarGapMap",
            163,
            1,
            1.9,
            89.8,
            "SkillRadarGapMapStaffReview_sprint_milestone_Probe_015"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_016",
            "target_jd_vector_edgeboundary",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "CloudInfra_SkillRadarGapMap",
            205,
            2,
            2.05,
            83.9,
            "SkillRadarGapMapEdgeBoundary_target_jd_vector_Probe_016"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_017",
            "decay_recency_wt_faultrecovery",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "HyperScaleDB_SkillRadarGapMap",
            190,
            3,
            2.2,
            75.2,
            "SkillRadarGapMapFaultRecovery_decay_recency_wt_Probe_017"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_018",
            "weak_prereq_chain_shardrebalance",
            "O_1_CONST_SKILLRADARGAPMAP",
            "DevProductivity_SkillRadarGapMap",
            20,
            4,
            1.0,
            93.8,
            "SkillRadarGapMapShardRebalance_weak_prereq_chain_Probe_018"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_019",
            "study_roi_hour_lockcontention",
            "O_LOG_N_SKILLRADARGAPMAP",
            "RealTimeAds_SkillRadarGapMap",
            38,
            5,
            1.15,
            90.8,
            "SkillRadarGapMapLockContention_study_roi_hour_Probe_019"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_020",
            "sprint_milestone_invariantaudit",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "DistributedKV_SkillRadarGapMap",
            70,
            1,
            1.3,
            86.1,
            "SkillRadarGapMapInvariantAudit_sprint_milestone_Probe_020"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_021",
            "target_jd_vector_failoverdrill",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "CloudInfra_SkillRadarGapMap",
            108,
            2,
            1.45,
            91.2,
            "SkillRadarGapMapFailoverDrill_target_jd_vector_Probe_021"
        ));
        return batch;
    }

    private static List<SkillRadarGapMapScenarioSpec> loadPhaseTwoEntries() {
        List<SkillRadarGapMapScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_022",
            "decay_recency_wt_lockcontention",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "FinTechLedger_SkillRadarGapMap",
            215,
            3,
            1.6,
            78.0,
            "SkillRadarGapMapLockContention_decay_recency_wt_Probe_022"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_023",
            "weak_prereq_chain_invariantaudit",
            "O_1_CONST_SKILLRADARGAPMAP",
            "EdgeSecurity_SkillRadarGapMap",
            45,
            4,
            1.75,
            96.0,
            "SkillRadarGapMapInvariantAudit_weak_prereq_chain_Probe_023"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_024",
            "study_roi_hour_failoverdrill",
            "O_LOG_N_SKILLRADARGAPMAP",
            "CorePlatform_SkillRadarGapMap",
            63,
            5,
            1.9,
            93.6,
            "SkillRadarGapMapFailoverDrill_study_roi_hour_Probe_024"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_025",
            "sprint_milestone_productiontrace",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "AutonomousML_SkillRadarGapMap",
            95,
            1,
            2.05,
            88.9,
            "SkillRadarGapMapProductionTrace_sprint_milestone_Probe_025"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_026",
            "target_jd_vector_baseline",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "StreamIngest_SkillRadarGapMap",
            133,
            2,
            2.2,
            84.2,
            "SkillRadarGapMapBaseline_target_jd_vector_Probe_026"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_027",
            "decay_recency_wt_streamingload",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "FinTechLedger_SkillRadarGapMap",
            175,
            3,
            1.0,
            78.3,
            "SkillRadarGapMapStreamingLoad_decay_recency_wt_Probe_027"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_028",
            "weak_prereq_chain_scaleout",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "EdgeSecurity_SkillRadarGapMap",
            245,
            4,
            1.15,
            79.4,
            "SkillRadarGapMapScaleOut_weak_prereq_chain_Probe_028"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_029",
            "study_roi_hour_latencybudget",
            "O_1_CONST_SKILLRADARGAPMAP",
            "CorePlatform_SkillRadarGapMap",
            75,
            5,
            1.3,
            96.0,
            "SkillRadarGapMapLatencyBudget_study_roi_hour_Probe_029"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_030",
            "sprint_milestone_memoryceiling",
            "O_LOG_N_SKILLRADARGAPMAP",
            "AutonomousML_SkillRadarGapMap",
            93,
            1,
            1.45,
            95.0,
            "SkillRadarGapMapMemoryCeiling_sprint_milestone_Probe_030"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_031",
            "target_jd_vector_regressioncheck",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "StreamIngest_SkillRadarGapMap",
            125,
            2,
            1.6,
            90.3,
            "SkillRadarGapMapRegressionCheck_target_jd_vector_Probe_031"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_032",
            "decay_recency_wt_zerodowntime",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "FinTechLedger_SkillRadarGapMap",
            163,
            3,
            1.75,
            85.6,
            "SkillRadarGapMapZeroDowntime_decay_recency_wt_Probe_032"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_033",
            "weak_prereq_chain_staffreview",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "EdgeSecurity_SkillRadarGapMap",
            205,
            4,
            1.9,
            79.7,
            "SkillRadarGapMapStaffReview_weak_prereq_chain_Probe_033"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_034",
            "study_roi_hour_edgeboundary",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "CorePlatform_SkillRadarGapMap",
            190,
            5,
            2.05,
            71.0,
            "SkillRadarGapMapEdgeBoundary_study_roi_hour_Probe_034"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_035",
            "sprint_milestone_faultrecovery",
            "O_1_CONST_SKILLRADARGAPMAP",
            "AutonomousML_SkillRadarGapMap",
            20,
            1,
            2.2,
            96.0,
            "SkillRadarGapMapFaultRecovery_sprint_milestone_Probe_035"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_036",
            "target_jd_vector_shardrebalance",
            "O_LOG_N_SKILLRADARGAPMAP",
            "StreamIngest_SkillRadarGapMap",
            38,
            2,
            1.0,
            96.0,
            "SkillRadarGapMapShardRebalance_target_jd_vector_Probe_036"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_037",
            "decay_recency_wt_lockcontention",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "FinTechLedger_SkillRadarGapMap",
            70,
            3,
            1.15,
            91.7,
            "SkillRadarGapMapLockContention_decay_recency_wt_Probe_037"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_038",
            "weak_prereq_chain_invariantaudit",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "EdgeSecurity_SkillRadarGapMap",
            108,
            4,
            1.3,
            87.0,
            "SkillRadarGapMapInvariantAudit_weak_prereq_chain_Probe_038"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_039",
            "study_roi_hour_failoverdrill",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "CorePlatform_SkillRadarGapMap",
            150,
            5,
            1.45,
            81.1,
            "SkillRadarGapMapFailoverDrill_study_roi_hour_Probe_039"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_040",
            "sprint_milestone_productiontrace",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "AutonomousML_SkillRadarGapMap",
            220,
            1,
            1.6,
            72.4,
            "SkillRadarGapMapProductionTrace_sprint_milestone_Probe_040"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_041",
            "target_jd_vector_baseline",
            "O_1_CONST_SKILLRADARGAPMAP",
            "StreamIngest_SkillRadarGapMap",
            50,
            2,
            1.75,
            91.0,
            "SkillRadarGapMapBaseline_target_jd_vector_Probe_041"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_042",
            "decay_recency_wt_streamingload",
            "O_LOG_N_SKILLRADARGAPMAP",
            "FinTechLedger_SkillRadarGapMap",
            68,
            3,
            1.9,
            96.0,
            "SkillRadarGapMapStreamingLoad_decay_recency_wt_Probe_042"
        ));
        return batch;
    }

    private static List<SkillRadarGapMapScenarioSpec> loadPhaseThreeEntries() {
        List<SkillRadarGapMapScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_043",
            "weak_prereq_chain_productiontrace",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "RealTimeAds_SkillRadarGapMap",
            133,
            4,
            2.05,
            89.8,
            "SkillRadarGapMapProductionTrace_weak_prereq_chain_Probe_043"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_044",
            "study_roi_hour_baseline",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "DistributedKV_SkillRadarGapMap",
            175,
            5,
            2.2,
            83.9,
            "SkillRadarGapMapBaseline_study_roi_hour_Probe_044"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_045",
            "sprint_milestone_streamingload",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "CloudInfra_SkillRadarGapMap",
            245,
            1,
            1.0,
            75.2,
            "SkillRadarGapMapStreamingLoad_sprint_milestone_Probe_045"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_046",
            "target_jd_vector_scaleout",
            "O_1_CONST_SKILLRADARGAPMAP",
            "HyperScaleDB_SkillRadarGapMap",
            75,
            2,
            1.15,
            93.8,
            "SkillRadarGapMapScaleOut_target_jd_vector_Probe_046"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_047",
            "decay_recency_wt_latencybudget",
            "O_LOG_N_SKILLRADARGAPMAP",
            "DevProductivity_SkillRadarGapMap",
            93,
            3,
            1.3,
            90.8,
            "SkillRadarGapMapLatencyBudget_decay_recency_wt_Probe_047"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_048",
            "weak_prereq_chain_memoryceiling",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "RealTimeAds_SkillRadarGapMap",
            125,
            4,
            1.45,
            86.1,
            "SkillRadarGapMapMemoryCeiling_weak_prereq_chain_Probe_048"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_049",
            "study_roi_hour_regressioncheck",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "DistributedKV_SkillRadarGapMap",
            163,
            5,
            1.6,
            91.2,
            "SkillRadarGapMapRegressionCheck_study_roi_hour_Probe_049"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_050",
            "sprint_milestone_zerodowntime",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "CloudInfra_SkillRadarGapMap",
            205,
            1,
            1.75,
            85.3,
            "SkillRadarGapMapZeroDowntime_sprint_milestone_Probe_050"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_051",
            "target_jd_vector_staffreview",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "HyperScaleDB_SkillRadarGapMap",
            190,
            2,
            1.9,
            76.6,
            "SkillRadarGapMapStaffReview_target_jd_vector_Probe_051"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_052",
            "decay_recency_wt_edgeboundary",
            "O_1_CONST_SKILLRADARGAPMAP",
            "DevProductivity_SkillRadarGapMap",
            20,
            3,
            2.05,
            95.2,
            "SkillRadarGapMapEdgeBoundary_decay_recency_wt_Probe_052"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_053",
            "weak_prereq_chain_faultrecovery",
            "O_LOG_N_SKILLRADARGAPMAP",
            "RealTimeAds_SkillRadarGapMap",
            38,
            4,
            2.2,
            92.2,
            "SkillRadarGapMapFaultRecovery_weak_prereq_chain_Probe_053"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_054",
            "study_roi_hour_shardrebalance",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "DistributedKV_SkillRadarGapMap",
            70,
            5,
            1.0,
            87.5,
            "SkillRadarGapMapShardRebalance_study_roi_hour_Probe_054"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_055",
            "sprint_milestone_lockcontention",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "CloudInfra_SkillRadarGapMap",
            108,
            1,
            1.15,
            82.8,
            "SkillRadarGapMapLockContention_sprint_milestone_Probe_055"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_056",
            "target_jd_vector_invariantaudit",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "HyperScaleDB_SkillRadarGapMap",
            150,
            2,
            1.3,
            86.7,
            "SkillRadarGapMapInvariantAudit_target_jd_vector_Probe_056"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_057",
            "decay_recency_wt_failoverdrill",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "DevProductivity_SkillRadarGapMap",
            220,
            3,
            1.45,
            78.0,
            "SkillRadarGapMapFailoverDrill_decay_recency_wt_Probe_057"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_058",
            "weak_prereq_chain_productiontrace",
            "O_1_CONST_SKILLRADARGAPMAP",
            "RealTimeAds_SkillRadarGapMap",
            50,
            4,
            1.6,
            96.0,
            "SkillRadarGapMapProductionTrace_weak_prereq_chain_Probe_058"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_059",
            "study_roi_hour_baseline",
            "O_LOG_N_SKILLRADARGAPMAP",
            "DistributedKV_SkillRadarGapMap",
            68,
            5,
            1.75,
            93.6,
            "SkillRadarGapMapBaseline_study_roi_hour_Probe_059"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_060",
            "sprint_milestone_streamingload",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "CloudInfra_SkillRadarGapMap",
            100,
            1,
            1.9,
            88.9,
            "SkillRadarGapMapStreamingLoad_sprint_milestone_Probe_060"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_061",
            "target_jd_vector_scaleout",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "HyperScaleDB_SkillRadarGapMap",
            138,
            2,
            2.05,
            84.2,
            "SkillRadarGapMapScaleOut_target_jd_vector_Probe_061"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_062",
            "decay_recency_wt_latencybudget",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "DevProductivity_SkillRadarGapMap",
            180,
            3,
            2.2,
            78.3,
            "SkillRadarGapMapLatencyBudget_decay_recency_wt_Probe_062"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_063",
            "weak_prereq_chain_memoryceiling",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "RealTimeAds_SkillRadarGapMap",
            250,
            4,
            1.0,
            79.4,
            "SkillRadarGapMapMemoryCeiling_weak_prereq_chain_Probe_063"
        ));
        return batch;
    }

    private static List<SkillRadarGapMapScenarioSpec> loadPhaseFourEntries() {
        List<SkillRadarGapMapScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_064",
            "study_roi_hour_scaleout",
            "O_LOG_N_SKILLRADARGAPMAP",
            "AutonomousML_SkillRadarGapMap",
            93,
            5,
            1.15,
            96.0,
            "SkillRadarGapMapScaleOut_study_roi_hour_Probe_064"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_065",
            "sprint_milestone_latencybudget",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "StreamIngest_SkillRadarGapMap",
            125,
            1,
            1.3,
            91.7,
            "SkillRadarGapMapLatencyBudget_sprint_milestone_Probe_065"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_066",
            "target_jd_vector_memoryceiling",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "FinTechLedger_SkillRadarGapMap",
            163,
            2,
            1.45,
            87.0,
            "SkillRadarGapMapMemoryCeiling_target_jd_vector_Probe_066"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_067",
            "decay_recency_wt_regressioncheck",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "EdgeSecurity_SkillRadarGapMap",
            205,
            3,
            1.6,
            81.1,
            "SkillRadarGapMapRegressionCheck_decay_recency_wt_Probe_067"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_068",
            "weak_prereq_chain_zerodowntime",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "CorePlatform_SkillRadarGapMap",
            190,
            4,
            1.75,
            72.4,
            "SkillRadarGapMapZeroDowntime_weak_prereq_chain_Probe_068"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_069",
            "study_roi_hour_staffreview",
            "O_1_CONST_SKILLRADARGAPMAP",
            "AutonomousML_SkillRadarGapMap",
            20,
            5,
            1.9,
            91.0,
            "SkillRadarGapMapStaffReview_study_roi_hour_Probe_069"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_070",
            "sprint_milestone_edgeboundary",
            "O_LOG_N_SKILLRADARGAPMAP",
            "StreamIngest_SkillRadarGapMap",
            38,
            1,
            2.05,
            96.0,
            "SkillRadarGapMapEdgeBoundary_sprint_milestone_Probe_070"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_071",
            "target_jd_vector_faultrecovery",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "FinTechLedger_SkillRadarGapMap",
            70,
            2,
            2.2,
            93.1,
            "SkillRadarGapMapFaultRecovery_target_jd_vector_Probe_071"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_072",
            "decay_recency_wt_shardrebalance",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "EdgeSecurity_SkillRadarGapMap",
            108,
            3,
            1.0,
            88.4,
            "SkillRadarGapMapShardRebalance_decay_recency_wt_Probe_072"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_073",
            "weak_prereq_chain_lockcontention",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "CorePlatform_SkillRadarGapMap",
            150,
            4,
            1.15,
            82.5,
            "SkillRadarGapMapLockContention_weak_prereq_chain_Probe_073"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_074",
            "study_roi_hour_invariantaudit",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "AutonomousML_SkillRadarGapMap",
            220,
            5,
            1.3,
            73.8,
            "SkillRadarGapMapInvariantAudit_study_roi_hour_Probe_074"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_075",
            "sprint_milestone_failoverdrill",
            "O_1_CONST_SKILLRADARGAPMAP",
            "StreamIngest_SkillRadarGapMap",
            50,
            1,
            1.45,
            92.4,
            "SkillRadarGapMapFailoverDrill_sprint_milestone_Probe_075"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_076",
            "target_jd_vector_productiontrace",
            "O_LOG_N_SKILLRADARGAPMAP",
            "FinTechLedger_SkillRadarGapMap",
            68,
            2,
            1.6,
            89.4,
            "SkillRadarGapMapProductionTrace_target_jd_vector_Probe_076"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_077",
            "decay_recency_wt_baseline",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "EdgeSecurity_SkillRadarGapMap",
            100,
            3,
            1.75,
            94.5,
            "SkillRadarGapMapBaseline_decay_recency_wt_Probe_077"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_078",
            "weak_prereq_chain_streamingload",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "CorePlatform_SkillRadarGapMap",
            138,
            4,
            1.9,
            89.8,
            "SkillRadarGapMapStreamingLoad_weak_prereq_chain_Probe_078"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_079",
            "study_roi_hour_scaleout",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "AutonomousML_SkillRadarGapMap",
            180,
            5,
            2.05,
            83.9,
            "SkillRadarGapMapScaleOut_study_roi_hour_Probe_079"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_080",
            "sprint_milestone_latencybudget",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "StreamIngest_SkillRadarGapMap",
            250,
            1,
            2.2,
            75.2,
            "SkillRadarGapMapLatencyBudget_sprint_milestone_Probe_080"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_081",
            "target_jd_vector_memoryceiling",
            "O_1_CONST_SKILLRADARGAPMAP",
            "FinTechLedger_SkillRadarGapMap",
            80,
            2,
            1.0,
            93.8,
            "SkillRadarGapMapMemoryCeiling_target_jd_vector_Probe_081"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_082",
            "decay_recency_wt_regressioncheck",
            "O_LOG_N_SKILLRADARGAPMAP",
            "EdgeSecurity_SkillRadarGapMap",
            98,
            3,
            1.15,
            90.8,
            "SkillRadarGapMapRegressionCheck_decay_recency_wt_Probe_082"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_083",
            "weak_prereq_chain_zerodowntime",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "CorePlatform_SkillRadarGapMap",
            130,
            4,
            1.3,
            86.1,
            "SkillRadarGapMapZeroDowntime_weak_prereq_chain_Probe_083"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_084",
            "study_roi_hour_staffreview",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "AutonomousML_SkillRadarGapMap",
            168,
            5,
            1.45,
            91.2,
            "SkillRadarGapMapStaffReview_study_roi_hour_Probe_084"
        ));
        return batch;
    }

    private static List<SkillRadarGapMapScenarioSpec> loadPhaseFiveEntries() {
        List<SkillRadarGapMapScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_085",
            "sprint_milestone_regressioncheck",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "HyperScaleDB_SkillRadarGapMap",
            190,
            1,
            1.6,
            78.0,
            "SkillRadarGapMapRegressionCheck_sprint_milestone_Probe_085"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_086",
            "target_jd_vector_zerodowntime",
            "O_1_CONST_SKILLRADARGAPMAP",
            "DevProductivity_SkillRadarGapMap",
            20,
            2,
            1.75,
            96.0,
            "SkillRadarGapMapZeroDowntime_target_jd_vector_Probe_086"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_087",
            "decay_recency_wt_staffreview",
            "O_LOG_N_SKILLRADARGAPMAP",
            "RealTimeAds_SkillRadarGapMap",
            38,
            3,
            1.9,
            93.6,
            "SkillRadarGapMapStaffReview_decay_recency_wt_Probe_087"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_088",
            "weak_prereq_chain_edgeboundary",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "DistributedKV_SkillRadarGapMap",
            70,
            4,
            2.05,
            88.9,
            "SkillRadarGapMapEdgeBoundary_weak_prereq_chain_Probe_088"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_089",
            "study_roi_hour_faultrecovery",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "CloudInfra_SkillRadarGapMap",
            108,
            5,
            2.2,
            84.2,
            "SkillRadarGapMapFaultRecovery_study_roi_hour_Probe_089"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_090",
            "sprint_milestone_shardrebalance",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "HyperScaleDB_SkillRadarGapMap",
            150,
            1,
            1.0,
            78.3,
            "SkillRadarGapMapShardRebalance_sprint_milestone_Probe_090"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_091",
            "target_jd_vector_lockcontention",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "DevProductivity_SkillRadarGapMap",
            220,
            2,
            1.15,
            79.4,
            "SkillRadarGapMapLockContention_target_jd_vector_Probe_091"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_092",
            "decay_recency_wt_invariantaudit",
            "O_1_CONST_SKILLRADARGAPMAP",
            "RealTimeAds_SkillRadarGapMap",
            50,
            3,
            1.3,
            96.0,
            "SkillRadarGapMapInvariantAudit_decay_recency_wt_Probe_092"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_093",
            "weak_prereq_chain_failoverdrill",
            "O_LOG_N_SKILLRADARGAPMAP",
            "DistributedKV_SkillRadarGapMap",
            68,
            4,
            1.45,
            95.0,
            "SkillRadarGapMapFailoverDrill_weak_prereq_chain_Probe_093"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_094",
            "study_roi_hour_productiontrace",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "CloudInfra_SkillRadarGapMap",
            100,
            5,
            1.6,
            90.3,
            "SkillRadarGapMapProductionTrace_study_roi_hour_Probe_094"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_095",
            "sprint_milestone_baseline",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "HyperScaleDB_SkillRadarGapMap",
            138,
            1,
            1.75,
            85.6,
            "SkillRadarGapMapBaseline_sprint_milestone_Probe_095"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_096",
            "target_jd_vector_streamingload",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "DevProductivity_SkillRadarGapMap",
            180,
            2,
            1.9,
            79.7,
            "SkillRadarGapMapStreamingLoad_target_jd_vector_Probe_096"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_097",
            "decay_recency_wt_scaleout",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "RealTimeAds_SkillRadarGapMap",
            250,
            3,
            2.05,
            71.0,
            "SkillRadarGapMapScaleOut_decay_recency_wt_Probe_097"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_098",
            "weak_prereq_chain_latencybudget",
            "O_1_CONST_SKILLRADARGAPMAP",
            "DistributedKV_SkillRadarGapMap",
            80,
            4,
            2.2,
            96.0,
            "SkillRadarGapMapLatencyBudget_weak_prereq_chain_Probe_098"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_099",
            "study_roi_hour_memoryceiling",
            "O_LOG_N_SKILLRADARGAPMAP",
            "CloudInfra_SkillRadarGapMap",
            98,
            5,
            1.0,
            96.0,
            "SkillRadarGapMapMemoryCeiling_study_roi_hour_Probe_099"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_100",
            "sprint_milestone_regressioncheck",
            "O_N_LINEAR_SKILLRADARGAPMAP",
            "HyperScaleDB_SkillRadarGapMap",
            130,
            1,
            1.15,
            91.7,
            "SkillRadarGapMapRegressionCheck_sprint_milestone_Probe_100"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_target_jd_vector_101",
            "target_jd_vector_zerodowntime",
            "O_N_LOG_N_SKILLRADARGAPMAP",
            "DevProductivity_SkillRadarGapMap",
            168,
            2,
            1.3,
            87.0,
            "SkillRadarGapMapZeroDowntime_target_jd_vector_Probe_101"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_decay_recency_wt_102",
            "decay_recency_wt_staffreview",
            "O_N_SQRT_N_SKILLRADARGAPMAP",
            "RealTimeAds_SkillRadarGapMap",
            125,
            3,
            1.45,
            81.1,
            "SkillRadarGapMapStaffReview_decay_recency_wt_Probe_102"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_weak_prereq_chain_103",
            "weak_prereq_chain_edgeboundary",
            "O_N_2_QUAD_SKILLRADARGAPMAP",
            "DistributedKV_SkillRadarGapMap",
            195,
            4,
            1.6,
            72.4,
            "SkillRadarGapMapEdgeBoundary_weak_prereq_chain_Probe_103"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_study_roi_hour_104",
            "study_roi_hour_faultrecovery",
            "O_1_CONST_SKILLRADARGAPMAP",
            "CloudInfra_SkillRadarGapMap",
            25,
            5,
            1.75,
            91.0,
            "SkillRadarGapMapFaultRecovery_study_roi_hour_Probe_104"
        ));
        batch.add(new SkillRadarGapMapScenarioSpec(
            "skill_radar_gap_map_sprint_milestone_105",
            "sprint_milestone_shardrebalance",
            "O_LOG_N_SKILLRADARGAPMAP",
            "HyperScaleDB_SkillRadarGapMap",
            43,
            1,
            1.9,
            96.0,
            "SkillRadarGapMapShardRebalance_sprint_milestone_Probe_105"
        ));
        return batch;
    }

    public double computeSkillRadarGapMapTargetJdVectorMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SkillRadarGapMap.target_jd_vector");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSkillRadarGapMapDecayRecencyWtMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SkillRadarGapMap.decay_recency_wt");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSkillRadarGapMapWeakPrereqChainMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SkillRadarGapMap.weak_prereq_chain");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSkillRadarGapMapStudyRoiHourMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SkillRadarGapMap.study_roi_hour");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSkillRadarGapMapSprintMilestoneMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SkillRadarGapMap.sprint_milestone");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
