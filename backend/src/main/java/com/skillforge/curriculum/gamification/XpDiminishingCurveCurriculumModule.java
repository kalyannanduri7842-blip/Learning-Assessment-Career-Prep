package com.skillforge.curriculum.gamification;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class XpDiminishingCurveCurriculumModule {

    public record XpDiminishingCurveScenarioSpec(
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

    public record XpDiminishingCurveEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<XpDiminishingCurveScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, XpDiminishingCurveScenarioSpec> registryIndex = new LinkedHashMap<>();

    public XpDiminishingCurveCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<XpDiminishingCurveScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public XpDiminishingCurveEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<XpDiminishingCurveScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new XpDiminishingCurveEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<XpDiminishingCurveScenarioSpec> loadPhaseOneEntries() {
        List<XpDiminishingCurveScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_001",
            "first_solve_bonus_edgeboundary",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "CloudInfra_XpDiminishingCurve",
            33,
            2,
            1.15,
            96.0,
            "XpDiminishingCurveEdgeBoundary_first_solve_bonus_Probe_001"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_002",
            "repeat_farm_decay_faultrecovery",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "HyperScaleDB_XpDiminishingCurve",
            65,
            3,
            1.3,
            91.7,
            "XpDiminishingCurveFaultRecovery_repeat_farm_decay_Probe_002"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_003",
            "peer_review_xp_shardrebalance",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "DevProductivity_XpDiminishingCurve",
            103,
            4,
            1.45,
            87.0,
            "XpDiminishingCurveShardRebalance_peer_review_xp_Probe_003"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_004",
            "daily_quest_combo_lockcontention",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "RealTimeAds_XpDiminishingCurve",
            145,
            5,
            1.6,
            81.1,
            "XpDiminishingCurveLockContention_daily_quest_combo_Probe_004"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_005",
            "guild_multiplier_invariantaudit",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "DistributedKV_XpDiminishingCurve",
            215,
            1,
            1.75,
            72.4,
            "XpDiminishingCurveInvariantAudit_guild_multiplier_Probe_005"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_006",
            "first_solve_bonus_failoverdrill",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "CloudInfra_XpDiminishingCurve",
            45,
            2,
            1.9,
            91.0,
            "XpDiminishingCurveFailoverDrill_first_solve_bonus_Probe_006"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_007",
            "repeat_farm_decay_productiontrace",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "HyperScaleDB_XpDiminishingCurve",
            63,
            3,
            2.05,
            96.0,
            "XpDiminishingCurveProductionTrace_repeat_farm_decay_Probe_007"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_008",
            "peer_review_xp_baseline",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "DevProductivity_XpDiminishingCurve",
            95,
            4,
            2.2,
            93.1,
            "XpDiminishingCurveBaseline_peer_review_xp_Probe_008"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_009",
            "daily_quest_combo_streamingload",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "RealTimeAds_XpDiminishingCurve",
            133,
            5,
            1.0,
            88.4,
            "XpDiminishingCurveStreamingLoad_daily_quest_combo_Probe_009"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_010",
            "guild_multiplier_scaleout",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "DistributedKV_XpDiminishingCurve",
            175,
            1,
            1.15,
            82.5,
            "XpDiminishingCurveScaleOut_guild_multiplier_Probe_010"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_011",
            "first_solve_bonus_latencybudget",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "CloudInfra_XpDiminishingCurve",
            245,
            2,
            1.3,
            73.8,
            "XpDiminishingCurveLatencyBudget_first_solve_bonus_Probe_011"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_012",
            "repeat_farm_decay_memoryceiling",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "HyperScaleDB_XpDiminishingCurve",
            75,
            3,
            1.45,
            92.4,
            "XpDiminishingCurveMemoryCeiling_repeat_farm_decay_Probe_012"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_013",
            "peer_review_xp_regressioncheck",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "DevProductivity_XpDiminishingCurve",
            93,
            4,
            1.6,
            89.4,
            "XpDiminishingCurveRegressionCheck_peer_review_xp_Probe_013"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_014",
            "daily_quest_combo_zerodowntime",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "RealTimeAds_XpDiminishingCurve",
            125,
            5,
            1.75,
            94.5,
            "XpDiminishingCurveZeroDowntime_daily_quest_combo_Probe_014"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_015",
            "guild_multiplier_staffreview",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "DistributedKV_XpDiminishingCurve",
            163,
            1,
            1.9,
            89.8,
            "XpDiminishingCurveStaffReview_guild_multiplier_Probe_015"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_016",
            "first_solve_bonus_edgeboundary",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "CloudInfra_XpDiminishingCurve",
            205,
            2,
            2.05,
            83.9,
            "XpDiminishingCurveEdgeBoundary_first_solve_bonus_Probe_016"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_017",
            "repeat_farm_decay_faultrecovery",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "HyperScaleDB_XpDiminishingCurve",
            190,
            3,
            2.2,
            75.2,
            "XpDiminishingCurveFaultRecovery_repeat_farm_decay_Probe_017"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_018",
            "peer_review_xp_shardrebalance",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "DevProductivity_XpDiminishingCurve",
            20,
            4,
            1.0,
            93.8,
            "XpDiminishingCurveShardRebalance_peer_review_xp_Probe_018"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_019",
            "daily_quest_combo_lockcontention",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "RealTimeAds_XpDiminishingCurve",
            38,
            5,
            1.15,
            90.8,
            "XpDiminishingCurveLockContention_daily_quest_combo_Probe_019"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_020",
            "guild_multiplier_invariantaudit",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "DistributedKV_XpDiminishingCurve",
            70,
            1,
            1.3,
            86.1,
            "XpDiminishingCurveInvariantAudit_guild_multiplier_Probe_020"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_021",
            "first_solve_bonus_failoverdrill",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "CloudInfra_XpDiminishingCurve",
            108,
            2,
            1.45,
            91.2,
            "XpDiminishingCurveFailoverDrill_first_solve_bonus_Probe_021"
        ));
        return batch;
    }

    private static List<XpDiminishingCurveScenarioSpec> loadPhaseTwoEntries() {
        List<XpDiminishingCurveScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_022",
            "repeat_farm_decay_lockcontention",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "FinTechLedger_XpDiminishingCurve",
            215,
            3,
            1.6,
            78.0,
            "XpDiminishingCurveLockContention_repeat_farm_decay_Probe_022"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_023",
            "peer_review_xp_invariantaudit",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "EdgeSecurity_XpDiminishingCurve",
            45,
            4,
            1.75,
            96.0,
            "XpDiminishingCurveInvariantAudit_peer_review_xp_Probe_023"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_024",
            "daily_quest_combo_failoverdrill",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "CorePlatform_XpDiminishingCurve",
            63,
            5,
            1.9,
            93.6,
            "XpDiminishingCurveFailoverDrill_daily_quest_combo_Probe_024"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_025",
            "guild_multiplier_productiontrace",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "AutonomousML_XpDiminishingCurve",
            95,
            1,
            2.05,
            88.9,
            "XpDiminishingCurveProductionTrace_guild_multiplier_Probe_025"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_026",
            "first_solve_bonus_baseline",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "StreamIngest_XpDiminishingCurve",
            133,
            2,
            2.2,
            84.2,
            "XpDiminishingCurveBaseline_first_solve_bonus_Probe_026"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_027",
            "repeat_farm_decay_streamingload",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "FinTechLedger_XpDiminishingCurve",
            175,
            3,
            1.0,
            78.3,
            "XpDiminishingCurveStreamingLoad_repeat_farm_decay_Probe_027"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_028",
            "peer_review_xp_scaleout",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "EdgeSecurity_XpDiminishingCurve",
            245,
            4,
            1.15,
            79.4,
            "XpDiminishingCurveScaleOut_peer_review_xp_Probe_028"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_029",
            "daily_quest_combo_latencybudget",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "CorePlatform_XpDiminishingCurve",
            75,
            5,
            1.3,
            96.0,
            "XpDiminishingCurveLatencyBudget_daily_quest_combo_Probe_029"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_030",
            "guild_multiplier_memoryceiling",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "AutonomousML_XpDiminishingCurve",
            93,
            1,
            1.45,
            95.0,
            "XpDiminishingCurveMemoryCeiling_guild_multiplier_Probe_030"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_031",
            "first_solve_bonus_regressioncheck",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "StreamIngest_XpDiminishingCurve",
            125,
            2,
            1.6,
            90.3,
            "XpDiminishingCurveRegressionCheck_first_solve_bonus_Probe_031"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_032",
            "repeat_farm_decay_zerodowntime",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "FinTechLedger_XpDiminishingCurve",
            163,
            3,
            1.75,
            85.6,
            "XpDiminishingCurveZeroDowntime_repeat_farm_decay_Probe_032"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_033",
            "peer_review_xp_staffreview",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "EdgeSecurity_XpDiminishingCurve",
            205,
            4,
            1.9,
            79.7,
            "XpDiminishingCurveStaffReview_peer_review_xp_Probe_033"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_034",
            "daily_quest_combo_edgeboundary",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "CorePlatform_XpDiminishingCurve",
            190,
            5,
            2.05,
            71.0,
            "XpDiminishingCurveEdgeBoundary_daily_quest_combo_Probe_034"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_035",
            "guild_multiplier_faultrecovery",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "AutonomousML_XpDiminishingCurve",
            20,
            1,
            2.2,
            96.0,
            "XpDiminishingCurveFaultRecovery_guild_multiplier_Probe_035"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_036",
            "first_solve_bonus_shardrebalance",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "StreamIngest_XpDiminishingCurve",
            38,
            2,
            1.0,
            96.0,
            "XpDiminishingCurveShardRebalance_first_solve_bonus_Probe_036"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_037",
            "repeat_farm_decay_lockcontention",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "FinTechLedger_XpDiminishingCurve",
            70,
            3,
            1.15,
            91.7,
            "XpDiminishingCurveLockContention_repeat_farm_decay_Probe_037"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_038",
            "peer_review_xp_invariantaudit",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "EdgeSecurity_XpDiminishingCurve",
            108,
            4,
            1.3,
            87.0,
            "XpDiminishingCurveInvariantAudit_peer_review_xp_Probe_038"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_039",
            "daily_quest_combo_failoverdrill",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "CorePlatform_XpDiminishingCurve",
            150,
            5,
            1.45,
            81.1,
            "XpDiminishingCurveFailoverDrill_daily_quest_combo_Probe_039"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_040",
            "guild_multiplier_productiontrace",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "AutonomousML_XpDiminishingCurve",
            220,
            1,
            1.6,
            72.4,
            "XpDiminishingCurveProductionTrace_guild_multiplier_Probe_040"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_041",
            "first_solve_bonus_baseline",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "StreamIngest_XpDiminishingCurve",
            50,
            2,
            1.75,
            91.0,
            "XpDiminishingCurveBaseline_first_solve_bonus_Probe_041"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_042",
            "repeat_farm_decay_streamingload",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "FinTechLedger_XpDiminishingCurve",
            68,
            3,
            1.9,
            96.0,
            "XpDiminishingCurveStreamingLoad_repeat_farm_decay_Probe_042"
        ));
        return batch;
    }

    private static List<XpDiminishingCurveScenarioSpec> loadPhaseThreeEntries() {
        List<XpDiminishingCurveScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_043",
            "peer_review_xp_productiontrace",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "RealTimeAds_XpDiminishingCurve",
            133,
            4,
            2.05,
            89.8,
            "XpDiminishingCurveProductionTrace_peer_review_xp_Probe_043"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_044",
            "daily_quest_combo_baseline",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "DistributedKV_XpDiminishingCurve",
            175,
            5,
            2.2,
            83.9,
            "XpDiminishingCurveBaseline_daily_quest_combo_Probe_044"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_045",
            "guild_multiplier_streamingload",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "CloudInfra_XpDiminishingCurve",
            245,
            1,
            1.0,
            75.2,
            "XpDiminishingCurveStreamingLoad_guild_multiplier_Probe_045"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_046",
            "first_solve_bonus_scaleout",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "HyperScaleDB_XpDiminishingCurve",
            75,
            2,
            1.15,
            93.8,
            "XpDiminishingCurveScaleOut_first_solve_bonus_Probe_046"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_047",
            "repeat_farm_decay_latencybudget",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "DevProductivity_XpDiminishingCurve",
            93,
            3,
            1.3,
            90.8,
            "XpDiminishingCurveLatencyBudget_repeat_farm_decay_Probe_047"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_048",
            "peer_review_xp_memoryceiling",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "RealTimeAds_XpDiminishingCurve",
            125,
            4,
            1.45,
            86.1,
            "XpDiminishingCurveMemoryCeiling_peer_review_xp_Probe_048"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_049",
            "daily_quest_combo_regressioncheck",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "DistributedKV_XpDiminishingCurve",
            163,
            5,
            1.6,
            91.2,
            "XpDiminishingCurveRegressionCheck_daily_quest_combo_Probe_049"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_050",
            "guild_multiplier_zerodowntime",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "CloudInfra_XpDiminishingCurve",
            205,
            1,
            1.75,
            85.3,
            "XpDiminishingCurveZeroDowntime_guild_multiplier_Probe_050"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_051",
            "first_solve_bonus_staffreview",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "HyperScaleDB_XpDiminishingCurve",
            190,
            2,
            1.9,
            76.6,
            "XpDiminishingCurveStaffReview_first_solve_bonus_Probe_051"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_052",
            "repeat_farm_decay_edgeboundary",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "DevProductivity_XpDiminishingCurve",
            20,
            3,
            2.05,
            95.2,
            "XpDiminishingCurveEdgeBoundary_repeat_farm_decay_Probe_052"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_053",
            "peer_review_xp_faultrecovery",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "RealTimeAds_XpDiminishingCurve",
            38,
            4,
            2.2,
            92.2,
            "XpDiminishingCurveFaultRecovery_peer_review_xp_Probe_053"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_054",
            "daily_quest_combo_shardrebalance",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "DistributedKV_XpDiminishingCurve",
            70,
            5,
            1.0,
            87.5,
            "XpDiminishingCurveShardRebalance_daily_quest_combo_Probe_054"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_055",
            "guild_multiplier_lockcontention",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "CloudInfra_XpDiminishingCurve",
            108,
            1,
            1.15,
            82.8,
            "XpDiminishingCurveLockContention_guild_multiplier_Probe_055"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_056",
            "first_solve_bonus_invariantaudit",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "HyperScaleDB_XpDiminishingCurve",
            150,
            2,
            1.3,
            86.7,
            "XpDiminishingCurveInvariantAudit_first_solve_bonus_Probe_056"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_057",
            "repeat_farm_decay_failoverdrill",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "DevProductivity_XpDiminishingCurve",
            220,
            3,
            1.45,
            78.0,
            "XpDiminishingCurveFailoverDrill_repeat_farm_decay_Probe_057"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_058",
            "peer_review_xp_productiontrace",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "RealTimeAds_XpDiminishingCurve",
            50,
            4,
            1.6,
            96.0,
            "XpDiminishingCurveProductionTrace_peer_review_xp_Probe_058"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_059",
            "daily_quest_combo_baseline",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "DistributedKV_XpDiminishingCurve",
            68,
            5,
            1.75,
            93.6,
            "XpDiminishingCurveBaseline_daily_quest_combo_Probe_059"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_060",
            "guild_multiplier_streamingload",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "CloudInfra_XpDiminishingCurve",
            100,
            1,
            1.9,
            88.9,
            "XpDiminishingCurveStreamingLoad_guild_multiplier_Probe_060"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_061",
            "first_solve_bonus_scaleout",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "HyperScaleDB_XpDiminishingCurve",
            138,
            2,
            2.05,
            84.2,
            "XpDiminishingCurveScaleOut_first_solve_bonus_Probe_061"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_062",
            "repeat_farm_decay_latencybudget",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "DevProductivity_XpDiminishingCurve",
            180,
            3,
            2.2,
            78.3,
            "XpDiminishingCurveLatencyBudget_repeat_farm_decay_Probe_062"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_063",
            "peer_review_xp_memoryceiling",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "RealTimeAds_XpDiminishingCurve",
            250,
            4,
            1.0,
            79.4,
            "XpDiminishingCurveMemoryCeiling_peer_review_xp_Probe_063"
        ));
        return batch;
    }

    private static List<XpDiminishingCurveScenarioSpec> loadPhaseFourEntries() {
        List<XpDiminishingCurveScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_064",
            "daily_quest_combo_scaleout",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "AutonomousML_XpDiminishingCurve",
            93,
            5,
            1.15,
            96.0,
            "XpDiminishingCurveScaleOut_daily_quest_combo_Probe_064"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_065",
            "guild_multiplier_latencybudget",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "StreamIngest_XpDiminishingCurve",
            125,
            1,
            1.3,
            91.7,
            "XpDiminishingCurveLatencyBudget_guild_multiplier_Probe_065"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_066",
            "first_solve_bonus_memoryceiling",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "FinTechLedger_XpDiminishingCurve",
            163,
            2,
            1.45,
            87.0,
            "XpDiminishingCurveMemoryCeiling_first_solve_bonus_Probe_066"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_067",
            "repeat_farm_decay_regressioncheck",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "EdgeSecurity_XpDiminishingCurve",
            205,
            3,
            1.6,
            81.1,
            "XpDiminishingCurveRegressionCheck_repeat_farm_decay_Probe_067"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_068",
            "peer_review_xp_zerodowntime",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "CorePlatform_XpDiminishingCurve",
            190,
            4,
            1.75,
            72.4,
            "XpDiminishingCurveZeroDowntime_peer_review_xp_Probe_068"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_069",
            "daily_quest_combo_staffreview",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "AutonomousML_XpDiminishingCurve",
            20,
            5,
            1.9,
            91.0,
            "XpDiminishingCurveStaffReview_daily_quest_combo_Probe_069"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_070",
            "guild_multiplier_edgeboundary",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "StreamIngest_XpDiminishingCurve",
            38,
            1,
            2.05,
            96.0,
            "XpDiminishingCurveEdgeBoundary_guild_multiplier_Probe_070"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_071",
            "first_solve_bonus_faultrecovery",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "FinTechLedger_XpDiminishingCurve",
            70,
            2,
            2.2,
            93.1,
            "XpDiminishingCurveFaultRecovery_first_solve_bonus_Probe_071"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_072",
            "repeat_farm_decay_shardrebalance",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "EdgeSecurity_XpDiminishingCurve",
            108,
            3,
            1.0,
            88.4,
            "XpDiminishingCurveShardRebalance_repeat_farm_decay_Probe_072"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_073",
            "peer_review_xp_lockcontention",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "CorePlatform_XpDiminishingCurve",
            150,
            4,
            1.15,
            82.5,
            "XpDiminishingCurveLockContention_peer_review_xp_Probe_073"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_074",
            "daily_quest_combo_invariantaudit",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "AutonomousML_XpDiminishingCurve",
            220,
            5,
            1.3,
            73.8,
            "XpDiminishingCurveInvariantAudit_daily_quest_combo_Probe_074"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_075",
            "guild_multiplier_failoverdrill",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "StreamIngest_XpDiminishingCurve",
            50,
            1,
            1.45,
            92.4,
            "XpDiminishingCurveFailoverDrill_guild_multiplier_Probe_075"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_076",
            "first_solve_bonus_productiontrace",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "FinTechLedger_XpDiminishingCurve",
            68,
            2,
            1.6,
            89.4,
            "XpDiminishingCurveProductionTrace_first_solve_bonus_Probe_076"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_077",
            "repeat_farm_decay_baseline",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "EdgeSecurity_XpDiminishingCurve",
            100,
            3,
            1.75,
            94.5,
            "XpDiminishingCurveBaseline_repeat_farm_decay_Probe_077"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_078",
            "peer_review_xp_streamingload",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "CorePlatform_XpDiminishingCurve",
            138,
            4,
            1.9,
            89.8,
            "XpDiminishingCurveStreamingLoad_peer_review_xp_Probe_078"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_079",
            "daily_quest_combo_scaleout",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "AutonomousML_XpDiminishingCurve",
            180,
            5,
            2.05,
            83.9,
            "XpDiminishingCurveScaleOut_daily_quest_combo_Probe_079"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_080",
            "guild_multiplier_latencybudget",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "StreamIngest_XpDiminishingCurve",
            250,
            1,
            2.2,
            75.2,
            "XpDiminishingCurveLatencyBudget_guild_multiplier_Probe_080"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_081",
            "first_solve_bonus_memoryceiling",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "FinTechLedger_XpDiminishingCurve",
            80,
            2,
            1.0,
            93.8,
            "XpDiminishingCurveMemoryCeiling_first_solve_bonus_Probe_081"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_082",
            "repeat_farm_decay_regressioncheck",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "EdgeSecurity_XpDiminishingCurve",
            98,
            3,
            1.15,
            90.8,
            "XpDiminishingCurveRegressionCheck_repeat_farm_decay_Probe_082"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_083",
            "peer_review_xp_zerodowntime",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "CorePlatform_XpDiminishingCurve",
            130,
            4,
            1.3,
            86.1,
            "XpDiminishingCurveZeroDowntime_peer_review_xp_Probe_083"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_084",
            "daily_quest_combo_staffreview",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "AutonomousML_XpDiminishingCurve",
            168,
            5,
            1.45,
            91.2,
            "XpDiminishingCurveStaffReview_daily_quest_combo_Probe_084"
        ));
        return batch;
    }

    private static List<XpDiminishingCurveScenarioSpec> loadPhaseFiveEntries() {
        List<XpDiminishingCurveScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_085",
            "guild_multiplier_regressioncheck",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "HyperScaleDB_XpDiminishingCurve",
            190,
            1,
            1.6,
            78.0,
            "XpDiminishingCurveRegressionCheck_guild_multiplier_Probe_085"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_086",
            "first_solve_bonus_zerodowntime",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "DevProductivity_XpDiminishingCurve",
            20,
            2,
            1.75,
            96.0,
            "XpDiminishingCurveZeroDowntime_first_solve_bonus_Probe_086"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_087",
            "repeat_farm_decay_staffreview",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "RealTimeAds_XpDiminishingCurve",
            38,
            3,
            1.9,
            93.6,
            "XpDiminishingCurveStaffReview_repeat_farm_decay_Probe_087"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_088",
            "peer_review_xp_edgeboundary",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "DistributedKV_XpDiminishingCurve",
            70,
            4,
            2.05,
            88.9,
            "XpDiminishingCurveEdgeBoundary_peer_review_xp_Probe_088"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_089",
            "daily_quest_combo_faultrecovery",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "CloudInfra_XpDiminishingCurve",
            108,
            5,
            2.2,
            84.2,
            "XpDiminishingCurveFaultRecovery_daily_quest_combo_Probe_089"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_090",
            "guild_multiplier_shardrebalance",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "HyperScaleDB_XpDiminishingCurve",
            150,
            1,
            1.0,
            78.3,
            "XpDiminishingCurveShardRebalance_guild_multiplier_Probe_090"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_091",
            "first_solve_bonus_lockcontention",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "DevProductivity_XpDiminishingCurve",
            220,
            2,
            1.15,
            79.4,
            "XpDiminishingCurveLockContention_first_solve_bonus_Probe_091"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_092",
            "repeat_farm_decay_invariantaudit",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "RealTimeAds_XpDiminishingCurve",
            50,
            3,
            1.3,
            96.0,
            "XpDiminishingCurveInvariantAudit_repeat_farm_decay_Probe_092"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_093",
            "peer_review_xp_failoverdrill",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "DistributedKV_XpDiminishingCurve",
            68,
            4,
            1.45,
            95.0,
            "XpDiminishingCurveFailoverDrill_peer_review_xp_Probe_093"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_094",
            "daily_quest_combo_productiontrace",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "CloudInfra_XpDiminishingCurve",
            100,
            5,
            1.6,
            90.3,
            "XpDiminishingCurveProductionTrace_daily_quest_combo_Probe_094"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_095",
            "guild_multiplier_baseline",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "HyperScaleDB_XpDiminishingCurve",
            138,
            1,
            1.75,
            85.6,
            "XpDiminishingCurveBaseline_guild_multiplier_Probe_095"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_096",
            "first_solve_bonus_streamingload",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "DevProductivity_XpDiminishingCurve",
            180,
            2,
            1.9,
            79.7,
            "XpDiminishingCurveStreamingLoad_first_solve_bonus_Probe_096"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_097",
            "repeat_farm_decay_scaleout",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "RealTimeAds_XpDiminishingCurve",
            250,
            3,
            2.05,
            71.0,
            "XpDiminishingCurveScaleOut_repeat_farm_decay_Probe_097"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_098",
            "peer_review_xp_latencybudget",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "DistributedKV_XpDiminishingCurve",
            80,
            4,
            2.2,
            96.0,
            "XpDiminishingCurveLatencyBudget_peer_review_xp_Probe_098"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_099",
            "daily_quest_combo_memoryceiling",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "CloudInfra_XpDiminishingCurve",
            98,
            5,
            1.0,
            96.0,
            "XpDiminishingCurveMemoryCeiling_daily_quest_combo_Probe_099"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_100",
            "guild_multiplier_regressioncheck",
            "O_N_LINEAR_XPDIMINISHINGCURVE",
            "HyperScaleDB_XpDiminishingCurve",
            130,
            1,
            1.15,
            91.7,
            "XpDiminishingCurveRegressionCheck_guild_multiplier_Probe_100"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_first_solve_bonus_101",
            "first_solve_bonus_zerodowntime",
            "O_N_LOG_N_XPDIMINISHINGCURVE",
            "DevProductivity_XpDiminishingCurve",
            168,
            2,
            1.3,
            87.0,
            "XpDiminishingCurveZeroDowntime_first_solve_bonus_Probe_101"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_repeat_farm_decay_102",
            "repeat_farm_decay_staffreview",
            "O_N_SQRT_N_XPDIMINISHINGCURVE",
            "RealTimeAds_XpDiminishingCurve",
            125,
            3,
            1.45,
            81.1,
            "XpDiminishingCurveStaffReview_repeat_farm_decay_Probe_102"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_peer_review_xp_103",
            "peer_review_xp_edgeboundary",
            "O_N_2_QUAD_XPDIMINISHINGCURVE",
            "DistributedKV_XpDiminishingCurve",
            195,
            4,
            1.6,
            72.4,
            "XpDiminishingCurveEdgeBoundary_peer_review_xp_Probe_103"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_daily_quest_combo_104",
            "daily_quest_combo_faultrecovery",
            "O_1_CONST_XPDIMINISHINGCURVE",
            "CloudInfra_XpDiminishingCurve",
            25,
            5,
            1.75,
            91.0,
            "XpDiminishingCurveFaultRecovery_daily_quest_combo_Probe_104"
        ));
        batch.add(new XpDiminishingCurveScenarioSpec(
            "xp_diminishing_curve_guild_multiplier_105",
            "guild_multiplier_shardrebalance",
            "O_LOG_N_XPDIMINISHINGCURVE",
            "HyperScaleDB_XpDiminishingCurve",
            43,
            1,
            1.9,
            96.0,
            "XpDiminishingCurveShardRebalance_guild_multiplier_Probe_105"
        ));
        return batch;
    }

    public double computeXpDiminishingCurveFirstSolveBonusMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for XpDiminishingCurve.first_solve_bonus");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeXpDiminishingCurveRepeatFarmDecayMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for XpDiminishingCurve.repeat_farm_decay");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeXpDiminishingCurvePeerReviewXpMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for XpDiminishingCurve.peer_review_xp");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeXpDiminishingCurveDailyQuestComboMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for XpDiminishingCurve.daily_quest_combo");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeXpDiminishingCurveGuildMultiplierMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for XpDiminishingCurve.guild_multiplier");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
