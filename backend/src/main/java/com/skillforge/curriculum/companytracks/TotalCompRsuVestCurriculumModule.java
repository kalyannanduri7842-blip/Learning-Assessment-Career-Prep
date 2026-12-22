package com.skillforge.curriculum.companytracks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TotalCompRsuVestCurriculumModule {

    public record TotalCompRsuVestScenarioSpec(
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

    public record TotalCompRsuVestEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<TotalCompRsuVestScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, TotalCompRsuVestScenarioSpec> registryIndex = new LinkedHashMap<>();

    public TotalCompRsuVestCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<TotalCompRsuVestScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public TotalCompRsuVestEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<TotalCompRsuVestScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new TotalCompRsuVestEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<TotalCompRsuVestScenarioSpec> loadPhaseOneEntries() {
        List<TotalCompRsuVestScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_001",
            "cliff_one_year_pct_edgeboundary",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "CloudInfra_TotalCompRsuVest",
            33,
            2,
            1.15,
            96.0,
            "TotalCompRsuVestEdgeBoundary_cliff_one_year_pct_Probe_001"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_002",
            "quarterly_vest_step_faultrecovery",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "HyperScaleDB_TotalCompRsuVest",
            65,
            3,
            1.3,
            91.7,
            "TotalCompRsuVestFaultRecovery_quarterly_vest_step_Probe_002"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_003",
            "refresh_equity_est_shardrebalance",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "DevProductivity_TotalCompRsuVest",
            103,
            4,
            1.45,
            87.0,
            "TotalCompRsuVestShardRebalance_refresh_equity_est_Probe_003"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_004",
            "signon_amortize_lockcontention",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "RealTimeAds_TotalCompRsuVest",
            145,
            5,
            1.6,
            81.1,
            "TotalCompRsuVestLockContention_signon_amortize_Probe_004"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_005",
            "tax_bracket_eff_invariantaudit",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "DistributedKV_TotalCompRsuVest",
            215,
            1,
            1.75,
            72.4,
            "TotalCompRsuVestInvariantAudit_tax_bracket_eff_Probe_005"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_006",
            "cliff_one_year_pct_failoverdrill",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "CloudInfra_TotalCompRsuVest",
            45,
            2,
            1.9,
            91.0,
            "TotalCompRsuVestFailoverDrill_cliff_one_year_pct_Probe_006"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_007",
            "quarterly_vest_step_productiontrace",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "HyperScaleDB_TotalCompRsuVest",
            63,
            3,
            2.05,
            96.0,
            "TotalCompRsuVestProductionTrace_quarterly_vest_step_Probe_007"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_008",
            "refresh_equity_est_baseline",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "DevProductivity_TotalCompRsuVest",
            95,
            4,
            2.2,
            93.1,
            "TotalCompRsuVestBaseline_refresh_equity_est_Probe_008"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_009",
            "signon_amortize_streamingload",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "RealTimeAds_TotalCompRsuVest",
            133,
            5,
            1.0,
            88.4,
            "TotalCompRsuVestStreamingLoad_signon_amortize_Probe_009"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_010",
            "tax_bracket_eff_scaleout",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "DistributedKV_TotalCompRsuVest",
            175,
            1,
            1.15,
            82.5,
            "TotalCompRsuVestScaleOut_tax_bracket_eff_Probe_010"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_011",
            "cliff_one_year_pct_latencybudget",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "CloudInfra_TotalCompRsuVest",
            245,
            2,
            1.3,
            73.8,
            "TotalCompRsuVestLatencyBudget_cliff_one_year_pct_Probe_011"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_012",
            "quarterly_vest_step_memoryceiling",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "HyperScaleDB_TotalCompRsuVest",
            75,
            3,
            1.45,
            92.4,
            "TotalCompRsuVestMemoryCeiling_quarterly_vest_step_Probe_012"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_013",
            "refresh_equity_est_regressioncheck",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "DevProductivity_TotalCompRsuVest",
            93,
            4,
            1.6,
            89.4,
            "TotalCompRsuVestRegressionCheck_refresh_equity_est_Probe_013"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_014",
            "signon_amortize_zerodowntime",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "RealTimeAds_TotalCompRsuVest",
            125,
            5,
            1.75,
            94.5,
            "TotalCompRsuVestZeroDowntime_signon_amortize_Probe_014"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_015",
            "tax_bracket_eff_staffreview",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "DistributedKV_TotalCompRsuVest",
            163,
            1,
            1.9,
            89.8,
            "TotalCompRsuVestStaffReview_tax_bracket_eff_Probe_015"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_016",
            "cliff_one_year_pct_edgeboundary",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "CloudInfra_TotalCompRsuVest",
            205,
            2,
            2.05,
            83.9,
            "TotalCompRsuVestEdgeBoundary_cliff_one_year_pct_Probe_016"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_017",
            "quarterly_vest_step_faultrecovery",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "HyperScaleDB_TotalCompRsuVest",
            190,
            3,
            2.2,
            75.2,
            "TotalCompRsuVestFaultRecovery_quarterly_vest_step_Probe_017"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_018",
            "refresh_equity_est_shardrebalance",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "DevProductivity_TotalCompRsuVest",
            20,
            4,
            1.0,
            93.8,
            "TotalCompRsuVestShardRebalance_refresh_equity_est_Probe_018"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_019",
            "signon_amortize_lockcontention",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "RealTimeAds_TotalCompRsuVest",
            38,
            5,
            1.15,
            90.8,
            "TotalCompRsuVestLockContention_signon_amortize_Probe_019"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_020",
            "tax_bracket_eff_invariantaudit",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "DistributedKV_TotalCompRsuVest",
            70,
            1,
            1.3,
            86.1,
            "TotalCompRsuVestInvariantAudit_tax_bracket_eff_Probe_020"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_021",
            "cliff_one_year_pct_failoverdrill",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "CloudInfra_TotalCompRsuVest",
            108,
            2,
            1.45,
            91.2,
            "TotalCompRsuVestFailoverDrill_cliff_one_year_pct_Probe_021"
        ));
        return batch;
    }

    private static List<TotalCompRsuVestScenarioSpec> loadPhaseTwoEntries() {
        List<TotalCompRsuVestScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_022",
            "quarterly_vest_step_lockcontention",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "FinTechLedger_TotalCompRsuVest",
            215,
            3,
            1.6,
            78.0,
            "TotalCompRsuVestLockContention_quarterly_vest_step_Probe_022"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_023",
            "refresh_equity_est_invariantaudit",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "EdgeSecurity_TotalCompRsuVest",
            45,
            4,
            1.75,
            96.0,
            "TotalCompRsuVestInvariantAudit_refresh_equity_est_Probe_023"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_024",
            "signon_amortize_failoverdrill",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "CorePlatform_TotalCompRsuVest",
            63,
            5,
            1.9,
            93.6,
            "TotalCompRsuVestFailoverDrill_signon_amortize_Probe_024"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_025",
            "tax_bracket_eff_productiontrace",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "AutonomousML_TotalCompRsuVest",
            95,
            1,
            2.05,
            88.9,
            "TotalCompRsuVestProductionTrace_tax_bracket_eff_Probe_025"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_026",
            "cliff_one_year_pct_baseline",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "StreamIngest_TotalCompRsuVest",
            133,
            2,
            2.2,
            84.2,
            "TotalCompRsuVestBaseline_cliff_one_year_pct_Probe_026"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_027",
            "quarterly_vest_step_streamingload",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "FinTechLedger_TotalCompRsuVest",
            175,
            3,
            1.0,
            78.3,
            "TotalCompRsuVestStreamingLoad_quarterly_vest_step_Probe_027"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_028",
            "refresh_equity_est_scaleout",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "EdgeSecurity_TotalCompRsuVest",
            245,
            4,
            1.15,
            79.4,
            "TotalCompRsuVestScaleOut_refresh_equity_est_Probe_028"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_029",
            "signon_amortize_latencybudget",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "CorePlatform_TotalCompRsuVest",
            75,
            5,
            1.3,
            96.0,
            "TotalCompRsuVestLatencyBudget_signon_amortize_Probe_029"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_030",
            "tax_bracket_eff_memoryceiling",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "AutonomousML_TotalCompRsuVest",
            93,
            1,
            1.45,
            95.0,
            "TotalCompRsuVestMemoryCeiling_tax_bracket_eff_Probe_030"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_031",
            "cliff_one_year_pct_regressioncheck",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "StreamIngest_TotalCompRsuVest",
            125,
            2,
            1.6,
            90.3,
            "TotalCompRsuVestRegressionCheck_cliff_one_year_pct_Probe_031"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_032",
            "quarterly_vest_step_zerodowntime",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "FinTechLedger_TotalCompRsuVest",
            163,
            3,
            1.75,
            85.6,
            "TotalCompRsuVestZeroDowntime_quarterly_vest_step_Probe_032"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_033",
            "refresh_equity_est_staffreview",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "EdgeSecurity_TotalCompRsuVest",
            205,
            4,
            1.9,
            79.7,
            "TotalCompRsuVestStaffReview_refresh_equity_est_Probe_033"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_034",
            "signon_amortize_edgeboundary",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "CorePlatform_TotalCompRsuVest",
            190,
            5,
            2.05,
            71.0,
            "TotalCompRsuVestEdgeBoundary_signon_amortize_Probe_034"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_035",
            "tax_bracket_eff_faultrecovery",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "AutonomousML_TotalCompRsuVest",
            20,
            1,
            2.2,
            96.0,
            "TotalCompRsuVestFaultRecovery_tax_bracket_eff_Probe_035"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_036",
            "cliff_one_year_pct_shardrebalance",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "StreamIngest_TotalCompRsuVest",
            38,
            2,
            1.0,
            96.0,
            "TotalCompRsuVestShardRebalance_cliff_one_year_pct_Probe_036"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_037",
            "quarterly_vest_step_lockcontention",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "FinTechLedger_TotalCompRsuVest",
            70,
            3,
            1.15,
            91.7,
            "TotalCompRsuVestLockContention_quarterly_vest_step_Probe_037"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_038",
            "refresh_equity_est_invariantaudit",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "EdgeSecurity_TotalCompRsuVest",
            108,
            4,
            1.3,
            87.0,
            "TotalCompRsuVestInvariantAudit_refresh_equity_est_Probe_038"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_039",
            "signon_amortize_failoverdrill",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "CorePlatform_TotalCompRsuVest",
            150,
            5,
            1.45,
            81.1,
            "TotalCompRsuVestFailoverDrill_signon_amortize_Probe_039"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_040",
            "tax_bracket_eff_productiontrace",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "AutonomousML_TotalCompRsuVest",
            220,
            1,
            1.6,
            72.4,
            "TotalCompRsuVestProductionTrace_tax_bracket_eff_Probe_040"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_041",
            "cliff_one_year_pct_baseline",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "StreamIngest_TotalCompRsuVest",
            50,
            2,
            1.75,
            91.0,
            "TotalCompRsuVestBaseline_cliff_one_year_pct_Probe_041"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_042",
            "quarterly_vest_step_streamingload",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "FinTechLedger_TotalCompRsuVest",
            68,
            3,
            1.9,
            96.0,
            "TotalCompRsuVestStreamingLoad_quarterly_vest_step_Probe_042"
        ));
        return batch;
    }

    private static List<TotalCompRsuVestScenarioSpec> loadPhaseThreeEntries() {
        List<TotalCompRsuVestScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_043",
            "refresh_equity_est_productiontrace",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "RealTimeAds_TotalCompRsuVest",
            133,
            4,
            2.05,
            89.8,
            "TotalCompRsuVestProductionTrace_refresh_equity_est_Probe_043"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_044",
            "signon_amortize_baseline",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "DistributedKV_TotalCompRsuVest",
            175,
            5,
            2.2,
            83.9,
            "TotalCompRsuVestBaseline_signon_amortize_Probe_044"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_045",
            "tax_bracket_eff_streamingload",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "CloudInfra_TotalCompRsuVest",
            245,
            1,
            1.0,
            75.2,
            "TotalCompRsuVestStreamingLoad_tax_bracket_eff_Probe_045"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_046",
            "cliff_one_year_pct_scaleout",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "HyperScaleDB_TotalCompRsuVest",
            75,
            2,
            1.15,
            93.8,
            "TotalCompRsuVestScaleOut_cliff_one_year_pct_Probe_046"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_047",
            "quarterly_vest_step_latencybudget",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "DevProductivity_TotalCompRsuVest",
            93,
            3,
            1.3,
            90.8,
            "TotalCompRsuVestLatencyBudget_quarterly_vest_step_Probe_047"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_048",
            "refresh_equity_est_memoryceiling",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "RealTimeAds_TotalCompRsuVest",
            125,
            4,
            1.45,
            86.1,
            "TotalCompRsuVestMemoryCeiling_refresh_equity_est_Probe_048"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_049",
            "signon_amortize_regressioncheck",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "DistributedKV_TotalCompRsuVest",
            163,
            5,
            1.6,
            91.2,
            "TotalCompRsuVestRegressionCheck_signon_amortize_Probe_049"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_050",
            "tax_bracket_eff_zerodowntime",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "CloudInfra_TotalCompRsuVest",
            205,
            1,
            1.75,
            85.3,
            "TotalCompRsuVestZeroDowntime_tax_bracket_eff_Probe_050"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_051",
            "cliff_one_year_pct_staffreview",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "HyperScaleDB_TotalCompRsuVest",
            190,
            2,
            1.9,
            76.6,
            "TotalCompRsuVestStaffReview_cliff_one_year_pct_Probe_051"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_052",
            "quarterly_vest_step_edgeboundary",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "DevProductivity_TotalCompRsuVest",
            20,
            3,
            2.05,
            95.2,
            "TotalCompRsuVestEdgeBoundary_quarterly_vest_step_Probe_052"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_053",
            "refresh_equity_est_faultrecovery",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "RealTimeAds_TotalCompRsuVest",
            38,
            4,
            2.2,
            92.2,
            "TotalCompRsuVestFaultRecovery_refresh_equity_est_Probe_053"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_054",
            "signon_amortize_shardrebalance",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "DistributedKV_TotalCompRsuVest",
            70,
            5,
            1.0,
            87.5,
            "TotalCompRsuVestShardRebalance_signon_amortize_Probe_054"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_055",
            "tax_bracket_eff_lockcontention",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "CloudInfra_TotalCompRsuVest",
            108,
            1,
            1.15,
            82.8,
            "TotalCompRsuVestLockContention_tax_bracket_eff_Probe_055"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_056",
            "cliff_one_year_pct_invariantaudit",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "HyperScaleDB_TotalCompRsuVest",
            150,
            2,
            1.3,
            86.7,
            "TotalCompRsuVestInvariantAudit_cliff_one_year_pct_Probe_056"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_057",
            "quarterly_vest_step_failoverdrill",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "DevProductivity_TotalCompRsuVest",
            220,
            3,
            1.45,
            78.0,
            "TotalCompRsuVestFailoverDrill_quarterly_vest_step_Probe_057"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_058",
            "refresh_equity_est_productiontrace",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "RealTimeAds_TotalCompRsuVest",
            50,
            4,
            1.6,
            96.0,
            "TotalCompRsuVestProductionTrace_refresh_equity_est_Probe_058"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_059",
            "signon_amortize_baseline",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "DistributedKV_TotalCompRsuVest",
            68,
            5,
            1.75,
            93.6,
            "TotalCompRsuVestBaseline_signon_amortize_Probe_059"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_060",
            "tax_bracket_eff_streamingload",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "CloudInfra_TotalCompRsuVest",
            100,
            1,
            1.9,
            88.9,
            "TotalCompRsuVestStreamingLoad_tax_bracket_eff_Probe_060"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_061",
            "cliff_one_year_pct_scaleout",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "HyperScaleDB_TotalCompRsuVest",
            138,
            2,
            2.05,
            84.2,
            "TotalCompRsuVestScaleOut_cliff_one_year_pct_Probe_061"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_062",
            "quarterly_vest_step_latencybudget",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "DevProductivity_TotalCompRsuVest",
            180,
            3,
            2.2,
            78.3,
            "TotalCompRsuVestLatencyBudget_quarterly_vest_step_Probe_062"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_063",
            "refresh_equity_est_memoryceiling",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "RealTimeAds_TotalCompRsuVest",
            250,
            4,
            1.0,
            79.4,
            "TotalCompRsuVestMemoryCeiling_refresh_equity_est_Probe_063"
        ));
        return batch;
    }

    private static List<TotalCompRsuVestScenarioSpec> loadPhaseFourEntries() {
        List<TotalCompRsuVestScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_064",
            "signon_amortize_scaleout",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "AutonomousML_TotalCompRsuVest",
            93,
            5,
            1.15,
            96.0,
            "TotalCompRsuVestScaleOut_signon_amortize_Probe_064"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_065",
            "tax_bracket_eff_latencybudget",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "StreamIngest_TotalCompRsuVest",
            125,
            1,
            1.3,
            91.7,
            "TotalCompRsuVestLatencyBudget_tax_bracket_eff_Probe_065"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_066",
            "cliff_one_year_pct_memoryceiling",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "FinTechLedger_TotalCompRsuVest",
            163,
            2,
            1.45,
            87.0,
            "TotalCompRsuVestMemoryCeiling_cliff_one_year_pct_Probe_066"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_067",
            "quarterly_vest_step_regressioncheck",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "EdgeSecurity_TotalCompRsuVest",
            205,
            3,
            1.6,
            81.1,
            "TotalCompRsuVestRegressionCheck_quarterly_vest_step_Probe_067"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_068",
            "refresh_equity_est_zerodowntime",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "CorePlatform_TotalCompRsuVest",
            190,
            4,
            1.75,
            72.4,
            "TotalCompRsuVestZeroDowntime_refresh_equity_est_Probe_068"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_069",
            "signon_amortize_staffreview",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "AutonomousML_TotalCompRsuVest",
            20,
            5,
            1.9,
            91.0,
            "TotalCompRsuVestStaffReview_signon_amortize_Probe_069"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_070",
            "tax_bracket_eff_edgeboundary",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "StreamIngest_TotalCompRsuVest",
            38,
            1,
            2.05,
            96.0,
            "TotalCompRsuVestEdgeBoundary_tax_bracket_eff_Probe_070"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_071",
            "cliff_one_year_pct_faultrecovery",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "FinTechLedger_TotalCompRsuVest",
            70,
            2,
            2.2,
            93.1,
            "TotalCompRsuVestFaultRecovery_cliff_one_year_pct_Probe_071"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_072",
            "quarterly_vest_step_shardrebalance",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "EdgeSecurity_TotalCompRsuVest",
            108,
            3,
            1.0,
            88.4,
            "TotalCompRsuVestShardRebalance_quarterly_vest_step_Probe_072"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_073",
            "refresh_equity_est_lockcontention",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "CorePlatform_TotalCompRsuVest",
            150,
            4,
            1.15,
            82.5,
            "TotalCompRsuVestLockContention_refresh_equity_est_Probe_073"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_074",
            "signon_amortize_invariantaudit",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "AutonomousML_TotalCompRsuVest",
            220,
            5,
            1.3,
            73.8,
            "TotalCompRsuVestInvariantAudit_signon_amortize_Probe_074"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_075",
            "tax_bracket_eff_failoverdrill",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "StreamIngest_TotalCompRsuVest",
            50,
            1,
            1.45,
            92.4,
            "TotalCompRsuVestFailoverDrill_tax_bracket_eff_Probe_075"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_076",
            "cliff_one_year_pct_productiontrace",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "FinTechLedger_TotalCompRsuVest",
            68,
            2,
            1.6,
            89.4,
            "TotalCompRsuVestProductionTrace_cliff_one_year_pct_Probe_076"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_077",
            "quarterly_vest_step_baseline",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "EdgeSecurity_TotalCompRsuVest",
            100,
            3,
            1.75,
            94.5,
            "TotalCompRsuVestBaseline_quarterly_vest_step_Probe_077"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_078",
            "refresh_equity_est_streamingload",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "CorePlatform_TotalCompRsuVest",
            138,
            4,
            1.9,
            89.8,
            "TotalCompRsuVestStreamingLoad_refresh_equity_est_Probe_078"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_079",
            "signon_amortize_scaleout",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "AutonomousML_TotalCompRsuVest",
            180,
            5,
            2.05,
            83.9,
            "TotalCompRsuVestScaleOut_signon_amortize_Probe_079"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_080",
            "tax_bracket_eff_latencybudget",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "StreamIngest_TotalCompRsuVest",
            250,
            1,
            2.2,
            75.2,
            "TotalCompRsuVestLatencyBudget_tax_bracket_eff_Probe_080"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_081",
            "cliff_one_year_pct_memoryceiling",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "FinTechLedger_TotalCompRsuVest",
            80,
            2,
            1.0,
            93.8,
            "TotalCompRsuVestMemoryCeiling_cliff_one_year_pct_Probe_081"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_082",
            "quarterly_vest_step_regressioncheck",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "EdgeSecurity_TotalCompRsuVest",
            98,
            3,
            1.15,
            90.8,
            "TotalCompRsuVestRegressionCheck_quarterly_vest_step_Probe_082"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_083",
            "refresh_equity_est_zerodowntime",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "CorePlatform_TotalCompRsuVest",
            130,
            4,
            1.3,
            86.1,
            "TotalCompRsuVestZeroDowntime_refresh_equity_est_Probe_083"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_084",
            "signon_amortize_staffreview",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "AutonomousML_TotalCompRsuVest",
            168,
            5,
            1.45,
            91.2,
            "TotalCompRsuVestStaffReview_signon_amortize_Probe_084"
        ));
        return batch;
    }

    private static List<TotalCompRsuVestScenarioSpec> loadPhaseFiveEntries() {
        List<TotalCompRsuVestScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_085",
            "tax_bracket_eff_regressioncheck",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "HyperScaleDB_TotalCompRsuVest",
            190,
            1,
            1.6,
            78.0,
            "TotalCompRsuVestRegressionCheck_tax_bracket_eff_Probe_085"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_086",
            "cliff_one_year_pct_zerodowntime",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "DevProductivity_TotalCompRsuVest",
            20,
            2,
            1.75,
            96.0,
            "TotalCompRsuVestZeroDowntime_cliff_one_year_pct_Probe_086"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_087",
            "quarterly_vest_step_staffreview",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "RealTimeAds_TotalCompRsuVest",
            38,
            3,
            1.9,
            93.6,
            "TotalCompRsuVestStaffReview_quarterly_vest_step_Probe_087"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_088",
            "refresh_equity_est_edgeboundary",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "DistributedKV_TotalCompRsuVest",
            70,
            4,
            2.05,
            88.9,
            "TotalCompRsuVestEdgeBoundary_refresh_equity_est_Probe_088"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_089",
            "signon_amortize_faultrecovery",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "CloudInfra_TotalCompRsuVest",
            108,
            5,
            2.2,
            84.2,
            "TotalCompRsuVestFaultRecovery_signon_amortize_Probe_089"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_090",
            "tax_bracket_eff_shardrebalance",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "HyperScaleDB_TotalCompRsuVest",
            150,
            1,
            1.0,
            78.3,
            "TotalCompRsuVestShardRebalance_tax_bracket_eff_Probe_090"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_091",
            "cliff_one_year_pct_lockcontention",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "DevProductivity_TotalCompRsuVest",
            220,
            2,
            1.15,
            79.4,
            "TotalCompRsuVestLockContention_cliff_one_year_pct_Probe_091"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_092",
            "quarterly_vest_step_invariantaudit",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "RealTimeAds_TotalCompRsuVest",
            50,
            3,
            1.3,
            96.0,
            "TotalCompRsuVestInvariantAudit_quarterly_vest_step_Probe_092"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_093",
            "refresh_equity_est_failoverdrill",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "DistributedKV_TotalCompRsuVest",
            68,
            4,
            1.45,
            95.0,
            "TotalCompRsuVestFailoverDrill_refresh_equity_est_Probe_093"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_094",
            "signon_amortize_productiontrace",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "CloudInfra_TotalCompRsuVest",
            100,
            5,
            1.6,
            90.3,
            "TotalCompRsuVestProductionTrace_signon_amortize_Probe_094"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_095",
            "tax_bracket_eff_baseline",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "HyperScaleDB_TotalCompRsuVest",
            138,
            1,
            1.75,
            85.6,
            "TotalCompRsuVestBaseline_tax_bracket_eff_Probe_095"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_096",
            "cliff_one_year_pct_streamingload",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "DevProductivity_TotalCompRsuVest",
            180,
            2,
            1.9,
            79.7,
            "TotalCompRsuVestStreamingLoad_cliff_one_year_pct_Probe_096"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_097",
            "quarterly_vest_step_scaleout",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "RealTimeAds_TotalCompRsuVest",
            250,
            3,
            2.05,
            71.0,
            "TotalCompRsuVestScaleOut_quarterly_vest_step_Probe_097"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_098",
            "refresh_equity_est_latencybudget",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "DistributedKV_TotalCompRsuVest",
            80,
            4,
            2.2,
            96.0,
            "TotalCompRsuVestLatencyBudget_refresh_equity_est_Probe_098"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_099",
            "signon_amortize_memoryceiling",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "CloudInfra_TotalCompRsuVest",
            98,
            5,
            1.0,
            96.0,
            "TotalCompRsuVestMemoryCeiling_signon_amortize_Probe_099"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_100",
            "tax_bracket_eff_regressioncheck",
            "O_N_LINEAR_TOTALCOMPRSUVEST",
            "HyperScaleDB_TotalCompRsuVest",
            130,
            1,
            1.15,
            91.7,
            "TotalCompRsuVestRegressionCheck_tax_bracket_eff_Probe_100"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_cliff_one_year_pct_101",
            "cliff_one_year_pct_zerodowntime",
            "O_N_LOG_N_TOTALCOMPRSUVEST",
            "DevProductivity_TotalCompRsuVest",
            168,
            2,
            1.3,
            87.0,
            "TotalCompRsuVestZeroDowntime_cliff_one_year_pct_Probe_101"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_quarterly_vest_step_102",
            "quarterly_vest_step_staffreview",
            "O_N_SQRT_N_TOTALCOMPRSUVEST",
            "RealTimeAds_TotalCompRsuVest",
            125,
            3,
            1.45,
            81.1,
            "TotalCompRsuVestStaffReview_quarterly_vest_step_Probe_102"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_refresh_equity_est_103",
            "refresh_equity_est_edgeboundary",
            "O_N_2_QUAD_TOTALCOMPRSUVEST",
            "DistributedKV_TotalCompRsuVest",
            195,
            4,
            1.6,
            72.4,
            "TotalCompRsuVestEdgeBoundary_refresh_equity_est_Probe_103"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_signon_amortize_104",
            "signon_amortize_faultrecovery",
            "O_1_CONST_TOTALCOMPRSUVEST",
            "CloudInfra_TotalCompRsuVest",
            25,
            5,
            1.75,
            91.0,
            "TotalCompRsuVestFaultRecovery_signon_amortize_Probe_104"
        ));
        batch.add(new TotalCompRsuVestScenarioSpec(
            "total_comp_rsu_vest_tax_bracket_eff_105",
            "tax_bracket_eff_shardrebalance",
            "O_LOG_N_TOTALCOMPRSUVEST",
            "HyperScaleDB_TotalCompRsuVest",
            43,
            1,
            1.9,
            96.0,
            "TotalCompRsuVestShardRebalance_tax_bracket_eff_Probe_105"
        ));
        return batch;
    }

    public double computeTotalCompRsuVestCliffOneYearPctMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TotalCompRsuVest.cliff_one_year_pct");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTotalCompRsuVestQuarterlyVestStepMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TotalCompRsuVest.quarterly_vest_step");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTotalCompRsuVestRefreshEquityEstMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TotalCompRsuVest.refresh_equity_est");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTotalCompRsuVestSignonAmortizeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TotalCompRsuVest.signon_amortize");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTotalCompRsuVestTaxBracketEffMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TotalCompRsuVest.tax_bracket_eff");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
