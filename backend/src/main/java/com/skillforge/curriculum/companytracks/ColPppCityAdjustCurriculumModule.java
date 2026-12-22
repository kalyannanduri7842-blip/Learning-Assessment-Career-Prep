package com.skillforge.curriculum.companytracks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ColPppCityAdjustCurriculumModule {

    public record ColPppCityAdjustScenarioSpec(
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

    public record ColPppCityAdjustEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<ColPppCityAdjustScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, ColPppCityAdjustScenarioSpec> registryIndex = new LinkedHashMap<>();

    public ColPppCityAdjustCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<ColPppCityAdjustScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public ColPppCityAdjustEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<ColPppCityAdjustScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new ColPppCityAdjustEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<ColPppCityAdjustScenarioSpec> loadPhaseOneEntries() {
        List<ColPppCityAdjustScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_001",
            "housing_index_mult_edgeboundary",
            "O_LOG_N_COLPPPCITYADJUST",
            "CloudInfra_ColPppCityAdjust",
            33,
            2,
            1.15,
            96.0,
            "ColPppCityAdjustEdgeBoundary_housing_index_mult_Probe_001"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_002",
            "state_tax_delta_faultrecovery",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "HyperScaleDB_ColPppCityAdjust",
            65,
            3,
            1.3,
            91.7,
            "ColPppCityAdjustFaultRecovery_state_tax_delta_Probe_002"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_003",
            "remote_band_tier_shardrebalance",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "DevProductivity_ColPppCityAdjust",
            103,
            4,
            1.45,
            87.0,
            "ColPppCityAdjustShardRebalance_remote_band_tier_Probe_003"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_004",
            "relocation_lump_lockcontention",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "RealTimeAds_ColPppCityAdjust",
            145,
            5,
            1.6,
            81.1,
            "ColPppCityAdjustLockContention_relocation_lump_Probe_004"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_005",
            "commute_time_val_invariantaudit",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "DistributedKV_ColPppCityAdjust",
            215,
            1,
            1.75,
            72.4,
            "ColPppCityAdjustInvariantAudit_commute_time_val_Probe_005"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_006",
            "housing_index_mult_failoverdrill",
            "O_1_CONST_COLPPPCITYADJUST",
            "CloudInfra_ColPppCityAdjust",
            45,
            2,
            1.9,
            91.0,
            "ColPppCityAdjustFailoverDrill_housing_index_mult_Probe_006"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_007",
            "state_tax_delta_productiontrace",
            "O_LOG_N_COLPPPCITYADJUST",
            "HyperScaleDB_ColPppCityAdjust",
            63,
            3,
            2.05,
            96.0,
            "ColPppCityAdjustProductionTrace_state_tax_delta_Probe_007"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_008",
            "remote_band_tier_baseline",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "DevProductivity_ColPppCityAdjust",
            95,
            4,
            2.2,
            93.1,
            "ColPppCityAdjustBaseline_remote_band_tier_Probe_008"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_009",
            "relocation_lump_streamingload",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "RealTimeAds_ColPppCityAdjust",
            133,
            5,
            1.0,
            88.4,
            "ColPppCityAdjustStreamingLoad_relocation_lump_Probe_009"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_010",
            "commute_time_val_scaleout",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "DistributedKV_ColPppCityAdjust",
            175,
            1,
            1.15,
            82.5,
            "ColPppCityAdjustScaleOut_commute_time_val_Probe_010"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_011",
            "housing_index_mult_latencybudget",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "CloudInfra_ColPppCityAdjust",
            245,
            2,
            1.3,
            73.8,
            "ColPppCityAdjustLatencyBudget_housing_index_mult_Probe_011"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_012",
            "state_tax_delta_memoryceiling",
            "O_1_CONST_COLPPPCITYADJUST",
            "HyperScaleDB_ColPppCityAdjust",
            75,
            3,
            1.45,
            92.4,
            "ColPppCityAdjustMemoryCeiling_state_tax_delta_Probe_012"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_013",
            "remote_band_tier_regressioncheck",
            "O_LOG_N_COLPPPCITYADJUST",
            "DevProductivity_ColPppCityAdjust",
            93,
            4,
            1.6,
            89.4,
            "ColPppCityAdjustRegressionCheck_remote_band_tier_Probe_013"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_014",
            "relocation_lump_zerodowntime",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "RealTimeAds_ColPppCityAdjust",
            125,
            5,
            1.75,
            94.5,
            "ColPppCityAdjustZeroDowntime_relocation_lump_Probe_014"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_015",
            "commute_time_val_staffreview",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "DistributedKV_ColPppCityAdjust",
            163,
            1,
            1.9,
            89.8,
            "ColPppCityAdjustStaffReview_commute_time_val_Probe_015"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_016",
            "housing_index_mult_edgeboundary",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "CloudInfra_ColPppCityAdjust",
            205,
            2,
            2.05,
            83.9,
            "ColPppCityAdjustEdgeBoundary_housing_index_mult_Probe_016"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_017",
            "state_tax_delta_faultrecovery",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "HyperScaleDB_ColPppCityAdjust",
            190,
            3,
            2.2,
            75.2,
            "ColPppCityAdjustFaultRecovery_state_tax_delta_Probe_017"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_018",
            "remote_band_tier_shardrebalance",
            "O_1_CONST_COLPPPCITYADJUST",
            "DevProductivity_ColPppCityAdjust",
            20,
            4,
            1.0,
            93.8,
            "ColPppCityAdjustShardRebalance_remote_band_tier_Probe_018"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_019",
            "relocation_lump_lockcontention",
            "O_LOG_N_COLPPPCITYADJUST",
            "RealTimeAds_ColPppCityAdjust",
            38,
            5,
            1.15,
            90.8,
            "ColPppCityAdjustLockContention_relocation_lump_Probe_019"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_020",
            "commute_time_val_invariantaudit",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "DistributedKV_ColPppCityAdjust",
            70,
            1,
            1.3,
            86.1,
            "ColPppCityAdjustInvariantAudit_commute_time_val_Probe_020"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_021",
            "housing_index_mult_failoverdrill",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "CloudInfra_ColPppCityAdjust",
            108,
            2,
            1.45,
            91.2,
            "ColPppCityAdjustFailoverDrill_housing_index_mult_Probe_021"
        ));
        return batch;
    }

    private static List<ColPppCityAdjustScenarioSpec> loadPhaseTwoEntries() {
        List<ColPppCityAdjustScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_022",
            "state_tax_delta_lockcontention",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "FinTechLedger_ColPppCityAdjust",
            215,
            3,
            1.6,
            78.0,
            "ColPppCityAdjustLockContention_state_tax_delta_Probe_022"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_023",
            "remote_band_tier_invariantaudit",
            "O_1_CONST_COLPPPCITYADJUST",
            "EdgeSecurity_ColPppCityAdjust",
            45,
            4,
            1.75,
            96.0,
            "ColPppCityAdjustInvariantAudit_remote_band_tier_Probe_023"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_024",
            "relocation_lump_failoverdrill",
            "O_LOG_N_COLPPPCITYADJUST",
            "CorePlatform_ColPppCityAdjust",
            63,
            5,
            1.9,
            93.6,
            "ColPppCityAdjustFailoverDrill_relocation_lump_Probe_024"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_025",
            "commute_time_val_productiontrace",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "AutonomousML_ColPppCityAdjust",
            95,
            1,
            2.05,
            88.9,
            "ColPppCityAdjustProductionTrace_commute_time_val_Probe_025"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_026",
            "housing_index_mult_baseline",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "StreamIngest_ColPppCityAdjust",
            133,
            2,
            2.2,
            84.2,
            "ColPppCityAdjustBaseline_housing_index_mult_Probe_026"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_027",
            "state_tax_delta_streamingload",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "FinTechLedger_ColPppCityAdjust",
            175,
            3,
            1.0,
            78.3,
            "ColPppCityAdjustStreamingLoad_state_tax_delta_Probe_027"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_028",
            "remote_band_tier_scaleout",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "EdgeSecurity_ColPppCityAdjust",
            245,
            4,
            1.15,
            79.4,
            "ColPppCityAdjustScaleOut_remote_band_tier_Probe_028"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_029",
            "relocation_lump_latencybudget",
            "O_1_CONST_COLPPPCITYADJUST",
            "CorePlatform_ColPppCityAdjust",
            75,
            5,
            1.3,
            96.0,
            "ColPppCityAdjustLatencyBudget_relocation_lump_Probe_029"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_030",
            "commute_time_val_memoryceiling",
            "O_LOG_N_COLPPPCITYADJUST",
            "AutonomousML_ColPppCityAdjust",
            93,
            1,
            1.45,
            95.0,
            "ColPppCityAdjustMemoryCeiling_commute_time_val_Probe_030"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_031",
            "housing_index_mult_regressioncheck",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "StreamIngest_ColPppCityAdjust",
            125,
            2,
            1.6,
            90.3,
            "ColPppCityAdjustRegressionCheck_housing_index_mult_Probe_031"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_032",
            "state_tax_delta_zerodowntime",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "FinTechLedger_ColPppCityAdjust",
            163,
            3,
            1.75,
            85.6,
            "ColPppCityAdjustZeroDowntime_state_tax_delta_Probe_032"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_033",
            "remote_band_tier_staffreview",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "EdgeSecurity_ColPppCityAdjust",
            205,
            4,
            1.9,
            79.7,
            "ColPppCityAdjustStaffReview_remote_band_tier_Probe_033"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_034",
            "relocation_lump_edgeboundary",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "CorePlatform_ColPppCityAdjust",
            190,
            5,
            2.05,
            71.0,
            "ColPppCityAdjustEdgeBoundary_relocation_lump_Probe_034"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_035",
            "commute_time_val_faultrecovery",
            "O_1_CONST_COLPPPCITYADJUST",
            "AutonomousML_ColPppCityAdjust",
            20,
            1,
            2.2,
            96.0,
            "ColPppCityAdjustFaultRecovery_commute_time_val_Probe_035"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_036",
            "housing_index_mult_shardrebalance",
            "O_LOG_N_COLPPPCITYADJUST",
            "StreamIngest_ColPppCityAdjust",
            38,
            2,
            1.0,
            96.0,
            "ColPppCityAdjustShardRebalance_housing_index_mult_Probe_036"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_037",
            "state_tax_delta_lockcontention",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "FinTechLedger_ColPppCityAdjust",
            70,
            3,
            1.15,
            91.7,
            "ColPppCityAdjustLockContention_state_tax_delta_Probe_037"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_038",
            "remote_band_tier_invariantaudit",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "EdgeSecurity_ColPppCityAdjust",
            108,
            4,
            1.3,
            87.0,
            "ColPppCityAdjustInvariantAudit_remote_band_tier_Probe_038"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_039",
            "relocation_lump_failoverdrill",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "CorePlatform_ColPppCityAdjust",
            150,
            5,
            1.45,
            81.1,
            "ColPppCityAdjustFailoverDrill_relocation_lump_Probe_039"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_040",
            "commute_time_val_productiontrace",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "AutonomousML_ColPppCityAdjust",
            220,
            1,
            1.6,
            72.4,
            "ColPppCityAdjustProductionTrace_commute_time_val_Probe_040"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_041",
            "housing_index_mult_baseline",
            "O_1_CONST_COLPPPCITYADJUST",
            "StreamIngest_ColPppCityAdjust",
            50,
            2,
            1.75,
            91.0,
            "ColPppCityAdjustBaseline_housing_index_mult_Probe_041"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_042",
            "state_tax_delta_streamingload",
            "O_LOG_N_COLPPPCITYADJUST",
            "FinTechLedger_ColPppCityAdjust",
            68,
            3,
            1.9,
            96.0,
            "ColPppCityAdjustStreamingLoad_state_tax_delta_Probe_042"
        ));
        return batch;
    }

    private static List<ColPppCityAdjustScenarioSpec> loadPhaseThreeEntries() {
        List<ColPppCityAdjustScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_043",
            "remote_band_tier_productiontrace",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "RealTimeAds_ColPppCityAdjust",
            133,
            4,
            2.05,
            89.8,
            "ColPppCityAdjustProductionTrace_remote_band_tier_Probe_043"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_044",
            "relocation_lump_baseline",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "DistributedKV_ColPppCityAdjust",
            175,
            5,
            2.2,
            83.9,
            "ColPppCityAdjustBaseline_relocation_lump_Probe_044"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_045",
            "commute_time_val_streamingload",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "CloudInfra_ColPppCityAdjust",
            245,
            1,
            1.0,
            75.2,
            "ColPppCityAdjustStreamingLoad_commute_time_val_Probe_045"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_046",
            "housing_index_mult_scaleout",
            "O_1_CONST_COLPPPCITYADJUST",
            "HyperScaleDB_ColPppCityAdjust",
            75,
            2,
            1.15,
            93.8,
            "ColPppCityAdjustScaleOut_housing_index_mult_Probe_046"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_047",
            "state_tax_delta_latencybudget",
            "O_LOG_N_COLPPPCITYADJUST",
            "DevProductivity_ColPppCityAdjust",
            93,
            3,
            1.3,
            90.8,
            "ColPppCityAdjustLatencyBudget_state_tax_delta_Probe_047"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_048",
            "remote_band_tier_memoryceiling",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "RealTimeAds_ColPppCityAdjust",
            125,
            4,
            1.45,
            86.1,
            "ColPppCityAdjustMemoryCeiling_remote_band_tier_Probe_048"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_049",
            "relocation_lump_regressioncheck",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "DistributedKV_ColPppCityAdjust",
            163,
            5,
            1.6,
            91.2,
            "ColPppCityAdjustRegressionCheck_relocation_lump_Probe_049"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_050",
            "commute_time_val_zerodowntime",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "CloudInfra_ColPppCityAdjust",
            205,
            1,
            1.75,
            85.3,
            "ColPppCityAdjustZeroDowntime_commute_time_val_Probe_050"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_051",
            "housing_index_mult_staffreview",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "HyperScaleDB_ColPppCityAdjust",
            190,
            2,
            1.9,
            76.6,
            "ColPppCityAdjustStaffReview_housing_index_mult_Probe_051"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_052",
            "state_tax_delta_edgeboundary",
            "O_1_CONST_COLPPPCITYADJUST",
            "DevProductivity_ColPppCityAdjust",
            20,
            3,
            2.05,
            95.2,
            "ColPppCityAdjustEdgeBoundary_state_tax_delta_Probe_052"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_053",
            "remote_band_tier_faultrecovery",
            "O_LOG_N_COLPPPCITYADJUST",
            "RealTimeAds_ColPppCityAdjust",
            38,
            4,
            2.2,
            92.2,
            "ColPppCityAdjustFaultRecovery_remote_band_tier_Probe_053"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_054",
            "relocation_lump_shardrebalance",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "DistributedKV_ColPppCityAdjust",
            70,
            5,
            1.0,
            87.5,
            "ColPppCityAdjustShardRebalance_relocation_lump_Probe_054"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_055",
            "commute_time_val_lockcontention",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "CloudInfra_ColPppCityAdjust",
            108,
            1,
            1.15,
            82.8,
            "ColPppCityAdjustLockContention_commute_time_val_Probe_055"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_056",
            "housing_index_mult_invariantaudit",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "HyperScaleDB_ColPppCityAdjust",
            150,
            2,
            1.3,
            86.7,
            "ColPppCityAdjustInvariantAudit_housing_index_mult_Probe_056"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_057",
            "state_tax_delta_failoverdrill",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "DevProductivity_ColPppCityAdjust",
            220,
            3,
            1.45,
            78.0,
            "ColPppCityAdjustFailoverDrill_state_tax_delta_Probe_057"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_058",
            "remote_band_tier_productiontrace",
            "O_1_CONST_COLPPPCITYADJUST",
            "RealTimeAds_ColPppCityAdjust",
            50,
            4,
            1.6,
            96.0,
            "ColPppCityAdjustProductionTrace_remote_band_tier_Probe_058"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_059",
            "relocation_lump_baseline",
            "O_LOG_N_COLPPPCITYADJUST",
            "DistributedKV_ColPppCityAdjust",
            68,
            5,
            1.75,
            93.6,
            "ColPppCityAdjustBaseline_relocation_lump_Probe_059"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_060",
            "commute_time_val_streamingload",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "CloudInfra_ColPppCityAdjust",
            100,
            1,
            1.9,
            88.9,
            "ColPppCityAdjustStreamingLoad_commute_time_val_Probe_060"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_061",
            "housing_index_mult_scaleout",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "HyperScaleDB_ColPppCityAdjust",
            138,
            2,
            2.05,
            84.2,
            "ColPppCityAdjustScaleOut_housing_index_mult_Probe_061"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_062",
            "state_tax_delta_latencybudget",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "DevProductivity_ColPppCityAdjust",
            180,
            3,
            2.2,
            78.3,
            "ColPppCityAdjustLatencyBudget_state_tax_delta_Probe_062"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_063",
            "remote_band_tier_memoryceiling",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "RealTimeAds_ColPppCityAdjust",
            250,
            4,
            1.0,
            79.4,
            "ColPppCityAdjustMemoryCeiling_remote_band_tier_Probe_063"
        ));
        return batch;
    }

    private static List<ColPppCityAdjustScenarioSpec> loadPhaseFourEntries() {
        List<ColPppCityAdjustScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_064",
            "relocation_lump_scaleout",
            "O_LOG_N_COLPPPCITYADJUST",
            "AutonomousML_ColPppCityAdjust",
            93,
            5,
            1.15,
            96.0,
            "ColPppCityAdjustScaleOut_relocation_lump_Probe_064"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_065",
            "commute_time_val_latencybudget",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "StreamIngest_ColPppCityAdjust",
            125,
            1,
            1.3,
            91.7,
            "ColPppCityAdjustLatencyBudget_commute_time_val_Probe_065"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_066",
            "housing_index_mult_memoryceiling",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "FinTechLedger_ColPppCityAdjust",
            163,
            2,
            1.45,
            87.0,
            "ColPppCityAdjustMemoryCeiling_housing_index_mult_Probe_066"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_067",
            "state_tax_delta_regressioncheck",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "EdgeSecurity_ColPppCityAdjust",
            205,
            3,
            1.6,
            81.1,
            "ColPppCityAdjustRegressionCheck_state_tax_delta_Probe_067"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_068",
            "remote_band_tier_zerodowntime",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "CorePlatform_ColPppCityAdjust",
            190,
            4,
            1.75,
            72.4,
            "ColPppCityAdjustZeroDowntime_remote_band_tier_Probe_068"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_069",
            "relocation_lump_staffreview",
            "O_1_CONST_COLPPPCITYADJUST",
            "AutonomousML_ColPppCityAdjust",
            20,
            5,
            1.9,
            91.0,
            "ColPppCityAdjustStaffReview_relocation_lump_Probe_069"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_070",
            "commute_time_val_edgeboundary",
            "O_LOG_N_COLPPPCITYADJUST",
            "StreamIngest_ColPppCityAdjust",
            38,
            1,
            2.05,
            96.0,
            "ColPppCityAdjustEdgeBoundary_commute_time_val_Probe_070"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_071",
            "housing_index_mult_faultrecovery",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "FinTechLedger_ColPppCityAdjust",
            70,
            2,
            2.2,
            93.1,
            "ColPppCityAdjustFaultRecovery_housing_index_mult_Probe_071"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_072",
            "state_tax_delta_shardrebalance",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "EdgeSecurity_ColPppCityAdjust",
            108,
            3,
            1.0,
            88.4,
            "ColPppCityAdjustShardRebalance_state_tax_delta_Probe_072"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_073",
            "remote_band_tier_lockcontention",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "CorePlatform_ColPppCityAdjust",
            150,
            4,
            1.15,
            82.5,
            "ColPppCityAdjustLockContention_remote_band_tier_Probe_073"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_074",
            "relocation_lump_invariantaudit",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "AutonomousML_ColPppCityAdjust",
            220,
            5,
            1.3,
            73.8,
            "ColPppCityAdjustInvariantAudit_relocation_lump_Probe_074"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_075",
            "commute_time_val_failoverdrill",
            "O_1_CONST_COLPPPCITYADJUST",
            "StreamIngest_ColPppCityAdjust",
            50,
            1,
            1.45,
            92.4,
            "ColPppCityAdjustFailoverDrill_commute_time_val_Probe_075"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_076",
            "housing_index_mult_productiontrace",
            "O_LOG_N_COLPPPCITYADJUST",
            "FinTechLedger_ColPppCityAdjust",
            68,
            2,
            1.6,
            89.4,
            "ColPppCityAdjustProductionTrace_housing_index_mult_Probe_076"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_077",
            "state_tax_delta_baseline",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "EdgeSecurity_ColPppCityAdjust",
            100,
            3,
            1.75,
            94.5,
            "ColPppCityAdjustBaseline_state_tax_delta_Probe_077"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_078",
            "remote_band_tier_streamingload",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "CorePlatform_ColPppCityAdjust",
            138,
            4,
            1.9,
            89.8,
            "ColPppCityAdjustStreamingLoad_remote_band_tier_Probe_078"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_079",
            "relocation_lump_scaleout",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "AutonomousML_ColPppCityAdjust",
            180,
            5,
            2.05,
            83.9,
            "ColPppCityAdjustScaleOut_relocation_lump_Probe_079"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_080",
            "commute_time_val_latencybudget",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "StreamIngest_ColPppCityAdjust",
            250,
            1,
            2.2,
            75.2,
            "ColPppCityAdjustLatencyBudget_commute_time_val_Probe_080"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_081",
            "housing_index_mult_memoryceiling",
            "O_1_CONST_COLPPPCITYADJUST",
            "FinTechLedger_ColPppCityAdjust",
            80,
            2,
            1.0,
            93.8,
            "ColPppCityAdjustMemoryCeiling_housing_index_mult_Probe_081"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_082",
            "state_tax_delta_regressioncheck",
            "O_LOG_N_COLPPPCITYADJUST",
            "EdgeSecurity_ColPppCityAdjust",
            98,
            3,
            1.15,
            90.8,
            "ColPppCityAdjustRegressionCheck_state_tax_delta_Probe_082"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_083",
            "remote_band_tier_zerodowntime",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "CorePlatform_ColPppCityAdjust",
            130,
            4,
            1.3,
            86.1,
            "ColPppCityAdjustZeroDowntime_remote_band_tier_Probe_083"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_084",
            "relocation_lump_staffreview",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "AutonomousML_ColPppCityAdjust",
            168,
            5,
            1.45,
            91.2,
            "ColPppCityAdjustStaffReview_relocation_lump_Probe_084"
        ));
        return batch;
    }

    private static List<ColPppCityAdjustScenarioSpec> loadPhaseFiveEntries() {
        List<ColPppCityAdjustScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_085",
            "commute_time_val_regressioncheck",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "HyperScaleDB_ColPppCityAdjust",
            190,
            1,
            1.6,
            78.0,
            "ColPppCityAdjustRegressionCheck_commute_time_val_Probe_085"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_086",
            "housing_index_mult_zerodowntime",
            "O_1_CONST_COLPPPCITYADJUST",
            "DevProductivity_ColPppCityAdjust",
            20,
            2,
            1.75,
            96.0,
            "ColPppCityAdjustZeroDowntime_housing_index_mult_Probe_086"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_087",
            "state_tax_delta_staffreview",
            "O_LOG_N_COLPPPCITYADJUST",
            "RealTimeAds_ColPppCityAdjust",
            38,
            3,
            1.9,
            93.6,
            "ColPppCityAdjustStaffReview_state_tax_delta_Probe_087"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_088",
            "remote_band_tier_edgeboundary",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "DistributedKV_ColPppCityAdjust",
            70,
            4,
            2.05,
            88.9,
            "ColPppCityAdjustEdgeBoundary_remote_band_tier_Probe_088"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_089",
            "relocation_lump_faultrecovery",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "CloudInfra_ColPppCityAdjust",
            108,
            5,
            2.2,
            84.2,
            "ColPppCityAdjustFaultRecovery_relocation_lump_Probe_089"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_090",
            "commute_time_val_shardrebalance",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "HyperScaleDB_ColPppCityAdjust",
            150,
            1,
            1.0,
            78.3,
            "ColPppCityAdjustShardRebalance_commute_time_val_Probe_090"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_091",
            "housing_index_mult_lockcontention",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "DevProductivity_ColPppCityAdjust",
            220,
            2,
            1.15,
            79.4,
            "ColPppCityAdjustLockContention_housing_index_mult_Probe_091"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_092",
            "state_tax_delta_invariantaudit",
            "O_1_CONST_COLPPPCITYADJUST",
            "RealTimeAds_ColPppCityAdjust",
            50,
            3,
            1.3,
            96.0,
            "ColPppCityAdjustInvariantAudit_state_tax_delta_Probe_092"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_093",
            "remote_band_tier_failoverdrill",
            "O_LOG_N_COLPPPCITYADJUST",
            "DistributedKV_ColPppCityAdjust",
            68,
            4,
            1.45,
            95.0,
            "ColPppCityAdjustFailoverDrill_remote_band_tier_Probe_093"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_094",
            "relocation_lump_productiontrace",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "CloudInfra_ColPppCityAdjust",
            100,
            5,
            1.6,
            90.3,
            "ColPppCityAdjustProductionTrace_relocation_lump_Probe_094"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_095",
            "commute_time_val_baseline",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "HyperScaleDB_ColPppCityAdjust",
            138,
            1,
            1.75,
            85.6,
            "ColPppCityAdjustBaseline_commute_time_val_Probe_095"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_096",
            "housing_index_mult_streamingload",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "DevProductivity_ColPppCityAdjust",
            180,
            2,
            1.9,
            79.7,
            "ColPppCityAdjustStreamingLoad_housing_index_mult_Probe_096"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_097",
            "state_tax_delta_scaleout",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "RealTimeAds_ColPppCityAdjust",
            250,
            3,
            2.05,
            71.0,
            "ColPppCityAdjustScaleOut_state_tax_delta_Probe_097"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_098",
            "remote_band_tier_latencybudget",
            "O_1_CONST_COLPPPCITYADJUST",
            "DistributedKV_ColPppCityAdjust",
            80,
            4,
            2.2,
            96.0,
            "ColPppCityAdjustLatencyBudget_remote_band_tier_Probe_098"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_099",
            "relocation_lump_memoryceiling",
            "O_LOG_N_COLPPPCITYADJUST",
            "CloudInfra_ColPppCityAdjust",
            98,
            5,
            1.0,
            96.0,
            "ColPppCityAdjustMemoryCeiling_relocation_lump_Probe_099"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_100",
            "commute_time_val_regressioncheck",
            "O_N_LINEAR_COLPPPCITYADJUST",
            "HyperScaleDB_ColPppCityAdjust",
            130,
            1,
            1.15,
            91.7,
            "ColPppCityAdjustRegressionCheck_commute_time_val_Probe_100"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_housing_index_mult_101",
            "housing_index_mult_zerodowntime",
            "O_N_LOG_N_COLPPPCITYADJUST",
            "DevProductivity_ColPppCityAdjust",
            168,
            2,
            1.3,
            87.0,
            "ColPppCityAdjustZeroDowntime_housing_index_mult_Probe_101"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_state_tax_delta_102",
            "state_tax_delta_staffreview",
            "O_N_SQRT_N_COLPPPCITYADJUST",
            "RealTimeAds_ColPppCityAdjust",
            125,
            3,
            1.45,
            81.1,
            "ColPppCityAdjustStaffReview_state_tax_delta_Probe_102"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_remote_band_tier_103",
            "remote_band_tier_edgeboundary",
            "O_N_2_QUAD_COLPPPCITYADJUST",
            "DistributedKV_ColPppCityAdjust",
            195,
            4,
            1.6,
            72.4,
            "ColPppCityAdjustEdgeBoundary_remote_band_tier_Probe_103"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_relocation_lump_104",
            "relocation_lump_faultrecovery",
            "O_1_CONST_COLPPPCITYADJUST",
            "CloudInfra_ColPppCityAdjust",
            25,
            5,
            1.75,
            91.0,
            "ColPppCityAdjustFaultRecovery_relocation_lump_Probe_104"
        ));
        batch.add(new ColPppCityAdjustScenarioSpec(
            "col_ppp_city_adjust_commute_time_val_105",
            "commute_time_val_shardrebalance",
            "O_LOG_N_COLPPPCITYADJUST",
            "HyperScaleDB_ColPppCityAdjust",
            43,
            1,
            1.9,
            96.0,
            "ColPppCityAdjustShardRebalance_commute_time_val_Probe_105"
        ));
        return batch;
    }

    public double computeColPppCityAdjustHousingIndexMultMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ColPppCityAdjust.housing_index_mult");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeColPppCityAdjustStateTaxDeltaMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ColPppCityAdjust.state_tax_delta");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeColPppCityAdjustRemoteBandTierMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ColPppCityAdjust.remote_band_tier");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeColPppCityAdjustRelocationLumpMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ColPppCityAdjust.relocation_lump");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeColPppCityAdjustCommuteTimeValMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ColPppCityAdjust.commute_time_val");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
