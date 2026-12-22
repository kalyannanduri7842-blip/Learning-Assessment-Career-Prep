package com.skillforge.curriculum.companytracks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CompanyLoopBlueprintCurriculumModule {

    public record CompanyLoopBlueprintScenarioSpec(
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

    public record CompanyLoopBlueprintEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<CompanyLoopBlueprintScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, CompanyLoopBlueprintScenarioSpec> registryIndex = new LinkedHashMap<>();

    public CompanyLoopBlueprintCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<CompanyLoopBlueprintScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public CompanyLoopBlueprintEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<CompanyLoopBlueprintScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new CompanyLoopBlueprintEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<CompanyLoopBlueprintScenarioSpec> loadPhaseOneEntries() {
        List<CompanyLoopBlueprintScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_001",
            "bar_raiser_weight_edgeboundary",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "CloudInfra_CompanyLoopBlueprint",
            33,
            2,
            1.15,
            96.0,
            "CompanyLoopBlueprintEdgeBoundary_bar_raiser_weight_Probe_001"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_002",
            "domain_round_mix_faultrecovery",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "HyperScaleDB_CompanyLoopBlueprint",
            65,
            3,
            1.3,
            91.7,
            "CompanyLoopBlueprintFaultRecovery_domain_round_mix_Probe_002"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_003",
            "team_match_prep_shardrebalance",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "DevProductivity_CompanyLoopBlueprint",
            103,
            4,
            1.45,
            87.0,
            "CompanyLoopBlueprintShardRebalance_team_match_prep_Probe_003"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_004",
            "cooldown_months_lockcontention",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "RealTimeAds_CompanyLoopBlueprint",
            145,
            5,
            1.6,
            81.1,
            "CompanyLoopBlueprintLockContention_cooldown_months_Probe_004"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_005",
            "prep_hours_budget_invariantaudit",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "DistributedKV_CompanyLoopBlueprint",
            215,
            1,
            1.75,
            72.4,
            "CompanyLoopBlueprintInvariantAudit_prep_hours_budget_Probe_005"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_006",
            "bar_raiser_weight_failoverdrill",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "CloudInfra_CompanyLoopBlueprint",
            45,
            2,
            1.9,
            91.0,
            "CompanyLoopBlueprintFailoverDrill_bar_raiser_weight_Probe_006"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_007",
            "domain_round_mix_productiontrace",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "HyperScaleDB_CompanyLoopBlueprint",
            63,
            3,
            2.05,
            96.0,
            "CompanyLoopBlueprintProductionTrace_domain_round_mix_Probe_007"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_008",
            "team_match_prep_baseline",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "DevProductivity_CompanyLoopBlueprint",
            95,
            4,
            2.2,
            93.1,
            "CompanyLoopBlueprintBaseline_team_match_prep_Probe_008"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_009",
            "cooldown_months_streamingload",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "RealTimeAds_CompanyLoopBlueprint",
            133,
            5,
            1.0,
            88.4,
            "CompanyLoopBlueprintStreamingLoad_cooldown_months_Probe_009"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_010",
            "prep_hours_budget_scaleout",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "DistributedKV_CompanyLoopBlueprint",
            175,
            1,
            1.15,
            82.5,
            "CompanyLoopBlueprintScaleOut_prep_hours_budget_Probe_010"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_011",
            "bar_raiser_weight_latencybudget",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "CloudInfra_CompanyLoopBlueprint",
            245,
            2,
            1.3,
            73.8,
            "CompanyLoopBlueprintLatencyBudget_bar_raiser_weight_Probe_011"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_012",
            "domain_round_mix_memoryceiling",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "HyperScaleDB_CompanyLoopBlueprint",
            75,
            3,
            1.45,
            92.4,
            "CompanyLoopBlueprintMemoryCeiling_domain_round_mix_Probe_012"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_013",
            "team_match_prep_regressioncheck",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "DevProductivity_CompanyLoopBlueprint",
            93,
            4,
            1.6,
            89.4,
            "CompanyLoopBlueprintRegressionCheck_team_match_prep_Probe_013"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_014",
            "cooldown_months_zerodowntime",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "RealTimeAds_CompanyLoopBlueprint",
            125,
            5,
            1.75,
            94.5,
            "CompanyLoopBlueprintZeroDowntime_cooldown_months_Probe_014"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_015",
            "prep_hours_budget_staffreview",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "DistributedKV_CompanyLoopBlueprint",
            163,
            1,
            1.9,
            89.8,
            "CompanyLoopBlueprintStaffReview_prep_hours_budget_Probe_015"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_016",
            "bar_raiser_weight_edgeboundary",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "CloudInfra_CompanyLoopBlueprint",
            205,
            2,
            2.05,
            83.9,
            "CompanyLoopBlueprintEdgeBoundary_bar_raiser_weight_Probe_016"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_017",
            "domain_round_mix_faultrecovery",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "HyperScaleDB_CompanyLoopBlueprint",
            190,
            3,
            2.2,
            75.2,
            "CompanyLoopBlueprintFaultRecovery_domain_round_mix_Probe_017"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_018",
            "team_match_prep_shardrebalance",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "DevProductivity_CompanyLoopBlueprint",
            20,
            4,
            1.0,
            93.8,
            "CompanyLoopBlueprintShardRebalance_team_match_prep_Probe_018"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_019",
            "cooldown_months_lockcontention",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "RealTimeAds_CompanyLoopBlueprint",
            38,
            5,
            1.15,
            90.8,
            "CompanyLoopBlueprintLockContention_cooldown_months_Probe_019"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_020",
            "prep_hours_budget_invariantaudit",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "DistributedKV_CompanyLoopBlueprint",
            70,
            1,
            1.3,
            86.1,
            "CompanyLoopBlueprintInvariantAudit_prep_hours_budget_Probe_020"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_021",
            "bar_raiser_weight_failoverdrill",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "CloudInfra_CompanyLoopBlueprint",
            108,
            2,
            1.45,
            91.2,
            "CompanyLoopBlueprintFailoverDrill_bar_raiser_weight_Probe_021"
        ));
        return batch;
    }

    private static List<CompanyLoopBlueprintScenarioSpec> loadPhaseTwoEntries() {
        List<CompanyLoopBlueprintScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_022",
            "domain_round_mix_lockcontention",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "FinTechLedger_CompanyLoopBlueprint",
            215,
            3,
            1.6,
            78.0,
            "CompanyLoopBlueprintLockContention_domain_round_mix_Probe_022"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_023",
            "team_match_prep_invariantaudit",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "EdgeSecurity_CompanyLoopBlueprint",
            45,
            4,
            1.75,
            96.0,
            "CompanyLoopBlueprintInvariantAudit_team_match_prep_Probe_023"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_024",
            "cooldown_months_failoverdrill",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "CorePlatform_CompanyLoopBlueprint",
            63,
            5,
            1.9,
            93.6,
            "CompanyLoopBlueprintFailoverDrill_cooldown_months_Probe_024"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_025",
            "prep_hours_budget_productiontrace",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "AutonomousML_CompanyLoopBlueprint",
            95,
            1,
            2.05,
            88.9,
            "CompanyLoopBlueprintProductionTrace_prep_hours_budget_Probe_025"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_026",
            "bar_raiser_weight_baseline",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "StreamIngest_CompanyLoopBlueprint",
            133,
            2,
            2.2,
            84.2,
            "CompanyLoopBlueprintBaseline_bar_raiser_weight_Probe_026"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_027",
            "domain_round_mix_streamingload",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "FinTechLedger_CompanyLoopBlueprint",
            175,
            3,
            1.0,
            78.3,
            "CompanyLoopBlueprintStreamingLoad_domain_round_mix_Probe_027"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_028",
            "team_match_prep_scaleout",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "EdgeSecurity_CompanyLoopBlueprint",
            245,
            4,
            1.15,
            79.4,
            "CompanyLoopBlueprintScaleOut_team_match_prep_Probe_028"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_029",
            "cooldown_months_latencybudget",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "CorePlatform_CompanyLoopBlueprint",
            75,
            5,
            1.3,
            96.0,
            "CompanyLoopBlueprintLatencyBudget_cooldown_months_Probe_029"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_030",
            "prep_hours_budget_memoryceiling",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "AutonomousML_CompanyLoopBlueprint",
            93,
            1,
            1.45,
            95.0,
            "CompanyLoopBlueprintMemoryCeiling_prep_hours_budget_Probe_030"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_031",
            "bar_raiser_weight_regressioncheck",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "StreamIngest_CompanyLoopBlueprint",
            125,
            2,
            1.6,
            90.3,
            "CompanyLoopBlueprintRegressionCheck_bar_raiser_weight_Probe_031"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_032",
            "domain_round_mix_zerodowntime",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "FinTechLedger_CompanyLoopBlueprint",
            163,
            3,
            1.75,
            85.6,
            "CompanyLoopBlueprintZeroDowntime_domain_round_mix_Probe_032"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_033",
            "team_match_prep_staffreview",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "EdgeSecurity_CompanyLoopBlueprint",
            205,
            4,
            1.9,
            79.7,
            "CompanyLoopBlueprintStaffReview_team_match_prep_Probe_033"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_034",
            "cooldown_months_edgeboundary",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "CorePlatform_CompanyLoopBlueprint",
            190,
            5,
            2.05,
            71.0,
            "CompanyLoopBlueprintEdgeBoundary_cooldown_months_Probe_034"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_035",
            "prep_hours_budget_faultrecovery",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "AutonomousML_CompanyLoopBlueprint",
            20,
            1,
            2.2,
            96.0,
            "CompanyLoopBlueprintFaultRecovery_prep_hours_budget_Probe_035"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_036",
            "bar_raiser_weight_shardrebalance",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "StreamIngest_CompanyLoopBlueprint",
            38,
            2,
            1.0,
            96.0,
            "CompanyLoopBlueprintShardRebalance_bar_raiser_weight_Probe_036"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_037",
            "domain_round_mix_lockcontention",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "FinTechLedger_CompanyLoopBlueprint",
            70,
            3,
            1.15,
            91.7,
            "CompanyLoopBlueprintLockContention_domain_round_mix_Probe_037"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_038",
            "team_match_prep_invariantaudit",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "EdgeSecurity_CompanyLoopBlueprint",
            108,
            4,
            1.3,
            87.0,
            "CompanyLoopBlueprintInvariantAudit_team_match_prep_Probe_038"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_039",
            "cooldown_months_failoverdrill",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "CorePlatform_CompanyLoopBlueprint",
            150,
            5,
            1.45,
            81.1,
            "CompanyLoopBlueprintFailoverDrill_cooldown_months_Probe_039"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_040",
            "prep_hours_budget_productiontrace",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "AutonomousML_CompanyLoopBlueprint",
            220,
            1,
            1.6,
            72.4,
            "CompanyLoopBlueprintProductionTrace_prep_hours_budget_Probe_040"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_041",
            "bar_raiser_weight_baseline",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "StreamIngest_CompanyLoopBlueprint",
            50,
            2,
            1.75,
            91.0,
            "CompanyLoopBlueprintBaseline_bar_raiser_weight_Probe_041"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_042",
            "domain_round_mix_streamingload",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "FinTechLedger_CompanyLoopBlueprint",
            68,
            3,
            1.9,
            96.0,
            "CompanyLoopBlueprintStreamingLoad_domain_round_mix_Probe_042"
        ));
        return batch;
    }

    private static List<CompanyLoopBlueprintScenarioSpec> loadPhaseThreeEntries() {
        List<CompanyLoopBlueprintScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_043",
            "team_match_prep_productiontrace",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "RealTimeAds_CompanyLoopBlueprint",
            133,
            4,
            2.05,
            89.8,
            "CompanyLoopBlueprintProductionTrace_team_match_prep_Probe_043"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_044",
            "cooldown_months_baseline",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "DistributedKV_CompanyLoopBlueprint",
            175,
            5,
            2.2,
            83.9,
            "CompanyLoopBlueprintBaseline_cooldown_months_Probe_044"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_045",
            "prep_hours_budget_streamingload",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "CloudInfra_CompanyLoopBlueprint",
            245,
            1,
            1.0,
            75.2,
            "CompanyLoopBlueprintStreamingLoad_prep_hours_budget_Probe_045"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_046",
            "bar_raiser_weight_scaleout",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "HyperScaleDB_CompanyLoopBlueprint",
            75,
            2,
            1.15,
            93.8,
            "CompanyLoopBlueprintScaleOut_bar_raiser_weight_Probe_046"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_047",
            "domain_round_mix_latencybudget",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "DevProductivity_CompanyLoopBlueprint",
            93,
            3,
            1.3,
            90.8,
            "CompanyLoopBlueprintLatencyBudget_domain_round_mix_Probe_047"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_048",
            "team_match_prep_memoryceiling",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "RealTimeAds_CompanyLoopBlueprint",
            125,
            4,
            1.45,
            86.1,
            "CompanyLoopBlueprintMemoryCeiling_team_match_prep_Probe_048"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_049",
            "cooldown_months_regressioncheck",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "DistributedKV_CompanyLoopBlueprint",
            163,
            5,
            1.6,
            91.2,
            "CompanyLoopBlueprintRegressionCheck_cooldown_months_Probe_049"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_050",
            "prep_hours_budget_zerodowntime",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "CloudInfra_CompanyLoopBlueprint",
            205,
            1,
            1.75,
            85.3,
            "CompanyLoopBlueprintZeroDowntime_prep_hours_budget_Probe_050"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_051",
            "bar_raiser_weight_staffreview",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "HyperScaleDB_CompanyLoopBlueprint",
            190,
            2,
            1.9,
            76.6,
            "CompanyLoopBlueprintStaffReview_bar_raiser_weight_Probe_051"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_052",
            "domain_round_mix_edgeboundary",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "DevProductivity_CompanyLoopBlueprint",
            20,
            3,
            2.05,
            95.2,
            "CompanyLoopBlueprintEdgeBoundary_domain_round_mix_Probe_052"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_053",
            "team_match_prep_faultrecovery",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "RealTimeAds_CompanyLoopBlueprint",
            38,
            4,
            2.2,
            92.2,
            "CompanyLoopBlueprintFaultRecovery_team_match_prep_Probe_053"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_054",
            "cooldown_months_shardrebalance",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "DistributedKV_CompanyLoopBlueprint",
            70,
            5,
            1.0,
            87.5,
            "CompanyLoopBlueprintShardRebalance_cooldown_months_Probe_054"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_055",
            "prep_hours_budget_lockcontention",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "CloudInfra_CompanyLoopBlueprint",
            108,
            1,
            1.15,
            82.8,
            "CompanyLoopBlueprintLockContention_prep_hours_budget_Probe_055"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_056",
            "bar_raiser_weight_invariantaudit",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "HyperScaleDB_CompanyLoopBlueprint",
            150,
            2,
            1.3,
            86.7,
            "CompanyLoopBlueprintInvariantAudit_bar_raiser_weight_Probe_056"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_057",
            "domain_round_mix_failoverdrill",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "DevProductivity_CompanyLoopBlueprint",
            220,
            3,
            1.45,
            78.0,
            "CompanyLoopBlueprintFailoverDrill_domain_round_mix_Probe_057"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_058",
            "team_match_prep_productiontrace",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "RealTimeAds_CompanyLoopBlueprint",
            50,
            4,
            1.6,
            96.0,
            "CompanyLoopBlueprintProductionTrace_team_match_prep_Probe_058"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_059",
            "cooldown_months_baseline",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "DistributedKV_CompanyLoopBlueprint",
            68,
            5,
            1.75,
            93.6,
            "CompanyLoopBlueprintBaseline_cooldown_months_Probe_059"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_060",
            "prep_hours_budget_streamingload",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "CloudInfra_CompanyLoopBlueprint",
            100,
            1,
            1.9,
            88.9,
            "CompanyLoopBlueprintStreamingLoad_prep_hours_budget_Probe_060"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_061",
            "bar_raiser_weight_scaleout",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "HyperScaleDB_CompanyLoopBlueprint",
            138,
            2,
            2.05,
            84.2,
            "CompanyLoopBlueprintScaleOut_bar_raiser_weight_Probe_061"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_062",
            "domain_round_mix_latencybudget",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "DevProductivity_CompanyLoopBlueprint",
            180,
            3,
            2.2,
            78.3,
            "CompanyLoopBlueprintLatencyBudget_domain_round_mix_Probe_062"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_063",
            "team_match_prep_memoryceiling",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "RealTimeAds_CompanyLoopBlueprint",
            250,
            4,
            1.0,
            79.4,
            "CompanyLoopBlueprintMemoryCeiling_team_match_prep_Probe_063"
        ));
        return batch;
    }

    private static List<CompanyLoopBlueprintScenarioSpec> loadPhaseFourEntries() {
        List<CompanyLoopBlueprintScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_064",
            "cooldown_months_scaleout",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "AutonomousML_CompanyLoopBlueprint",
            93,
            5,
            1.15,
            96.0,
            "CompanyLoopBlueprintScaleOut_cooldown_months_Probe_064"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_065",
            "prep_hours_budget_latencybudget",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "StreamIngest_CompanyLoopBlueprint",
            125,
            1,
            1.3,
            91.7,
            "CompanyLoopBlueprintLatencyBudget_prep_hours_budget_Probe_065"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_066",
            "bar_raiser_weight_memoryceiling",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "FinTechLedger_CompanyLoopBlueprint",
            163,
            2,
            1.45,
            87.0,
            "CompanyLoopBlueprintMemoryCeiling_bar_raiser_weight_Probe_066"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_067",
            "domain_round_mix_regressioncheck",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "EdgeSecurity_CompanyLoopBlueprint",
            205,
            3,
            1.6,
            81.1,
            "CompanyLoopBlueprintRegressionCheck_domain_round_mix_Probe_067"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_068",
            "team_match_prep_zerodowntime",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "CorePlatform_CompanyLoopBlueprint",
            190,
            4,
            1.75,
            72.4,
            "CompanyLoopBlueprintZeroDowntime_team_match_prep_Probe_068"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_069",
            "cooldown_months_staffreview",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "AutonomousML_CompanyLoopBlueprint",
            20,
            5,
            1.9,
            91.0,
            "CompanyLoopBlueprintStaffReview_cooldown_months_Probe_069"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_070",
            "prep_hours_budget_edgeboundary",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "StreamIngest_CompanyLoopBlueprint",
            38,
            1,
            2.05,
            96.0,
            "CompanyLoopBlueprintEdgeBoundary_prep_hours_budget_Probe_070"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_071",
            "bar_raiser_weight_faultrecovery",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "FinTechLedger_CompanyLoopBlueprint",
            70,
            2,
            2.2,
            93.1,
            "CompanyLoopBlueprintFaultRecovery_bar_raiser_weight_Probe_071"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_072",
            "domain_round_mix_shardrebalance",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "EdgeSecurity_CompanyLoopBlueprint",
            108,
            3,
            1.0,
            88.4,
            "CompanyLoopBlueprintShardRebalance_domain_round_mix_Probe_072"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_073",
            "team_match_prep_lockcontention",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "CorePlatform_CompanyLoopBlueprint",
            150,
            4,
            1.15,
            82.5,
            "CompanyLoopBlueprintLockContention_team_match_prep_Probe_073"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_074",
            "cooldown_months_invariantaudit",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "AutonomousML_CompanyLoopBlueprint",
            220,
            5,
            1.3,
            73.8,
            "CompanyLoopBlueprintInvariantAudit_cooldown_months_Probe_074"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_075",
            "prep_hours_budget_failoverdrill",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "StreamIngest_CompanyLoopBlueprint",
            50,
            1,
            1.45,
            92.4,
            "CompanyLoopBlueprintFailoverDrill_prep_hours_budget_Probe_075"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_076",
            "bar_raiser_weight_productiontrace",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "FinTechLedger_CompanyLoopBlueprint",
            68,
            2,
            1.6,
            89.4,
            "CompanyLoopBlueprintProductionTrace_bar_raiser_weight_Probe_076"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_077",
            "domain_round_mix_baseline",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "EdgeSecurity_CompanyLoopBlueprint",
            100,
            3,
            1.75,
            94.5,
            "CompanyLoopBlueprintBaseline_domain_round_mix_Probe_077"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_078",
            "team_match_prep_streamingload",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "CorePlatform_CompanyLoopBlueprint",
            138,
            4,
            1.9,
            89.8,
            "CompanyLoopBlueprintStreamingLoad_team_match_prep_Probe_078"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_079",
            "cooldown_months_scaleout",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "AutonomousML_CompanyLoopBlueprint",
            180,
            5,
            2.05,
            83.9,
            "CompanyLoopBlueprintScaleOut_cooldown_months_Probe_079"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_080",
            "prep_hours_budget_latencybudget",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "StreamIngest_CompanyLoopBlueprint",
            250,
            1,
            2.2,
            75.2,
            "CompanyLoopBlueprintLatencyBudget_prep_hours_budget_Probe_080"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_081",
            "bar_raiser_weight_memoryceiling",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "FinTechLedger_CompanyLoopBlueprint",
            80,
            2,
            1.0,
            93.8,
            "CompanyLoopBlueprintMemoryCeiling_bar_raiser_weight_Probe_081"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_082",
            "domain_round_mix_regressioncheck",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "EdgeSecurity_CompanyLoopBlueprint",
            98,
            3,
            1.15,
            90.8,
            "CompanyLoopBlueprintRegressionCheck_domain_round_mix_Probe_082"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_083",
            "team_match_prep_zerodowntime",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "CorePlatform_CompanyLoopBlueprint",
            130,
            4,
            1.3,
            86.1,
            "CompanyLoopBlueprintZeroDowntime_team_match_prep_Probe_083"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_084",
            "cooldown_months_staffreview",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "AutonomousML_CompanyLoopBlueprint",
            168,
            5,
            1.45,
            91.2,
            "CompanyLoopBlueprintStaffReview_cooldown_months_Probe_084"
        ));
        return batch;
    }

    private static List<CompanyLoopBlueprintScenarioSpec> loadPhaseFiveEntries() {
        List<CompanyLoopBlueprintScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_085",
            "prep_hours_budget_regressioncheck",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "HyperScaleDB_CompanyLoopBlueprint",
            190,
            1,
            1.6,
            78.0,
            "CompanyLoopBlueprintRegressionCheck_prep_hours_budget_Probe_085"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_086",
            "bar_raiser_weight_zerodowntime",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "DevProductivity_CompanyLoopBlueprint",
            20,
            2,
            1.75,
            96.0,
            "CompanyLoopBlueprintZeroDowntime_bar_raiser_weight_Probe_086"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_087",
            "domain_round_mix_staffreview",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "RealTimeAds_CompanyLoopBlueprint",
            38,
            3,
            1.9,
            93.6,
            "CompanyLoopBlueprintStaffReview_domain_round_mix_Probe_087"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_088",
            "team_match_prep_edgeboundary",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "DistributedKV_CompanyLoopBlueprint",
            70,
            4,
            2.05,
            88.9,
            "CompanyLoopBlueprintEdgeBoundary_team_match_prep_Probe_088"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_089",
            "cooldown_months_faultrecovery",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "CloudInfra_CompanyLoopBlueprint",
            108,
            5,
            2.2,
            84.2,
            "CompanyLoopBlueprintFaultRecovery_cooldown_months_Probe_089"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_090",
            "prep_hours_budget_shardrebalance",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "HyperScaleDB_CompanyLoopBlueprint",
            150,
            1,
            1.0,
            78.3,
            "CompanyLoopBlueprintShardRebalance_prep_hours_budget_Probe_090"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_091",
            "bar_raiser_weight_lockcontention",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "DevProductivity_CompanyLoopBlueprint",
            220,
            2,
            1.15,
            79.4,
            "CompanyLoopBlueprintLockContention_bar_raiser_weight_Probe_091"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_092",
            "domain_round_mix_invariantaudit",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "RealTimeAds_CompanyLoopBlueprint",
            50,
            3,
            1.3,
            96.0,
            "CompanyLoopBlueprintInvariantAudit_domain_round_mix_Probe_092"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_093",
            "team_match_prep_failoverdrill",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "DistributedKV_CompanyLoopBlueprint",
            68,
            4,
            1.45,
            95.0,
            "CompanyLoopBlueprintFailoverDrill_team_match_prep_Probe_093"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_094",
            "cooldown_months_productiontrace",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "CloudInfra_CompanyLoopBlueprint",
            100,
            5,
            1.6,
            90.3,
            "CompanyLoopBlueprintProductionTrace_cooldown_months_Probe_094"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_095",
            "prep_hours_budget_baseline",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "HyperScaleDB_CompanyLoopBlueprint",
            138,
            1,
            1.75,
            85.6,
            "CompanyLoopBlueprintBaseline_prep_hours_budget_Probe_095"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_096",
            "bar_raiser_weight_streamingload",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "DevProductivity_CompanyLoopBlueprint",
            180,
            2,
            1.9,
            79.7,
            "CompanyLoopBlueprintStreamingLoad_bar_raiser_weight_Probe_096"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_097",
            "domain_round_mix_scaleout",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "RealTimeAds_CompanyLoopBlueprint",
            250,
            3,
            2.05,
            71.0,
            "CompanyLoopBlueprintScaleOut_domain_round_mix_Probe_097"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_098",
            "team_match_prep_latencybudget",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "DistributedKV_CompanyLoopBlueprint",
            80,
            4,
            2.2,
            96.0,
            "CompanyLoopBlueprintLatencyBudget_team_match_prep_Probe_098"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_099",
            "cooldown_months_memoryceiling",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "CloudInfra_CompanyLoopBlueprint",
            98,
            5,
            1.0,
            96.0,
            "CompanyLoopBlueprintMemoryCeiling_cooldown_months_Probe_099"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_100",
            "prep_hours_budget_regressioncheck",
            "O_N_LINEAR_COMPANYLOOPBLUEPRINT",
            "HyperScaleDB_CompanyLoopBlueprint",
            130,
            1,
            1.15,
            91.7,
            "CompanyLoopBlueprintRegressionCheck_prep_hours_budget_Probe_100"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_bar_raiser_weight_101",
            "bar_raiser_weight_zerodowntime",
            "O_N_LOG_N_COMPANYLOOPBLUEPRINT",
            "DevProductivity_CompanyLoopBlueprint",
            168,
            2,
            1.3,
            87.0,
            "CompanyLoopBlueprintZeroDowntime_bar_raiser_weight_Probe_101"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_domain_round_mix_102",
            "domain_round_mix_staffreview",
            "O_N_SQRT_N_COMPANYLOOPBLUEPRINT",
            "RealTimeAds_CompanyLoopBlueprint",
            125,
            3,
            1.45,
            81.1,
            "CompanyLoopBlueprintStaffReview_domain_round_mix_Probe_102"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_team_match_prep_103",
            "team_match_prep_edgeboundary",
            "O_N_2_QUAD_COMPANYLOOPBLUEPRINT",
            "DistributedKV_CompanyLoopBlueprint",
            195,
            4,
            1.6,
            72.4,
            "CompanyLoopBlueprintEdgeBoundary_team_match_prep_Probe_103"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_cooldown_months_104",
            "cooldown_months_faultrecovery",
            "O_1_CONST_COMPANYLOOPBLUEPRINT",
            "CloudInfra_CompanyLoopBlueprint",
            25,
            5,
            1.75,
            91.0,
            "CompanyLoopBlueprintFaultRecovery_cooldown_months_Probe_104"
        ));
        batch.add(new CompanyLoopBlueprintScenarioSpec(
            "company_loop_blueprint_prep_hours_budget_105",
            "prep_hours_budget_shardrebalance",
            "O_LOG_N_COMPANYLOOPBLUEPRINT",
            "HyperScaleDB_CompanyLoopBlueprint",
            43,
            1,
            1.9,
            96.0,
            "CompanyLoopBlueprintShardRebalance_prep_hours_budget_Probe_105"
        ));
        return batch;
    }

    public double computeCompanyLoopBlueprintBarRaiserWeightMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CompanyLoopBlueprint.bar_raiser_weight");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCompanyLoopBlueprintDomainRoundMixMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CompanyLoopBlueprint.domain_round_mix");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCompanyLoopBlueprintTeamMatchPrepMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CompanyLoopBlueprint.team_match_prep");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCompanyLoopBlueprintCooldownMonthsMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CompanyLoopBlueprint.cooldown_months");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeCompanyLoopBlueprintPrepHoursBudgetMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for CompanyLoopBlueprint.prep_hours_budget");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
