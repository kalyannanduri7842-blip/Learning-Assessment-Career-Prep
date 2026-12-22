package com.skillforge.curriculum.companytracks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class NegotiationBatnaSimCurriculumModule {

    public record NegotiationBatnaSimScenarioSpec(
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

    public record NegotiationBatnaSimEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<NegotiationBatnaSimScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, NegotiationBatnaSimScenarioSpec> registryIndex = new LinkedHashMap<>();

    public NegotiationBatnaSimCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<NegotiationBatnaSimScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public NegotiationBatnaSimEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<NegotiationBatnaSimScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new NegotiationBatnaSimEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<NegotiationBatnaSimScenarioSpec> loadPhaseOneEntries() {
        List<NegotiationBatnaSimScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_001",
            "competing_offer_ref_edgeboundary",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "CloudInfra_NegotiationBatnaSim",
            33,
            2,
            1.15,
            96.0,
            "NegotiationBatnaSimEdgeBoundary_competing_offer_ref_Probe_001"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_002",
            "band_midpoint_pct_faultrecovery",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "HyperScaleDB_NegotiationBatnaSim",
            65,
            3,
            1.3,
            91.7,
            "NegotiationBatnaSimFaultRecovery_band_midpoint_pct_Probe_002"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_003",
            "signon_lever_cap_shardrebalance",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "DevProductivity_NegotiationBatnaSim",
            103,
            4,
            1.45,
            87.0,
            "NegotiationBatnaSimShardRebalance_signon_lever_cap_Probe_003"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_004",
            "level_down_guard_lockcontention",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "RealTimeAds_NegotiationBatnaSim",
            145,
            5,
            1.6,
            81.1,
            "NegotiationBatnaSimLockContention_level_down_guard_Probe_004"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_005",
            "counter_anchor_invariantaudit",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "DistributedKV_NegotiationBatnaSim",
            215,
            1,
            1.75,
            72.4,
            "NegotiationBatnaSimInvariantAudit_counter_anchor_Probe_005"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_006",
            "competing_offer_ref_failoverdrill",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "CloudInfra_NegotiationBatnaSim",
            45,
            2,
            1.9,
            91.0,
            "NegotiationBatnaSimFailoverDrill_competing_offer_ref_Probe_006"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_007",
            "band_midpoint_pct_productiontrace",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "HyperScaleDB_NegotiationBatnaSim",
            63,
            3,
            2.05,
            96.0,
            "NegotiationBatnaSimProductionTrace_band_midpoint_pct_Probe_007"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_008",
            "signon_lever_cap_baseline",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "DevProductivity_NegotiationBatnaSim",
            95,
            4,
            2.2,
            93.1,
            "NegotiationBatnaSimBaseline_signon_lever_cap_Probe_008"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_009",
            "level_down_guard_streamingload",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "RealTimeAds_NegotiationBatnaSim",
            133,
            5,
            1.0,
            88.4,
            "NegotiationBatnaSimStreamingLoad_level_down_guard_Probe_009"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_010",
            "counter_anchor_scaleout",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "DistributedKV_NegotiationBatnaSim",
            175,
            1,
            1.15,
            82.5,
            "NegotiationBatnaSimScaleOut_counter_anchor_Probe_010"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_011",
            "competing_offer_ref_latencybudget",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "CloudInfra_NegotiationBatnaSim",
            245,
            2,
            1.3,
            73.8,
            "NegotiationBatnaSimLatencyBudget_competing_offer_ref_Probe_011"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_012",
            "band_midpoint_pct_memoryceiling",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "HyperScaleDB_NegotiationBatnaSim",
            75,
            3,
            1.45,
            92.4,
            "NegotiationBatnaSimMemoryCeiling_band_midpoint_pct_Probe_012"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_013",
            "signon_lever_cap_regressioncheck",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "DevProductivity_NegotiationBatnaSim",
            93,
            4,
            1.6,
            89.4,
            "NegotiationBatnaSimRegressionCheck_signon_lever_cap_Probe_013"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_014",
            "level_down_guard_zerodowntime",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "RealTimeAds_NegotiationBatnaSim",
            125,
            5,
            1.75,
            94.5,
            "NegotiationBatnaSimZeroDowntime_level_down_guard_Probe_014"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_015",
            "counter_anchor_staffreview",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "DistributedKV_NegotiationBatnaSim",
            163,
            1,
            1.9,
            89.8,
            "NegotiationBatnaSimStaffReview_counter_anchor_Probe_015"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_016",
            "competing_offer_ref_edgeboundary",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "CloudInfra_NegotiationBatnaSim",
            205,
            2,
            2.05,
            83.9,
            "NegotiationBatnaSimEdgeBoundary_competing_offer_ref_Probe_016"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_017",
            "band_midpoint_pct_faultrecovery",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "HyperScaleDB_NegotiationBatnaSim",
            190,
            3,
            2.2,
            75.2,
            "NegotiationBatnaSimFaultRecovery_band_midpoint_pct_Probe_017"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_018",
            "signon_lever_cap_shardrebalance",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "DevProductivity_NegotiationBatnaSim",
            20,
            4,
            1.0,
            93.8,
            "NegotiationBatnaSimShardRebalance_signon_lever_cap_Probe_018"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_019",
            "level_down_guard_lockcontention",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "RealTimeAds_NegotiationBatnaSim",
            38,
            5,
            1.15,
            90.8,
            "NegotiationBatnaSimLockContention_level_down_guard_Probe_019"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_020",
            "counter_anchor_invariantaudit",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "DistributedKV_NegotiationBatnaSim",
            70,
            1,
            1.3,
            86.1,
            "NegotiationBatnaSimInvariantAudit_counter_anchor_Probe_020"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_021",
            "competing_offer_ref_failoverdrill",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "CloudInfra_NegotiationBatnaSim",
            108,
            2,
            1.45,
            91.2,
            "NegotiationBatnaSimFailoverDrill_competing_offer_ref_Probe_021"
        ));
        return batch;
    }

    private static List<NegotiationBatnaSimScenarioSpec> loadPhaseTwoEntries() {
        List<NegotiationBatnaSimScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_022",
            "band_midpoint_pct_lockcontention",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "FinTechLedger_NegotiationBatnaSim",
            215,
            3,
            1.6,
            78.0,
            "NegotiationBatnaSimLockContention_band_midpoint_pct_Probe_022"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_023",
            "signon_lever_cap_invariantaudit",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "EdgeSecurity_NegotiationBatnaSim",
            45,
            4,
            1.75,
            96.0,
            "NegotiationBatnaSimInvariantAudit_signon_lever_cap_Probe_023"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_024",
            "level_down_guard_failoverdrill",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "CorePlatform_NegotiationBatnaSim",
            63,
            5,
            1.9,
            93.6,
            "NegotiationBatnaSimFailoverDrill_level_down_guard_Probe_024"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_025",
            "counter_anchor_productiontrace",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "AutonomousML_NegotiationBatnaSim",
            95,
            1,
            2.05,
            88.9,
            "NegotiationBatnaSimProductionTrace_counter_anchor_Probe_025"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_026",
            "competing_offer_ref_baseline",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "StreamIngest_NegotiationBatnaSim",
            133,
            2,
            2.2,
            84.2,
            "NegotiationBatnaSimBaseline_competing_offer_ref_Probe_026"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_027",
            "band_midpoint_pct_streamingload",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "FinTechLedger_NegotiationBatnaSim",
            175,
            3,
            1.0,
            78.3,
            "NegotiationBatnaSimStreamingLoad_band_midpoint_pct_Probe_027"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_028",
            "signon_lever_cap_scaleout",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "EdgeSecurity_NegotiationBatnaSim",
            245,
            4,
            1.15,
            79.4,
            "NegotiationBatnaSimScaleOut_signon_lever_cap_Probe_028"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_029",
            "level_down_guard_latencybudget",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "CorePlatform_NegotiationBatnaSim",
            75,
            5,
            1.3,
            96.0,
            "NegotiationBatnaSimLatencyBudget_level_down_guard_Probe_029"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_030",
            "counter_anchor_memoryceiling",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "AutonomousML_NegotiationBatnaSim",
            93,
            1,
            1.45,
            95.0,
            "NegotiationBatnaSimMemoryCeiling_counter_anchor_Probe_030"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_031",
            "competing_offer_ref_regressioncheck",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "StreamIngest_NegotiationBatnaSim",
            125,
            2,
            1.6,
            90.3,
            "NegotiationBatnaSimRegressionCheck_competing_offer_ref_Probe_031"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_032",
            "band_midpoint_pct_zerodowntime",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "FinTechLedger_NegotiationBatnaSim",
            163,
            3,
            1.75,
            85.6,
            "NegotiationBatnaSimZeroDowntime_band_midpoint_pct_Probe_032"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_033",
            "signon_lever_cap_staffreview",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "EdgeSecurity_NegotiationBatnaSim",
            205,
            4,
            1.9,
            79.7,
            "NegotiationBatnaSimStaffReview_signon_lever_cap_Probe_033"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_034",
            "level_down_guard_edgeboundary",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "CorePlatform_NegotiationBatnaSim",
            190,
            5,
            2.05,
            71.0,
            "NegotiationBatnaSimEdgeBoundary_level_down_guard_Probe_034"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_035",
            "counter_anchor_faultrecovery",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "AutonomousML_NegotiationBatnaSim",
            20,
            1,
            2.2,
            96.0,
            "NegotiationBatnaSimFaultRecovery_counter_anchor_Probe_035"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_036",
            "competing_offer_ref_shardrebalance",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "StreamIngest_NegotiationBatnaSim",
            38,
            2,
            1.0,
            96.0,
            "NegotiationBatnaSimShardRebalance_competing_offer_ref_Probe_036"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_037",
            "band_midpoint_pct_lockcontention",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "FinTechLedger_NegotiationBatnaSim",
            70,
            3,
            1.15,
            91.7,
            "NegotiationBatnaSimLockContention_band_midpoint_pct_Probe_037"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_038",
            "signon_lever_cap_invariantaudit",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "EdgeSecurity_NegotiationBatnaSim",
            108,
            4,
            1.3,
            87.0,
            "NegotiationBatnaSimInvariantAudit_signon_lever_cap_Probe_038"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_039",
            "level_down_guard_failoverdrill",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "CorePlatform_NegotiationBatnaSim",
            150,
            5,
            1.45,
            81.1,
            "NegotiationBatnaSimFailoverDrill_level_down_guard_Probe_039"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_040",
            "counter_anchor_productiontrace",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "AutonomousML_NegotiationBatnaSim",
            220,
            1,
            1.6,
            72.4,
            "NegotiationBatnaSimProductionTrace_counter_anchor_Probe_040"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_041",
            "competing_offer_ref_baseline",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "StreamIngest_NegotiationBatnaSim",
            50,
            2,
            1.75,
            91.0,
            "NegotiationBatnaSimBaseline_competing_offer_ref_Probe_041"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_042",
            "band_midpoint_pct_streamingload",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "FinTechLedger_NegotiationBatnaSim",
            68,
            3,
            1.9,
            96.0,
            "NegotiationBatnaSimStreamingLoad_band_midpoint_pct_Probe_042"
        ));
        return batch;
    }

    private static List<NegotiationBatnaSimScenarioSpec> loadPhaseThreeEntries() {
        List<NegotiationBatnaSimScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_043",
            "signon_lever_cap_productiontrace",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "RealTimeAds_NegotiationBatnaSim",
            133,
            4,
            2.05,
            89.8,
            "NegotiationBatnaSimProductionTrace_signon_lever_cap_Probe_043"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_044",
            "level_down_guard_baseline",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "DistributedKV_NegotiationBatnaSim",
            175,
            5,
            2.2,
            83.9,
            "NegotiationBatnaSimBaseline_level_down_guard_Probe_044"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_045",
            "counter_anchor_streamingload",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "CloudInfra_NegotiationBatnaSim",
            245,
            1,
            1.0,
            75.2,
            "NegotiationBatnaSimStreamingLoad_counter_anchor_Probe_045"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_046",
            "competing_offer_ref_scaleout",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "HyperScaleDB_NegotiationBatnaSim",
            75,
            2,
            1.15,
            93.8,
            "NegotiationBatnaSimScaleOut_competing_offer_ref_Probe_046"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_047",
            "band_midpoint_pct_latencybudget",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "DevProductivity_NegotiationBatnaSim",
            93,
            3,
            1.3,
            90.8,
            "NegotiationBatnaSimLatencyBudget_band_midpoint_pct_Probe_047"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_048",
            "signon_lever_cap_memoryceiling",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "RealTimeAds_NegotiationBatnaSim",
            125,
            4,
            1.45,
            86.1,
            "NegotiationBatnaSimMemoryCeiling_signon_lever_cap_Probe_048"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_049",
            "level_down_guard_regressioncheck",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "DistributedKV_NegotiationBatnaSim",
            163,
            5,
            1.6,
            91.2,
            "NegotiationBatnaSimRegressionCheck_level_down_guard_Probe_049"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_050",
            "counter_anchor_zerodowntime",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "CloudInfra_NegotiationBatnaSim",
            205,
            1,
            1.75,
            85.3,
            "NegotiationBatnaSimZeroDowntime_counter_anchor_Probe_050"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_051",
            "competing_offer_ref_staffreview",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "HyperScaleDB_NegotiationBatnaSim",
            190,
            2,
            1.9,
            76.6,
            "NegotiationBatnaSimStaffReview_competing_offer_ref_Probe_051"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_052",
            "band_midpoint_pct_edgeboundary",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "DevProductivity_NegotiationBatnaSim",
            20,
            3,
            2.05,
            95.2,
            "NegotiationBatnaSimEdgeBoundary_band_midpoint_pct_Probe_052"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_053",
            "signon_lever_cap_faultrecovery",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "RealTimeAds_NegotiationBatnaSim",
            38,
            4,
            2.2,
            92.2,
            "NegotiationBatnaSimFaultRecovery_signon_lever_cap_Probe_053"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_054",
            "level_down_guard_shardrebalance",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "DistributedKV_NegotiationBatnaSim",
            70,
            5,
            1.0,
            87.5,
            "NegotiationBatnaSimShardRebalance_level_down_guard_Probe_054"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_055",
            "counter_anchor_lockcontention",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "CloudInfra_NegotiationBatnaSim",
            108,
            1,
            1.15,
            82.8,
            "NegotiationBatnaSimLockContention_counter_anchor_Probe_055"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_056",
            "competing_offer_ref_invariantaudit",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "HyperScaleDB_NegotiationBatnaSim",
            150,
            2,
            1.3,
            86.7,
            "NegotiationBatnaSimInvariantAudit_competing_offer_ref_Probe_056"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_057",
            "band_midpoint_pct_failoverdrill",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "DevProductivity_NegotiationBatnaSim",
            220,
            3,
            1.45,
            78.0,
            "NegotiationBatnaSimFailoverDrill_band_midpoint_pct_Probe_057"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_058",
            "signon_lever_cap_productiontrace",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "RealTimeAds_NegotiationBatnaSim",
            50,
            4,
            1.6,
            96.0,
            "NegotiationBatnaSimProductionTrace_signon_lever_cap_Probe_058"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_059",
            "level_down_guard_baseline",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "DistributedKV_NegotiationBatnaSim",
            68,
            5,
            1.75,
            93.6,
            "NegotiationBatnaSimBaseline_level_down_guard_Probe_059"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_060",
            "counter_anchor_streamingload",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "CloudInfra_NegotiationBatnaSim",
            100,
            1,
            1.9,
            88.9,
            "NegotiationBatnaSimStreamingLoad_counter_anchor_Probe_060"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_061",
            "competing_offer_ref_scaleout",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "HyperScaleDB_NegotiationBatnaSim",
            138,
            2,
            2.05,
            84.2,
            "NegotiationBatnaSimScaleOut_competing_offer_ref_Probe_061"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_062",
            "band_midpoint_pct_latencybudget",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "DevProductivity_NegotiationBatnaSim",
            180,
            3,
            2.2,
            78.3,
            "NegotiationBatnaSimLatencyBudget_band_midpoint_pct_Probe_062"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_063",
            "signon_lever_cap_memoryceiling",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "RealTimeAds_NegotiationBatnaSim",
            250,
            4,
            1.0,
            79.4,
            "NegotiationBatnaSimMemoryCeiling_signon_lever_cap_Probe_063"
        ));
        return batch;
    }

    private static List<NegotiationBatnaSimScenarioSpec> loadPhaseFourEntries() {
        List<NegotiationBatnaSimScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_064",
            "level_down_guard_scaleout",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "AutonomousML_NegotiationBatnaSim",
            93,
            5,
            1.15,
            96.0,
            "NegotiationBatnaSimScaleOut_level_down_guard_Probe_064"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_065",
            "counter_anchor_latencybudget",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "StreamIngest_NegotiationBatnaSim",
            125,
            1,
            1.3,
            91.7,
            "NegotiationBatnaSimLatencyBudget_counter_anchor_Probe_065"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_066",
            "competing_offer_ref_memoryceiling",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "FinTechLedger_NegotiationBatnaSim",
            163,
            2,
            1.45,
            87.0,
            "NegotiationBatnaSimMemoryCeiling_competing_offer_ref_Probe_066"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_067",
            "band_midpoint_pct_regressioncheck",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "EdgeSecurity_NegotiationBatnaSim",
            205,
            3,
            1.6,
            81.1,
            "NegotiationBatnaSimRegressionCheck_band_midpoint_pct_Probe_067"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_068",
            "signon_lever_cap_zerodowntime",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "CorePlatform_NegotiationBatnaSim",
            190,
            4,
            1.75,
            72.4,
            "NegotiationBatnaSimZeroDowntime_signon_lever_cap_Probe_068"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_069",
            "level_down_guard_staffreview",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "AutonomousML_NegotiationBatnaSim",
            20,
            5,
            1.9,
            91.0,
            "NegotiationBatnaSimStaffReview_level_down_guard_Probe_069"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_070",
            "counter_anchor_edgeboundary",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "StreamIngest_NegotiationBatnaSim",
            38,
            1,
            2.05,
            96.0,
            "NegotiationBatnaSimEdgeBoundary_counter_anchor_Probe_070"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_071",
            "competing_offer_ref_faultrecovery",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "FinTechLedger_NegotiationBatnaSim",
            70,
            2,
            2.2,
            93.1,
            "NegotiationBatnaSimFaultRecovery_competing_offer_ref_Probe_071"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_072",
            "band_midpoint_pct_shardrebalance",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "EdgeSecurity_NegotiationBatnaSim",
            108,
            3,
            1.0,
            88.4,
            "NegotiationBatnaSimShardRebalance_band_midpoint_pct_Probe_072"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_073",
            "signon_lever_cap_lockcontention",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "CorePlatform_NegotiationBatnaSim",
            150,
            4,
            1.15,
            82.5,
            "NegotiationBatnaSimLockContention_signon_lever_cap_Probe_073"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_074",
            "level_down_guard_invariantaudit",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "AutonomousML_NegotiationBatnaSim",
            220,
            5,
            1.3,
            73.8,
            "NegotiationBatnaSimInvariantAudit_level_down_guard_Probe_074"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_075",
            "counter_anchor_failoverdrill",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "StreamIngest_NegotiationBatnaSim",
            50,
            1,
            1.45,
            92.4,
            "NegotiationBatnaSimFailoverDrill_counter_anchor_Probe_075"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_076",
            "competing_offer_ref_productiontrace",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "FinTechLedger_NegotiationBatnaSim",
            68,
            2,
            1.6,
            89.4,
            "NegotiationBatnaSimProductionTrace_competing_offer_ref_Probe_076"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_077",
            "band_midpoint_pct_baseline",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "EdgeSecurity_NegotiationBatnaSim",
            100,
            3,
            1.75,
            94.5,
            "NegotiationBatnaSimBaseline_band_midpoint_pct_Probe_077"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_078",
            "signon_lever_cap_streamingload",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "CorePlatform_NegotiationBatnaSim",
            138,
            4,
            1.9,
            89.8,
            "NegotiationBatnaSimStreamingLoad_signon_lever_cap_Probe_078"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_079",
            "level_down_guard_scaleout",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "AutonomousML_NegotiationBatnaSim",
            180,
            5,
            2.05,
            83.9,
            "NegotiationBatnaSimScaleOut_level_down_guard_Probe_079"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_080",
            "counter_anchor_latencybudget",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "StreamIngest_NegotiationBatnaSim",
            250,
            1,
            2.2,
            75.2,
            "NegotiationBatnaSimLatencyBudget_counter_anchor_Probe_080"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_081",
            "competing_offer_ref_memoryceiling",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "FinTechLedger_NegotiationBatnaSim",
            80,
            2,
            1.0,
            93.8,
            "NegotiationBatnaSimMemoryCeiling_competing_offer_ref_Probe_081"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_082",
            "band_midpoint_pct_regressioncheck",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "EdgeSecurity_NegotiationBatnaSim",
            98,
            3,
            1.15,
            90.8,
            "NegotiationBatnaSimRegressionCheck_band_midpoint_pct_Probe_082"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_083",
            "signon_lever_cap_zerodowntime",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "CorePlatform_NegotiationBatnaSim",
            130,
            4,
            1.3,
            86.1,
            "NegotiationBatnaSimZeroDowntime_signon_lever_cap_Probe_083"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_084",
            "level_down_guard_staffreview",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "AutonomousML_NegotiationBatnaSim",
            168,
            5,
            1.45,
            91.2,
            "NegotiationBatnaSimStaffReview_level_down_guard_Probe_084"
        ));
        return batch;
    }

    private static List<NegotiationBatnaSimScenarioSpec> loadPhaseFiveEntries() {
        List<NegotiationBatnaSimScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_085",
            "counter_anchor_regressioncheck",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "HyperScaleDB_NegotiationBatnaSim",
            190,
            1,
            1.6,
            78.0,
            "NegotiationBatnaSimRegressionCheck_counter_anchor_Probe_085"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_086",
            "competing_offer_ref_zerodowntime",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "DevProductivity_NegotiationBatnaSim",
            20,
            2,
            1.75,
            96.0,
            "NegotiationBatnaSimZeroDowntime_competing_offer_ref_Probe_086"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_087",
            "band_midpoint_pct_staffreview",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "RealTimeAds_NegotiationBatnaSim",
            38,
            3,
            1.9,
            93.6,
            "NegotiationBatnaSimStaffReview_band_midpoint_pct_Probe_087"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_088",
            "signon_lever_cap_edgeboundary",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "DistributedKV_NegotiationBatnaSim",
            70,
            4,
            2.05,
            88.9,
            "NegotiationBatnaSimEdgeBoundary_signon_lever_cap_Probe_088"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_089",
            "level_down_guard_faultrecovery",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "CloudInfra_NegotiationBatnaSim",
            108,
            5,
            2.2,
            84.2,
            "NegotiationBatnaSimFaultRecovery_level_down_guard_Probe_089"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_090",
            "counter_anchor_shardrebalance",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "HyperScaleDB_NegotiationBatnaSim",
            150,
            1,
            1.0,
            78.3,
            "NegotiationBatnaSimShardRebalance_counter_anchor_Probe_090"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_091",
            "competing_offer_ref_lockcontention",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "DevProductivity_NegotiationBatnaSim",
            220,
            2,
            1.15,
            79.4,
            "NegotiationBatnaSimLockContention_competing_offer_ref_Probe_091"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_092",
            "band_midpoint_pct_invariantaudit",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "RealTimeAds_NegotiationBatnaSim",
            50,
            3,
            1.3,
            96.0,
            "NegotiationBatnaSimInvariantAudit_band_midpoint_pct_Probe_092"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_093",
            "signon_lever_cap_failoverdrill",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "DistributedKV_NegotiationBatnaSim",
            68,
            4,
            1.45,
            95.0,
            "NegotiationBatnaSimFailoverDrill_signon_lever_cap_Probe_093"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_094",
            "level_down_guard_productiontrace",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "CloudInfra_NegotiationBatnaSim",
            100,
            5,
            1.6,
            90.3,
            "NegotiationBatnaSimProductionTrace_level_down_guard_Probe_094"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_095",
            "counter_anchor_baseline",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "HyperScaleDB_NegotiationBatnaSim",
            138,
            1,
            1.75,
            85.6,
            "NegotiationBatnaSimBaseline_counter_anchor_Probe_095"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_096",
            "competing_offer_ref_streamingload",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "DevProductivity_NegotiationBatnaSim",
            180,
            2,
            1.9,
            79.7,
            "NegotiationBatnaSimStreamingLoad_competing_offer_ref_Probe_096"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_097",
            "band_midpoint_pct_scaleout",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "RealTimeAds_NegotiationBatnaSim",
            250,
            3,
            2.05,
            71.0,
            "NegotiationBatnaSimScaleOut_band_midpoint_pct_Probe_097"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_098",
            "signon_lever_cap_latencybudget",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "DistributedKV_NegotiationBatnaSim",
            80,
            4,
            2.2,
            96.0,
            "NegotiationBatnaSimLatencyBudget_signon_lever_cap_Probe_098"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_099",
            "level_down_guard_memoryceiling",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "CloudInfra_NegotiationBatnaSim",
            98,
            5,
            1.0,
            96.0,
            "NegotiationBatnaSimMemoryCeiling_level_down_guard_Probe_099"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_100",
            "counter_anchor_regressioncheck",
            "O_N_LINEAR_NEGOTIATIONBATNASIM",
            "HyperScaleDB_NegotiationBatnaSim",
            130,
            1,
            1.15,
            91.7,
            "NegotiationBatnaSimRegressionCheck_counter_anchor_Probe_100"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_competing_offer_ref_101",
            "competing_offer_ref_zerodowntime",
            "O_N_LOG_N_NEGOTIATIONBATNASIM",
            "DevProductivity_NegotiationBatnaSim",
            168,
            2,
            1.3,
            87.0,
            "NegotiationBatnaSimZeroDowntime_competing_offer_ref_Probe_101"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_band_midpoint_pct_102",
            "band_midpoint_pct_staffreview",
            "O_N_SQRT_N_NEGOTIATIONBATNASIM",
            "RealTimeAds_NegotiationBatnaSim",
            125,
            3,
            1.45,
            81.1,
            "NegotiationBatnaSimStaffReview_band_midpoint_pct_Probe_102"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_signon_lever_cap_103",
            "signon_lever_cap_edgeboundary",
            "O_N_2_QUAD_NEGOTIATIONBATNASIM",
            "DistributedKV_NegotiationBatnaSim",
            195,
            4,
            1.6,
            72.4,
            "NegotiationBatnaSimEdgeBoundary_signon_lever_cap_Probe_103"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_level_down_guard_104",
            "level_down_guard_faultrecovery",
            "O_1_CONST_NEGOTIATIONBATNASIM",
            "CloudInfra_NegotiationBatnaSim",
            25,
            5,
            1.75,
            91.0,
            "NegotiationBatnaSimFaultRecovery_level_down_guard_Probe_104"
        ));
        batch.add(new NegotiationBatnaSimScenarioSpec(
            "negotiation_batna_sim_counter_anchor_105",
            "counter_anchor_shardrebalance",
            "O_LOG_N_NEGOTIATIONBATNASIM",
            "HyperScaleDB_NegotiationBatnaSim",
            43,
            1,
            1.9,
            96.0,
            "NegotiationBatnaSimShardRebalance_counter_anchor_Probe_105"
        ));
        return batch;
    }

    public double computeNegotiationBatnaSimCompetingOfferRefMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NegotiationBatnaSim.competing_offer_ref");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeNegotiationBatnaSimBandMidpointPctMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NegotiationBatnaSim.band_midpoint_pct");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeNegotiationBatnaSimSignonLeverCapMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NegotiationBatnaSim.signon_lever_cap");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeNegotiationBatnaSimLevelDownGuardMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NegotiationBatnaSim.level_down_guard");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeNegotiationBatnaSimCounterAnchorMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for NegotiationBatnaSim.counter_anchor");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
