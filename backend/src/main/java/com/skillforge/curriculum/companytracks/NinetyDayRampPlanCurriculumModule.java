package com.skillforge.curriculum.companytracks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class NinetyDayRampPlanCurriculumModule {

    public record NinetyDayRampPlanScenarioSpec(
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

    public record NinetyDayRampPlanEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<NinetyDayRampPlanScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, NinetyDayRampPlanScenarioSpec> registryIndex = new LinkedHashMap<>();

    public NinetyDayRampPlanCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<NinetyDayRampPlanScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public NinetyDayRampPlanEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<NinetyDayRampPlanScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new NinetyDayRampPlanEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<NinetyDayRampPlanScenarioSpec> loadPhaseOneEntries() {
        List<NinetyDayRampPlanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_001",
            "week1_env_onboard_edgeboundary",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "CloudInfra_NinetyDayRampPlan",
            33,
            2,
            1.15,
            96.0,
            "NinetyDayRampPlanEdgeBoundary_week1_env_onboard_Probe_001"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_002",
            "day30_first_pr_faultrecovery",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "HyperScaleDB_NinetyDayRampPlan",
            65,
            3,
            1.3,
            91.7,
            "NinetyDayRampPlanFaultRecovery_day30_first_pr_Probe_002"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_003",
            "day60_design_doc_shardrebalance",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "DevProductivity_NinetyDayRampPlan",
            103,
            4,
            1.45,
            87.0,
            "NinetyDayRampPlanShardRebalance_day60_design_doc_Probe_003"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_004",
            "day90_oncall_own_lockcontention",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "RealTimeAds_NinetyDayRampPlan",
            145,
            5,
            1.6,
            81.1,
            "NinetyDayRampPlanLockContention_day90_oncall_own_Probe_004"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_005",
            "mentor_sync_okrs_invariantaudit",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "DistributedKV_NinetyDayRampPlan",
            215,
            1,
            1.75,
            72.4,
            "NinetyDayRampPlanInvariantAudit_mentor_sync_okrs_Probe_005"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_006",
            "week1_env_onboard_failoverdrill",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "CloudInfra_NinetyDayRampPlan",
            45,
            2,
            1.9,
            91.0,
            "NinetyDayRampPlanFailoverDrill_week1_env_onboard_Probe_006"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_007",
            "day30_first_pr_productiontrace",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "HyperScaleDB_NinetyDayRampPlan",
            63,
            3,
            2.05,
            96.0,
            "NinetyDayRampPlanProductionTrace_day30_first_pr_Probe_007"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_008",
            "day60_design_doc_baseline",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "DevProductivity_NinetyDayRampPlan",
            95,
            4,
            2.2,
            93.1,
            "NinetyDayRampPlanBaseline_day60_design_doc_Probe_008"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_009",
            "day90_oncall_own_streamingload",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "RealTimeAds_NinetyDayRampPlan",
            133,
            5,
            1.0,
            88.4,
            "NinetyDayRampPlanStreamingLoad_day90_oncall_own_Probe_009"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_010",
            "mentor_sync_okrs_scaleout",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "DistributedKV_NinetyDayRampPlan",
            175,
            1,
            1.15,
            82.5,
            "NinetyDayRampPlanScaleOut_mentor_sync_okrs_Probe_010"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_011",
            "week1_env_onboard_latencybudget",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "CloudInfra_NinetyDayRampPlan",
            245,
            2,
            1.3,
            73.8,
            "NinetyDayRampPlanLatencyBudget_week1_env_onboard_Probe_011"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_012",
            "day30_first_pr_memoryceiling",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "HyperScaleDB_NinetyDayRampPlan",
            75,
            3,
            1.45,
            92.4,
            "NinetyDayRampPlanMemoryCeiling_day30_first_pr_Probe_012"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_013",
            "day60_design_doc_regressioncheck",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "DevProductivity_NinetyDayRampPlan",
            93,
            4,
            1.6,
            89.4,
            "NinetyDayRampPlanRegressionCheck_day60_design_doc_Probe_013"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_014",
            "day90_oncall_own_zerodowntime",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "RealTimeAds_NinetyDayRampPlan",
            125,
            5,
            1.75,
            94.5,
            "NinetyDayRampPlanZeroDowntime_day90_oncall_own_Probe_014"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_015",
            "mentor_sync_okrs_staffreview",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "DistributedKV_NinetyDayRampPlan",
            163,
            1,
            1.9,
            89.8,
            "NinetyDayRampPlanStaffReview_mentor_sync_okrs_Probe_015"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_016",
            "week1_env_onboard_edgeboundary",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "CloudInfra_NinetyDayRampPlan",
            205,
            2,
            2.05,
            83.9,
            "NinetyDayRampPlanEdgeBoundary_week1_env_onboard_Probe_016"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_017",
            "day30_first_pr_faultrecovery",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "HyperScaleDB_NinetyDayRampPlan",
            190,
            3,
            2.2,
            75.2,
            "NinetyDayRampPlanFaultRecovery_day30_first_pr_Probe_017"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_018",
            "day60_design_doc_shardrebalance",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "DevProductivity_NinetyDayRampPlan",
            20,
            4,
            1.0,
            93.8,
            "NinetyDayRampPlanShardRebalance_day60_design_doc_Probe_018"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_019",
            "day90_oncall_own_lockcontention",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "RealTimeAds_NinetyDayRampPlan",
            38,
            5,
            1.15,
            90.8,
            "NinetyDayRampPlanLockContention_day90_oncall_own_Probe_019"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_020",
            "mentor_sync_okrs_invariantaudit",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "DistributedKV_NinetyDayRampPlan",
            70,
            1,
            1.3,
            86.1,
            "NinetyDayRampPlanInvariantAudit_mentor_sync_okrs_Probe_020"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_021",
            "week1_env_onboard_failoverdrill",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "CloudInfra_NinetyDayRampPlan",
            108,
            2,
            1.45,
            91.2,
            "NinetyDayRampPlanFailoverDrill_week1_env_onboard_Probe_021"
        ));
        return batch;
    }

    private static List<NinetyDayRampPlanScenarioSpec> loadPhaseTwoEntries() {
        List<NinetyDayRampPlanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_022",
            "day30_first_pr_lockcontention",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "FinTechLedger_NinetyDayRampPlan",
            215,
            3,
            1.6,
            78.0,
            "NinetyDayRampPlanLockContention_day30_first_pr_Probe_022"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_023",
            "day60_design_doc_invariantaudit",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "EdgeSecurity_NinetyDayRampPlan",
            45,
            4,
            1.75,
            96.0,
            "NinetyDayRampPlanInvariantAudit_day60_design_doc_Probe_023"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_024",
            "day90_oncall_own_failoverdrill",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "CorePlatform_NinetyDayRampPlan",
            63,
            5,
            1.9,
            93.6,
            "NinetyDayRampPlanFailoverDrill_day90_oncall_own_Probe_024"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_025",
            "mentor_sync_okrs_productiontrace",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "AutonomousML_NinetyDayRampPlan",
            95,
            1,
            2.05,
            88.9,
            "NinetyDayRampPlanProductionTrace_mentor_sync_okrs_Probe_025"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_026",
            "week1_env_onboard_baseline",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "StreamIngest_NinetyDayRampPlan",
            133,
            2,
            2.2,
            84.2,
            "NinetyDayRampPlanBaseline_week1_env_onboard_Probe_026"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_027",
            "day30_first_pr_streamingload",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "FinTechLedger_NinetyDayRampPlan",
            175,
            3,
            1.0,
            78.3,
            "NinetyDayRampPlanStreamingLoad_day30_first_pr_Probe_027"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_028",
            "day60_design_doc_scaleout",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "EdgeSecurity_NinetyDayRampPlan",
            245,
            4,
            1.15,
            79.4,
            "NinetyDayRampPlanScaleOut_day60_design_doc_Probe_028"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_029",
            "day90_oncall_own_latencybudget",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "CorePlatform_NinetyDayRampPlan",
            75,
            5,
            1.3,
            96.0,
            "NinetyDayRampPlanLatencyBudget_day90_oncall_own_Probe_029"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_030",
            "mentor_sync_okrs_memoryceiling",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "AutonomousML_NinetyDayRampPlan",
            93,
            1,
            1.45,
            95.0,
            "NinetyDayRampPlanMemoryCeiling_mentor_sync_okrs_Probe_030"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_031",
            "week1_env_onboard_regressioncheck",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "StreamIngest_NinetyDayRampPlan",
            125,
            2,
            1.6,
            90.3,
            "NinetyDayRampPlanRegressionCheck_week1_env_onboard_Probe_031"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_032",
            "day30_first_pr_zerodowntime",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "FinTechLedger_NinetyDayRampPlan",
            163,
            3,
            1.75,
            85.6,
            "NinetyDayRampPlanZeroDowntime_day30_first_pr_Probe_032"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_033",
            "day60_design_doc_staffreview",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "EdgeSecurity_NinetyDayRampPlan",
            205,
            4,
            1.9,
            79.7,
            "NinetyDayRampPlanStaffReview_day60_design_doc_Probe_033"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_034",
            "day90_oncall_own_edgeboundary",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "CorePlatform_NinetyDayRampPlan",
            190,
            5,
            2.05,
            71.0,
            "NinetyDayRampPlanEdgeBoundary_day90_oncall_own_Probe_034"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_035",
            "mentor_sync_okrs_faultrecovery",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "AutonomousML_NinetyDayRampPlan",
            20,
            1,
            2.2,
            96.0,
            "NinetyDayRampPlanFaultRecovery_mentor_sync_okrs_Probe_035"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_036",
            "week1_env_onboard_shardrebalance",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "StreamIngest_NinetyDayRampPlan",
            38,
            2,
            1.0,
            96.0,
            "NinetyDayRampPlanShardRebalance_week1_env_onboard_Probe_036"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_037",
            "day30_first_pr_lockcontention",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "FinTechLedger_NinetyDayRampPlan",
            70,
            3,
            1.15,
            91.7,
            "NinetyDayRampPlanLockContention_day30_first_pr_Probe_037"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_038",
            "day60_design_doc_invariantaudit",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "EdgeSecurity_NinetyDayRampPlan",
            108,
            4,
            1.3,
            87.0,
            "NinetyDayRampPlanInvariantAudit_day60_design_doc_Probe_038"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_039",
            "day90_oncall_own_failoverdrill",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "CorePlatform_NinetyDayRampPlan",
            150,
            5,
            1.45,
            81.1,
            "NinetyDayRampPlanFailoverDrill_day90_oncall_own_Probe_039"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_040",
            "mentor_sync_okrs_productiontrace",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "AutonomousML_NinetyDayRampPlan",
            220,
            1,
            1.6,
            72.4,
            "NinetyDayRampPlanProductionTrace_mentor_sync_okrs_Probe_040"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_041",
            "week1_env_onboard_baseline",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "StreamIngest_NinetyDayRampPlan",
            50,
            2,
            1.75,
            91.0,
            "NinetyDayRampPlanBaseline_week1_env_onboard_Probe_041"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_042",
            "day30_first_pr_streamingload",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "FinTechLedger_NinetyDayRampPlan",
            68,
            3,
            1.9,
            96.0,
            "NinetyDayRampPlanStreamingLoad_day30_first_pr_Probe_042"
        ));
        return batch;
    }

    private static List<NinetyDayRampPlanScenarioSpec> loadPhaseThreeEntries() {
        List<NinetyDayRampPlanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_043",
            "day60_design_doc_productiontrace",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "RealTimeAds_NinetyDayRampPlan",
            133,
            4,
            2.05,
            89.8,
            "NinetyDayRampPlanProductionTrace_day60_design_doc_Probe_043"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_044",
            "day90_oncall_own_baseline",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "DistributedKV_NinetyDayRampPlan",
            175,
            5,
            2.2,
            83.9,
            "NinetyDayRampPlanBaseline_day90_oncall_own_Probe_044"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_045",
            "mentor_sync_okrs_streamingload",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "CloudInfra_NinetyDayRampPlan",
            245,
            1,
            1.0,
            75.2,
            "NinetyDayRampPlanStreamingLoad_mentor_sync_okrs_Probe_045"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_046",
            "week1_env_onboard_scaleout",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "HyperScaleDB_NinetyDayRampPlan",
            75,
            2,
            1.15,
            93.8,
            "NinetyDayRampPlanScaleOut_week1_env_onboard_Probe_046"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_047",
            "day30_first_pr_latencybudget",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "DevProductivity_NinetyDayRampPlan",
            93,
            3,
            1.3,
            90.8,
            "NinetyDayRampPlanLatencyBudget_day30_first_pr_Probe_047"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_048",
            "day60_design_doc_memoryceiling",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "RealTimeAds_NinetyDayRampPlan",
            125,
            4,
            1.45,
            86.1,
            "NinetyDayRampPlanMemoryCeiling_day60_design_doc_Probe_048"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_049",
            "day90_oncall_own_regressioncheck",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "DistributedKV_NinetyDayRampPlan",
            163,
            5,
            1.6,
            91.2,
            "NinetyDayRampPlanRegressionCheck_day90_oncall_own_Probe_049"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_050",
            "mentor_sync_okrs_zerodowntime",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "CloudInfra_NinetyDayRampPlan",
            205,
            1,
            1.75,
            85.3,
            "NinetyDayRampPlanZeroDowntime_mentor_sync_okrs_Probe_050"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_051",
            "week1_env_onboard_staffreview",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "HyperScaleDB_NinetyDayRampPlan",
            190,
            2,
            1.9,
            76.6,
            "NinetyDayRampPlanStaffReview_week1_env_onboard_Probe_051"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_052",
            "day30_first_pr_edgeboundary",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "DevProductivity_NinetyDayRampPlan",
            20,
            3,
            2.05,
            95.2,
            "NinetyDayRampPlanEdgeBoundary_day30_first_pr_Probe_052"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_053",
            "day60_design_doc_faultrecovery",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "RealTimeAds_NinetyDayRampPlan",
            38,
            4,
            2.2,
            92.2,
            "NinetyDayRampPlanFaultRecovery_day60_design_doc_Probe_053"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_054",
            "day90_oncall_own_shardrebalance",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "DistributedKV_NinetyDayRampPlan",
            70,
            5,
            1.0,
            87.5,
            "NinetyDayRampPlanShardRebalance_day90_oncall_own_Probe_054"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_055",
            "mentor_sync_okrs_lockcontention",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "CloudInfra_NinetyDayRampPlan",
            108,
            1,
            1.15,
            82.8,
            "NinetyDayRampPlanLockContention_mentor_sync_okrs_Probe_055"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_056",
            "week1_env_onboard_invariantaudit",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "HyperScaleDB_NinetyDayRampPlan",
            150,
            2,
            1.3,
            86.7,
            "NinetyDayRampPlanInvariantAudit_week1_env_onboard_Probe_056"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_057",
            "day30_first_pr_failoverdrill",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "DevProductivity_NinetyDayRampPlan",
            220,
            3,
            1.45,
            78.0,
            "NinetyDayRampPlanFailoverDrill_day30_first_pr_Probe_057"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_058",
            "day60_design_doc_productiontrace",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "RealTimeAds_NinetyDayRampPlan",
            50,
            4,
            1.6,
            96.0,
            "NinetyDayRampPlanProductionTrace_day60_design_doc_Probe_058"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_059",
            "day90_oncall_own_baseline",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "DistributedKV_NinetyDayRampPlan",
            68,
            5,
            1.75,
            93.6,
            "NinetyDayRampPlanBaseline_day90_oncall_own_Probe_059"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_060",
            "mentor_sync_okrs_streamingload",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "CloudInfra_NinetyDayRampPlan",
            100,
            1,
            1.9,
            88.9,
            "NinetyDayRampPlanStreamingLoad_mentor_sync_okrs_Probe_060"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_061",
            "week1_env_onboard_scaleout",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "HyperScaleDB_NinetyDayRampPlan",
            138,
            2,
            2.05,
            84.2,
            "NinetyDayRampPlanScaleOut_week1_env_onboard_Probe_061"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_062",
            "day30_first_pr_latencybudget",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "DevProductivity_NinetyDayRampPlan",
            180,
            3,
            2.2,
            78.3,
            "NinetyDayRampPlanLatencyBudget_day30_first_pr_Probe_062"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_063",
            "day60_design_doc_memoryceiling",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "RealTimeAds_NinetyDayRampPlan",
            250,
            4,
            1.0,
            79.4,
            "NinetyDayRampPlanMemoryCeiling_day60_design_doc_Probe_063"
        ));
        return batch;
    }

    private static List<NinetyDayRampPlanScenarioSpec> loadPhaseFourEntries() {
        List<NinetyDayRampPlanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_064",
            "day90_oncall_own_scaleout",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "AutonomousML_NinetyDayRampPlan",
            93,
            5,
            1.15,
            96.0,
            "NinetyDayRampPlanScaleOut_day90_oncall_own_Probe_064"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_065",
            "mentor_sync_okrs_latencybudget",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "StreamIngest_NinetyDayRampPlan",
            125,
            1,
            1.3,
            91.7,
            "NinetyDayRampPlanLatencyBudget_mentor_sync_okrs_Probe_065"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_066",
            "week1_env_onboard_memoryceiling",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "FinTechLedger_NinetyDayRampPlan",
            163,
            2,
            1.45,
            87.0,
            "NinetyDayRampPlanMemoryCeiling_week1_env_onboard_Probe_066"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_067",
            "day30_first_pr_regressioncheck",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "EdgeSecurity_NinetyDayRampPlan",
            205,
            3,
            1.6,
            81.1,
            "NinetyDayRampPlanRegressionCheck_day30_first_pr_Probe_067"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_068",
            "day60_design_doc_zerodowntime",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "CorePlatform_NinetyDayRampPlan",
            190,
            4,
            1.75,
            72.4,
            "NinetyDayRampPlanZeroDowntime_day60_design_doc_Probe_068"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_069",
            "day90_oncall_own_staffreview",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "AutonomousML_NinetyDayRampPlan",
            20,
            5,
            1.9,
            91.0,
            "NinetyDayRampPlanStaffReview_day90_oncall_own_Probe_069"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_070",
            "mentor_sync_okrs_edgeboundary",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "StreamIngest_NinetyDayRampPlan",
            38,
            1,
            2.05,
            96.0,
            "NinetyDayRampPlanEdgeBoundary_mentor_sync_okrs_Probe_070"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_071",
            "week1_env_onboard_faultrecovery",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "FinTechLedger_NinetyDayRampPlan",
            70,
            2,
            2.2,
            93.1,
            "NinetyDayRampPlanFaultRecovery_week1_env_onboard_Probe_071"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_072",
            "day30_first_pr_shardrebalance",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "EdgeSecurity_NinetyDayRampPlan",
            108,
            3,
            1.0,
            88.4,
            "NinetyDayRampPlanShardRebalance_day30_first_pr_Probe_072"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_073",
            "day60_design_doc_lockcontention",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "CorePlatform_NinetyDayRampPlan",
            150,
            4,
            1.15,
            82.5,
            "NinetyDayRampPlanLockContention_day60_design_doc_Probe_073"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_074",
            "day90_oncall_own_invariantaudit",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "AutonomousML_NinetyDayRampPlan",
            220,
            5,
            1.3,
            73.8,
            "NinetyDayRampPlanInvariantAudit_day90_oncall_own_Probe_074"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_075",
            "mentor_sync_okrs_failoverdrill",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "StreamIngest_NinetyDayRampPlan",
            50,
            1,
            1.45,
            92.4,
            "NinetyDayRampPlanFailoverDrill_mentor_sync_okrs_Probe_075"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_076",
            "week1_env_onboard_productiontrace",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "FinTechLedger_NinetyDayRampPlan",
            68,
            2,
            1.6,
            89.4,
            "NinetyDayRampPlanProductionTrace_week1_env_onboard_Probe_076"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_077",
            "day30_first_pr_baseline",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "EdgeSecurity_NinetyDayRampPlan",
            100,
            3,
            1.75,
            94.5,
            "NinetyDayRampPlanBaseline_day30_first_pr_Probe_077"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_078",
            "day60_design_doc_streamingload",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "CorePlatform_NinetyDayRampPlan",
            138,
            4,
            1.9,
            89.8,
            "NinetyDayRampPlanStreamingLoad_day60_design_doc_Probe_078"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_079",
            "day90_oncall_own_scaleout",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "AutonomousML_NinetyDayRampPlan",
            180,
            5,
            2.05,
            83.9,
            "NinetyDayRampPlanScaleOut_day90_oncall_own_Probe_079"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_080",
            "mentor_sync_okrs_latencybudget",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "StreamIngest_NinetyDayRampPlan",
            250,
            1,
            2.2,
            75.2,
            "NinetyDayRampPlanLatencyBudget_mentor_sync_okrs_Probe_080"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_081",
            "week1_env_onboard_memoryceiling",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "FinTechLedger_NinetyDayRampPlan",
            80,
            2,
            1.0,
            93.8,
            "NinetyDayRampPlanMemoryCeiling_week1_env_onboard_Probe_081"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_082",
            "day30_first_pr_regressioncheck",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "EdgeSecurity_NinetyDayRampPlan",
            98,
            3,
            1.15,
            90.8,
            "NinetyDayRampPlanRegressionCheck_day30_first_pr_Probe_082"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_083",
            "day60_design_doc_zerodowntime",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "CorePlatform_NinetyDayRampPlan",
            130,
            4,
            1.3,
            86.1,
            "NinetyDayRampPlanZeroDowntime_day60_design_doc_Probe_083"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_084",
            "day90_oncall_own_staffreview",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "AutonomousML_NinetyDayRampPlan",
            168,
            5,
            1.45,
            91.2,
            "NinetyDayRampPlanStaffReview_day90_oncall_own_Probe_084"
        ));
        return batch;
    }

    private static List<NinetyDayRampPlanScenarioSpec> loadPhaseFiveEntries() {
        List<NinetyDayRampPlanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_085",
            "mentor_sync_okrs_regressioncheck",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "HyperScaleDB_NinetyDayRampPlan",
            190,
            1,
            1.6,
            78.0,
            "NinetyDayRampPlanRegressionCheck_mentor_sync_okrs_Probe_085"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_086",
            "week1_env_onboard_zerodowntime",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "DevProductivity_NinetyDayRampPlan",
            20,
            2,
            1.75,
            96.0,
            "NinetyDayRampPlanZeroDowntime_week1_env_onboard_Probe_086"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_087",
            "day30_first_pr_staffreview",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "RealTimeAds_NinetyDayRampPlan",
            38,
            3,
            1.9,
            93.6,
            "NinetyDayRampPlanStaffReview_day30_first_pr_Probe_087"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_088",
            "day60_design_doc_edgeboundary",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "DistributedKV_NinetyDayRampPlan",
            70,
            4,
            2.05,
            88.9,
            "NinetyDayRampPlanEdgeBoundary_day60_design_doc_Probe_088"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_089",
            "day90_oncall_own_faultrecovery",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "CloudInfra_NinetyDayRampPlan",
            108,
            5,
            2.2,
            84.2,
            "NinetyDayRampPlanFaultRecovery_day90_oncall_own_Probe_089"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_090",
            "mentor_sync_okrs_shardrebalance",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "HyperScaleDB_NinetyDayRampPlan",
            150,
            1,
            1.0,
            78.3,
            "NinetyDayRampPlanShardRebalance_mentor_sync_okrs_Probe_090"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_091",
            "week1_env_onboard_lockcontention",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "DevProductivity_NinetyDayRampPlan",
            220,
            2,
            1.15,
            79.4,
            "NinetyDayRampPlanLockContention_week1_env_onboard_Probe_091"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_092",
            "day30_first_pr_invariantaudit",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "RealTimeAds_NinetyDayRampPlan",
            50,
            3,
            1.3,
            96.0,
            "NinetyDayRampPlanInvariantAudit_day30_first_pr_Probe_092"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_093",
            "day60_design_doc_failoverdrill",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "DistributedKV_NinetyDayRampPlan",
            68,
            4,
            1.45,
            95.0,
            "NinetyDayRampPlanFailoverDrill_day60_design_doc_Probe_093"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_094",
            "day90_oncall_own_productiontrace",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "CloudInfra_NinetyDayRampPlan",
            100,
            5,
            1.6,
            90.3,
            "NinetyDayRampPlanProductionTrace_day90_oncall_own_Probe_094"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_095",
            "mentor_sync_okrs_baseline",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "HyperScaleDB_NinetyDayRampPlan",
            138,
            1,
            1.75,
            85.6,
            "NinetyDayRampPlanBaseline_mentor_sync_okrs_Probe_095"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_096",
            "week1_env_onboard_streamingload",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "DevProductivity_NinetyDayRampPlan",
            180,
            2,
            1.9,
            79.7,
            "NinetyDayRampPlanStreamingLoad_week1_env_onboard_Probe_096"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_097",
            "day30_first_pr_scaleout",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "RealTimeAds_NinetyDayRampPlan",
            250,
            3,
            2.05,
            71.0,
            "NinetyDayRampPlanScaleOut_day30_first_pr_Probe_097"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_098",
            "day60_design_doc_latencybudget",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "DistributedKV_NinetyDayRampPlan",
            80,
            4,
            2.2,
            96.0,
            "NinetyDayRampPlanLatencyBudget_day60_design_doc_Probe_098"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_099",
            "day90_oncall_own_memoryceiling",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "CloudInfra_NinetyDayRampPlan",
            98,
            5,
            1.0,
            96.0,
            "NinetyDayRampPlanMemoryCeiling_day90_oncall_own_Probe_099"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_100",
            "mentor_sync_okrs_regressioncheck",
            "O_N_LINEAR_NINETYDAYRAMPPLAN",
            "HyperScaleDB_NinetyDayRampPlan",
            130,
            1,
            1.15,
            91.7,
            "NinetyDayRampPlanRegressionCheck_mentor_sync_okrs_Probe_100"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_week1_env_onboard_101",
            "week1_env_onboard_zerodowntime",
            "O_N_LOG_N_NINETYDAYRAMPPLAN",
            "DevProductivity_NinetyDayRampPlan",
            168,
            2,
            1.3,
            87.0,
            "NinetyDayRampPlanZeroDowntime_week1_env_onboard_Probe_101"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day30_first_pr_102",
            "day30_first_pr_staffreview",
            "O_N_SQRT_N_NINETYDAYRAMPPLAN",
            "RealTimeAds_NinetyDayRampPlan",
            125,
            3,
            1.45,
            81.1,
            "NinetyDayRampPlanStaffReview_day30_first_pr_Probe_102"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day60_design_doc_103",
            "day60_design_doc_edgeboundary",
            "O_N_2_QUAD_NINETYDAYRAMPPLAN",
            "DistributedKV_NinetyDayRampPlan",
            195,
            4,
            1.6,
            72.4,
            "NinetyDayRampPlanEdgeBoundary_day60_design_doc_Probe_103"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_day90_oncall_own_104",
            "day90_oncall_own_faultrecovery",
            "O_1_CONST_NINETYDAYRAMPPLAN",
            "CloudInfra_NinetyDayRampPlan",
            25,
            5,
            1.75,
            91.0,
            "NinetyDayRampPlanFaultRecovery_day90_oncall_own_Probe_104"
        ));
        batch.add(new NinetyDayRampPlanScenarioSpec(
            "ninety_day_ramp_plan_mentor_sync_okrs_105",
            "mentor_sync_okrs_shardrebalance",
            "O_LOG_N_NINETYDAYRAMPPLAN",
            "HyperScaleDB_NinetyDayRampPlan",
            43,
            1,
            1.9,
            96.0,
            "NinetyDayRampPlanShardRebalance_mentor_sync_okrs_Probe_105"
        ));
        return batch;
    }

    public double computeNinetyDayRampPlanWeek1EnvOnboardMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NinetyDayRampPlan.week1_env_onboard");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeNinetyDayRampPlanDay30FirstPrMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NinetyDayRampPlan.day30_first_pr");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeNinetyDayRampPlanDay60DesignDocMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NinetyDayRampPlan.day60_design_doc");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeNinetyDayRampPlanDay90OncallOwnMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NinetyDayRampPlan.day90_oncall_own");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeNinetyDayRampPlanMentorSyncOkrsMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NinetyDayRampPlan.mentor_sync_okrs");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
