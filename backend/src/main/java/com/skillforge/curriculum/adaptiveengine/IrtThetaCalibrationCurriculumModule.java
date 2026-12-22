package com.skillforge.curriculum.adaptiveengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class IrtThetaCalibrationCurriculumModule {

    public record IrtThetaCalibrationScenarioSpec(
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

    public record IrtThetaCalibrationEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<IrtThetaCalibrationScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, IrtThetaCalibrationScenarioSpec> registryIndex = new LinkedHashMap<>();

    public IrtThetaCalibrationCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<IrtThetaCalibrationScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public IrtThetaCalibrationEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<IrtThetaCalibrationScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new IrtThetaCalibrationEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<IrtThetaCalibrationScenarioSpec> loadPhaseOneEntries() {
        List<IrtThetaCalibrationScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_001",
            "item_discrimination_edgeboundary",
            "O_LOG_N_IRTTHETACALIBRATION",
            "CloudInfra_IrtThetaCalibration",
            33,
            2,
            1.15,
            96.0,
            "IrtThetaCalibrationEdgeBoundary_item_discrimination_Probe_001"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_002",
            "guessing_floor_c_faultrecovery",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "HyperScaleDB_IrtThetaCalibration",
            65,
            3,
            1.3,
            91.7,
            "IrtThetaCalibrationFaultRecovery_guessing_floor_c_Probe_002"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_003",
            "theta_se_converge_shardrebalance",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "DevProductivity_IrtThetaCalibration",
            103,
            4,
            1.45,
            87.0,
            "IrtThetaCalibrationShardRebalance_theta_se_converge_Probe_003"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_004",
            "cat_next_question_lockcontention",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "RealTimeAds_IrtThetaCalibration",
            145,
            5,
            1.6,
            81.1,
            "IrtThetaCalibrationLockContention_cat_next_question_Probe_004"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_005",
            "mastery_confidence_invariantaudit",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "DistributedKV_IrtThetaCalibration",
            215,
            1,
            1.75,
            72.4,
            "IrtThetaCalibrationInvariantAudit_mastery_confidence_Probe_005"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_006",
            "item_discrimination_failoverdrill",
            "O_1_CONST_IRTTHETACALIBRATION",
            "CloudInfra_IrtThetaCalibration",
            45,
            2,
            1.9,
            91.0,
            "IrtThetaCalibrationFailoverDrill_item_discrimination_Probe_006"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_007",
            "guessing_floor_c_productiontrace",
            "O_LOG_N_IRTTHETACALIBRATION",
            "HyperScaleDB_IrtThetaCalibration",
            63,
            3,
            2.05,
            96.0,
            "IrtThetaCalibrationProductionTrace_guessing_floor_c_Probe_007"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_008",
            "theta_se_converge_baseline",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "DevProductivity_IrtThetaCalibration",
            95,
            4,
            2.2,
            93.1,
            "IrtThetaCalibrationBaseline_theta_se_converge_Probe_008"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_009",
            "cat_next_question_streamingload",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "RealTimeAds_IrtThetaCalibration",
            133,
            5,
            1.0,
            88.4,
            "IrtThetaCalibrationStreamingLoad_cat_next_question_Probe_009"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_010",
            "mastery_confidence_scaleout",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "DistributedKV_IrtThetaCalibration",
            175,
            1,
            1.15,
            82.5,
            "IrtThetaCalibrationScaleOut_mastery_confidence_Probe_010"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_011",
            "item_discrimination_latencybudget",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "CloudInfra_IrtThetaCalibration",
            245,
            2,
            1.3,
            73.8,
            "IrtThetaCalibrationLatencyBudget_item_discrimination_Probe_011"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_012",
            "guessing_floor_c_memoryceiling",
            "O_1_CONST_IRTTHETACALIBRATION",
            "HyperScaleDB_IrtThetaCalibration",
            75,
            3,
            1.45,
            92.4,
            "IrtThetaCalibrationMemoryCeiling_guessing_floor_c_Probe_012"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_013",
            "theta_se_converge_regressioncheck",
            "O_LOG_N_IRTTHETACALIBRATION",
            "DevProductivity_IrtThetaCalibration",
            93,
            4,
            1.6,
            89.4,
            "IrtThetaCalibrationRegressionCheck_theta_se_converge_Probe_013"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_014",
            "cat_next_question_zerodowntime",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "RealTimeAds_IrtThetaCalibration",
            125,
            5,
            1.75,
            94.5,
            "IrtThetaCalibrationZeroDowntime_cat_next_question_Probe_014"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_015",
            "mastery_confidence_staffreview",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "DistributedKV_IrtThetaCalibration",
            163,
            1,
            1.9,
            89.8,
            "IrtThetaCalibrationStaffReview_mastery_confidence_Probe_015"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_016",
            "item_discrimination_edgeboundary",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "CloudInfra_IrtThetaCalibration",
            205,
            2,
            2.05,
            83.9,
            "IrtThetaCalibrationEdgeBoundary_item_discrimination_Probe_016"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_017",
            "guessing_floor_c_faultrecovery",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "HyperScaleDB_IrtThetaCalibration",
            190,
            3,
            2.2,
            75.2,
            "IrtThetaCalibrationFaultRecovery_guessing_floor_c_Probe_017"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_018",
            "theta_se_converge_shardrebalance",
            "O_1_CONST_IRTTHETACALIBRATION",
            "DevProductivity_IrtThetaCalibration",
            20,
            4,
            1.0,
            93.8,
            "IrtThetaCalibrationShardRebalance_theta_se_converge_Probe_018"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_019",
            "cat_next_question_lockcontention",
            "O_LOG_N_IRTTHETACALIBRATION",
            "RealTimeAds_IrtThetaCalibration",
            38,
            5,
            1.15,
            90.8,
            "IrtThetaCalibrationLockContention_cat_next_question_Probe_019"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_020",
            "mastery_confidence_invariantaudit",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "DistributedKV_IrtThetaCalibration",
            70,
            1,
            1.3,
            86.1,
            "IrtThetaCalibrationInvariantAudit_mastery_confidence_Probe_020"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_021",
            "item_discrimination_failoverdrill",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "CloudInfra_IrtThetaCalibration",
            108,
            2,
            1.45,
            91.2,
            "IrtThetaCalibrationFailoverDrill_item_discrimination_Probe_021"
        ));
        return batch;
    }

    private static List<IrtThetaCalibrationScenarioSpec> loadPhaseTwoEntries() {
        List<IrtThetaCalibrationScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_022",
            "guessing_floor_c_lockcontention",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "FinTechLedger_IrtThetaCalibration",
            215,
            3,
            1.6,
            78.0,
            "IrtThetaCalibrationLockContention_guessing_floor_c_Probe_022"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_023",
            "theta_se_converge_invariantaudit",
            "O_1_CONST_IRTTHETACALIBRATION",
            "EdgeSecurity_IrtThetaCalibration",
            45,
            4,
            1.75,
            96.0,
            "IrtThetaCalibrationInvariantAudit_theta_se_converge_Probe_023"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_024",
            "cat_next_question_failoverdrill",
            "O_LOG_N_IRTTHETACALIBRATION",
            "CorePlatform_IrtThetaCalibration",
            63,
            5,
            1.9,
            93.6,
            "IrtThetaCalibrationFailoverDrill_cat_next_question_Probe_024"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_025",
            "mastery_confidence_productiontrace",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "AutonomousML_IrtThetaCalibration",
            95,
            1,
            2.05,
            88.9,
            "IrtThetaCalibrationProductionTrace_mastery_confidence_Probe_025"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_026",
            "item_discrimination_baseline",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "StreamIngest_IrtThetaCalibration",
            133,
            2,
            2.2,
            84.2,
            "IrtThetaCalibrationBaseline_item_discrimination_Probe_026"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_027",
            "guessing_floor_c_streamingload",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "FinTechLedger_IrtThetaCalibration",
            175,
            3,
            1.0,
            78.3,
            "IrtThetaCalibrationStreamingLoad_guessing_floor_c_Probe_027"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_028",
            "theta_se_converge_scaleout",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "EdgeSecurity_IrtThetaCalibration",
            245,
            4,
            1.15,
            79.4,
            "IrtThetaCalibrationScaleOut_theta_se_converge_Probe_028"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_029",
            "cat_next_question_latencybudget",
            "O_1_CONST_IRTTHETACALIBRATION",
            "CorePlatform_IrtThetaCalibration",
            75,
            5,
            1.3,
            96.0,
            "IrtThetaCalibrationLatencyBudget_cat_next_question_Probe_029"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_030",
            "mastery_confidence_memoryceiling",
            "O_LOG_N_IRTTHETACALIBRATION",
            "AutonomousML_IrtThetaCalibration",
            93,
            1,
            1.45,
            95.0,
            "IrtThetaCalibrationMemoryCeiling_mastery_confidence_Probe_030"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_031",
            "item_discrimination_regressioncheck",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "StreamIngest_IrtThetaCalibration",
            125,
            2,
            1.6,
            90.3,
            "IrtThetaCalibrationRegressionCheck_item_discrimination_Probe_031"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_032",
            "guessing_floor_c_zerodowntime",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "FinTechLedger_IrtThetaCalibration",
            163,
            3,
            1.75,
            85.6,
            "IrtThetaCalibrationZeroDowntime_guessing_floor_c_Probe_032"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_033",
            "theta_se_converge_staffreview",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "EdgeSecurity_IrtThetaCalibration",
            205,
            4,
            1.9,
            79.7,
            "IrtThetaCalibrationStaffReview_theta_se_converge_Probe_033"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_034",
            "cat_next_question_edgeboundary",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "CorePlatform_IrtThetaCalibration",
            190,
            5,
            2.05,
            71.0,
            "IrtThetaCalibrationEdgeBoundary_cat_next_question_Probe_034"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_035",
            "mastery_confidence_faultrecovery",
            "O_1_CONST_IRTTHETACALIBRATION",
            "AutonomousML_IrtThetaCalibration",
            20,
            1,
            2.2,
            96.0,
            "IrtThetaCalibrationFaultRecovery_mastery_confidence_Probe_035"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_036",
            "item_discrimination_shardrebalance",
            "O_LOG_N_IRTTHETACALIBRATION",
            "StreamIngest_IrtThetaCalibration",
            38,
            2,
            1.0,
            96.0,
            "IrtThetaCalibrationShardRebalance_item_discrimination_Probe_036"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_037",
            "guessing_floor_c_lockcontention",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "FinTechLedger_IrtThetaCalibration",
            70,
            3,
            1.15,
            91.7,
            "IrtThetaCalibrationLockContention_guessing_floor_c_Probe_037"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_038",
            "theta_se_converge_invariantaudit",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "EdgeSecurity_IrtThetaCalibration",
            108,
            4,
            1.3,
            87.0,
            "IrtThetaCalibrationInvariantAudit_theta_se_converge_Probe_038"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_039",
            "cat_next_question_failoverdrill",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "CorePlatform_IrtThetaCalibration",
            150,
            5,
            1.45,
            81.1,
            "IrtThetaCalibrationFailoverDrill_cat_next_question_Probe_039"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_040",
            "mastery_confidence_productiontrace",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "AutonomousML_IrtThetaCalibration",
            220,
            1,
            1.6,
            72.4,
            "IrtThetaCalibrationProductionTrace_mastery_confidence_Probe_040"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_041",
            "item_discrimination_baseline",
            "O_1_CONST_IRTTHETACALIBRATION",
            "StreamIngest_IrtThetaCalibration",
            50,
            2,
            1.75,
            91.0,
            "IrtThetaCalibrationBaseline_item_discrimination_Probe_041"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_042",
            "guessing_floor_c_streamingload",
            "O_LOG_N_IRTTHETACALIBRATION",
            "FinTechLedger_IrtThetaCalibration",
            68,
            3,
            1.9,
            96.0,
            "IrtThetaCalibrationStreamingLoad_guessing_floor_c_Probe_042"
        ));
        return batch;
    }

    private static List<IrtThetaCalibrationScenarioSpec> loadPhaseThreeEntries() {
        List<IrtThetaCalibrationScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_043",
            "theta_se_converge_productiontrace",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "RealTimeAds_IrtThetaCalibration",
            133,
            4,
            2.05,
            89.8,
            "IrtThetaCalibrationProductionTrace_theta_se_converge_Probe_043"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_044",
            "cat_next_question_baseline",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "DistributedKV_IrtThetaCalibration",
            175,
            5,
            2.2,
            83.9,
            "IrtThetaCalibrationBaseline_cat_next_question_Probe_044"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_045",
            "mastery_confidence_streamingload",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "CloudInfra_IrtThetaCalibration",
            245,
            1,
            1.0,
            75.2,
            "IrtThetaCalibrationStreamingLoad_mastery_confidence_Probe_045"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_046",
            "item_discrimination_scaleout",
            "O_1_CONST_IRTTHETACALIBRATION",
            "HyperScaleDB_IrtThetaCalibration",
            75,
            2,
            1.15,
            93.8,
            "IrtThetaCalibrationScaleOut_item_discrimination_Probe_046"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_047",
            "guessing_floor_c_latencybudget",
            "O_LOG_N_IRTTHETACALIBRATION",
            "DevProductivity_IrtThetaCalibration",
            93,
            3,
            1.3,
            90.8,
            "IrtThetaCalibrationLatencyBudget_guessing_floor_c_Probe_047"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_048",
            "theta_se_converge_memoryceiling",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "RealTimeAds_IrtThetaCalibration",
            125,
            4,
            1.45,
            86.1,
            "IrtThetaCalibrationMemoryCeiling_theta_se_converge_Probe_048"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_049",
            "cat_next_question_regressioncheck",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "DistributedKV_IrtThetaCalibration",
            163,
            5,
            1.6,
            91.2,
            "IrtThetaCalibrationRegressionCheck_cat_next_question_Probe_049"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_050",
            "mastery_confidence_zerodowntime",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "CloudInfra_IrtThetaCalibration",
            205,
            1,
            1.75,
            85.3,
            "IrtThetaCalibrationZeroDowntime_mastery_confidence_Probe_050"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_051",
            "item_discrimination_staffreview",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "HyperScaleDB_IrtThetaCalibration",
            190,
            2,
            1.9,
            76.6,
            "IrtThetaCalibrationStaffReview_item_discrimination_Probe_051"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_052",
            "guessing_floor_c_edgeboundary",
            "O_1_CONST_IRTTHETACALIBRATION",
            "DevProductivity_IrtThetaCalibration",
            20,
            3,
            2.05,
            95.2,
            "IrtThetaCalibrationEdgeBoundary_guessing_floor_c_Probe_052"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_053",
            "theta_se_converge_faultrecovery",
            "O_LOG_N_IRTTHETACALIBRATION",
            "RealTimeAds_IrtThetaCalibration",
            38,
            4,
            2.2,
            92.2,
            "IrtThetaCalibrationFaultRecovery_theta_se_converge_Probe_053"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_054",
            "cat_next_question_shardrebalance",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "DistributedKV_IrtThetaCalibration",
            70,
            5,
            1.0,
            87.5,
            "IrtThetaCalibrationShardRebalance_cat_next_question_Probe_054"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_055",
            "mastery_confidence_lockcontention",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "CloudInfra_IrtThetaCalibration",
            108,
            1,
            1.15,
            82.8,
            "IrtThetaCalibrationLockContention_mastery_confidence_Probe_055"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_056",
            "item_discrimination_invariantaudit",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "HyperScaleDB_IrtThetaCalibration",
            150,
            2,
            1.3,
            86.7,
            "IrtThetaCalibrationInvariantAudit_item_discrimination_Probe_056"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_057",
            "guessing_floor_c_failoverdrill",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "DevProductivity_IrtThetaCalibration",
            220,
            3,
            1.45,
            78.0,
            "IrtThetaCalibrationFailoverDrill_guessing_floor_c_Probe_057"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_058",
            "theta_se_converge_productiontrace",
            "O_1_CONST_IRTTHETACALIBRATION",
            "RealTimeAds_IrtThetaCalibration",
            50,
            4,
            1.6,
            96.0,
            "IrtThetaCalibrationProductionTrace_theta_se_converge_Probe_058"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_059",
            "cat_next_question_baseline",
            "O_LOG_N_IRTTHETACALIBRATION",
            "DistributedKV_IrtThetaCalibration",
            68,
            5,
            1.75,
            93.6,
            "IrtThetaCalibrationBaseline_cat_next_question_Probe_059"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_060",
            "mastery_confidence_streamingload",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "CloudInfra_IrtThetaCalibration",
            100,
            1,
            1.9,
            88.9,
            "IrtThetaCalibrationStreamingLoad_mastery_confidence_Probe_060"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_061",
            "item_discrimination_scaleout",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "HyperScaleDB_IrtThetaCalibration",
            138,
            2,
            2.05,
            84.2,
            "IrtThetaCalibrationScaleOut_item_discrimination_Probe_061"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_062",
            "guessing_floor_c_latencybudget",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "DevProductivity_IrtThetaCalibration",
            180,
            3,
            2.2,
            78.3,
            "IrtThetaCalibrationLatencyBudget_guessing_floor_c_Probe_062"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_063",
            "theta_se_converge_memoryceiling",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "RealTimeAds_IrtThetaCalibration",
            250,
            4,
            1.0,
            79.4,
            "IrtThetaCalibrationMemoryCeiling_theta_se_converge_Probe_063"
        ));
        return batch;
    }

    private static List<IrtThetaCalibrationScenarioSpec> loadPhaseFourEntries() {
        List<IrtThetaCalibrationScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_064",
            "cat_next_question_scaleout",
            "O_LOG_N_IRTTHETACALIBRATION",
            "AutonomousML_IrtThetaCalibration",
            93,
            5,
            1.15,
            96.0,
            "IrtThetaCalibrationScaleOut_cat_next_question_Probe_064"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_065",
            "mastery_confidence_latencybudget",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "StreamIngest_IrtThetaCalibration",
            125,
            1,
            1.3,
            91.7,
            "IrtThetaCalibrationLatencyBudget_mastery_confidence_Probe_065"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_066",
            "item_discrimination_memoryceiling",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "FinTechLedger_IrtThetaCalibration",
            163,
            2,
            1.45,
            87.0,
            "IrtThetaCalibrationMemoryCeiling_item_discrimination_Probe_066"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_067",
            "guessing_floor_c_regressioncheck",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "EdgeSecurity_IrtThetaCalibration",
            205,
            3,
            1.6,
            81.1,
            "IrtThetaCalibrationRegressionCheck_guessing_floor_c_Probe_067"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_068",
            "theta_se_converge_zerodowntime",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "CorePlatform_IrtThetaCalibration",
            190,
            4,
            1.75,
            72.4,
            "IrtThetaCalibrationZeroDowntime_theta_se_converge_Probe_068"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_069",
            "cat_next_question_staffreview",
            "O_1_CONST_IRTTHETACALIBRATION",
            "AutonomousML_IrtThetaCalibration",
            20,
            5,
            1.9,
            91.0,
            "IrtThetaCalibrationStaffReview_cat_next_question_Probe_069"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_070",
            "mastery_confidence_edgeboundary",
            "O_LOG_N_IRTTHETACALIBRATION",
            "StreamIngest_IrtThetaCalibration",
            38,
            1,
            2.05,
            96.0,
            "IrtThetaCalibrationEdgeBoundary_mastery_confidence_Probe_070"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_071",
            "item_discrimination_faultrecovery",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "FinTechLedger_IrtThetaCalibration",
            70,
            2,
            2.2,
            93.1,
            "IrtThetaCalibrationFaultRecovery_item_discrimination_Probe_071"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_072",
            "guessing_floor_c_shardrebalance",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "EdgeSecurity_IrtThetaCalibration",
            108,
            3,
            1.0,
            88.4,
            "IrtThetaCalibrationShardRebalance_guessing_floor_c_Probe_072"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_073",
            "theta_se_converge_lockcontention",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "CorePlatform_IrtThetaCalibration",
            150,
            4,
            1.15,
            82.5,
            "IrtThetaCalibrationLockContention_theta_se_converge_Probe_073"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_074",
            "cat_next_question_invariantaudit",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "AutonomousML_IrtThetaCalibration",
            220,
            5,
            1.3,
            73.8,
            "IrtThetaCalibrationInvariantAudit_cat_next_question_Probe_074"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_075",
            "mastery_confidence_failoverdrill",
            "O_1_CONST_IRTTHETACALIBRATION",
            "StreamIngest_IrtThetaCalibration",
            50,
            1,
            1.45,
            92.4,
            "IrtThetaCalibrationFailoverDrill_mastery_confidence_Probe_075"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_076",
            "item_discrimination_productiontrace",
            "O_LOG_N_IRTTHETACALIBRATION",
            "FinTechLedger_IrtThetaCalibration",
            68,
            2,
            1.6,
            89.4,
            "IrtThetaCalibrationProductionTrace_item_discrimination_Probe_076"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_077",
            "guessing_floor_c_baseline",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "EdgeSecurity_IrtThetaCalibration",
            100,
            3,
            1.75,
            94.5,
            "IrtThetaCalibrationBaseline_guessing_floor_c_Probe_077"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_078",
            "theta_se_converge_streamingload",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "CorePlatform_IrtThetaCalibration",
            138,
            4,
            1.9,
            89.8,
            "IrtThetaCalibrationStreamingLoad_theta_se_converge_Probe_078"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_079",
            "cat_next_question_scaleout",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "AutonomousML_IrtThetaCalibration",
            180,
            5,
            2.05,
            83.9,
            "IrtThetaCalibrationScaleOut_cat_next_question_Probe_079"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_080",
            "mastery_confidence_latencybudget",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "StreamIngest_IrtThetaCalibration",
            250,
            1,
            2.2,
            75.2,
            "IrtThetaCalibrationLatencyBudget_mastery_confidence_Probe_080"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_081",
            "item_discrimination_memoryceiling",
            "O_1_CONST_IRTTHETACALIBRATION",
            "FinTechLedger_IrtThetaCalibration",
            80,
            2,
            1.0,
            93.8,
            "IrtThetaCalibrationMemoryCeiling_item_discrimination_Probe_081"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_082",
            "guessing_floor_c_regressioncheck",
            "O_LOG_N_IRTTHETACALIBRATION",
            "EdgeSecurity_IrtThetaCalibration",
            98,
            3,
            1.15,
            90.8,
            "IrtThetaCalibrationRegressionCheck_guessing_floor_c_Probe_082"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_083",
            "theta_se_converge_zerodowntime",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "CorePlatform_IrtThetaCalibration",
            130,
            4,
            1.3,
            86.1,
            "IrtThetaCalibrationZeroDowntime_theta_se_converge_Probe_083"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_084",
            "cat_next_question_staffreview",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "AutonomousML_IrtThetaCalibration",
            168,
            5,
            1.45,
            91.2,
            "IrtThetaCalibrationStaffReview_cat_next_question_Probe_084"
        ));
        return batch;
    }

    private static List<IrtThetaCalibrationScenarioSpec> loadPhaseFiveEntries() {
        List<IrtThetaCalibrationScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_085",
            "mastery_confidence_regressioncheck",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "HyperScaleDB_IrtThetaCalibration",
            190,
            1,
            1.6,
            78.0,
            "IrtThetaCalibrationRegressionCheck_mastery_confidence_Probe_085"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_086",
            "item_discrimination_zerodowntime",
            "O_1_CONST_IRTTHETACALIBRATION",
            "DevProductivity_IrtThetaCalibration",
            20,
            2,
            1.75,
            96.0,
            "IrtThetaCalibrationZeroDowntime_item_discrimination_Probe_086"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_087",
            "guessing_floor_c_staffreview",
            "O_LOG_N_IRTTHETACALIBRATION",
            "RealTimeAds_IrtThetaCalibration",
            38,
            3,
            1.9,
            93.6,
            "IrtThetaCalibrationStaffReview_guessing_floor_c_Probe_087"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_088",
            "theta_se_converge_edgeboundary",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "DistributedKV_IrtThetaCalibration",
            70,
            4,
            2.05,
            88.9,
            "IrtThetaCalibrationEdgeBoundary_theta_se_converge_Probe_088"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_089",
            "cat_next_question_faultrecovery",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "CloudInfra_IrtThetaCalibration",
            108,
            5,
            2.2,
            84.2,
            "IrtThetaCalibrationFaultRecovery_cat_next_question_Probe_089"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_090",
            "mastery_confidence_shardrebalance",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "HyperScaleDB_IrtThetaCalibration",
            150,
            1,
            1.0,
            78.3,
            "IrtThetaCalibrationShardRebalance_mastery_confidence_Probe_090"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_091",
            "item_discrimination_lockcontention",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "DevProductivity_IrtThetaCalibration",
            220,
            2,
            1.15,
            79.4,
            "IrtThetaCalibrationLockContention_item_discrimination_Probe_091"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_092",
            "guessing_floor_c_invariantaudit",
            "O_1_CONST_IRTTHETACALIBRATION",
            "RealTimeAds_IrtThetaCalibration",
            50,
            3,
            1.3,
            96.0,
            "IrtThetaCalibrationInvariantAudit_guessing_floor_c_Probe_092"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_093",
            "theta_se_converge_failoverdrill",
            "O_LOG_N_IRTTHETACALIBRATION",
            "DistributedKV_IrtThetaCalibration",
            68,
            4,
            1.45,
            95.0,
            "IrtThetaCalibrationFailoverDrill_theta_se_converge_Probe_093"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_094",
            "cat_next_question_productiontrace",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "CloudInfra_IrtThetaCalibration",
            100,
            5,
            1.6,
            90.3,
            "IrtThetaCalibrationProductionTrace_cat_next_question_Probe_094"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_095",
            "mastery_confidence_baseline",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "HyperScaleDB_IrtThetaCalibration",
            138,
            1,
            1.75,
            85.6,
            "IrtThetaCalibrationBaseline_mastery_confidence_Probe_095"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_096",
            "item_discrimination_streamingload",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "DevProductivity_IrtThetaCalibration",
            180,
            2,
            1.9,
            79.7,
            "IrtThetaCalibrationStreamingLoad_item_discrimination_Probe_096"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_097",
            "guessing_floor_c_scaleout",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "RealTimeAds_IrtThetaCalibration",
            250,
            3,
            2.05,
            71.0,
            "IrtThetaCalibrationScaleOut_guessing_floor_c_Probe_097"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_098",
            "theta_se_converge_latencybudget",
            "O_1_CONST_IRTTHETACALIBRATION",
            "DistributedKV_IrtThetaCalibration",
            80,
            4,
            2.2,
            96.0,
            "IrtThetaCalibrationLatencyBudget_theta_se_converge_Probe_098"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_099",
            "cat_next_question_memoryceiling",
            "O_LOG_N_IRTTHETACALIBRATION",
            "CloudInfra_IrtThetaCalibration",
            98,
            5,
            1.0,
            96.0,
            "IrtThetaCalibrationMemoryCeiling_cat_next_question_Probe_099"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_100",
            "mastery_confidence_regressioncheck",
            "O_N_LINEAR_IRTTHETACALIBRATION",
            "HyperScaleDB_IrtThetaCalibration",
            130,
            1,
            1.15,
            91.7,
            "IrtThetaCalibrationRegressionCheck_mastery_confidence_Probe_100"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_item_discrimination_101",
            "item_discrimination_zerodowntime",
            "O_N_LOG_N_IRTTHETACALIBRATION",
            "DevProductivity_IrtThetaCalibration",
            168,
            2,
            1.3,
            87.0,
            "IrtThetaCalibrationZeroDowntime_item_discrimination_Probe_101"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_guessing_floor_c_102",
            "guessing_floor_c_staffreview",
            "O_N_SQRT_N_IRTTHETACALIBRATION",
            "RealTimeAds_IrtThetaCalibration",
            125,
            3,
            1.45,
            81.1,
            "IrtThetaCalibrationStaffReview_guessing_floor_c_Probe_102"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_theta_se_converge_103",
            "theta_se_converge_edgeboundary",
            "O_N_2_QUAD_IRTTHETACALIBRATION",
            "DistributedKV_IrtThetaCalibration",
            195,
            4,
            1.6,
            72.4,
            "IrtThetaCalibrationEdgeBoundary_theta_se_converge_Probe_103"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_cat_next_question_104",
            "cat_next_question_faultrecovery",
            "O_1_CONST_IRTTHETACALIBRATION",
            "CloudInfra_IrtThetaCalibration",
            25,
            5,
            1.75,
            91.0,
            "IrtThetaCalibrationFaultRecovery_cat_next_question_Probe_104"
        ));
        batch.add(new IrtThetaCalibrationScenarioSpec(
            "irt_theta_calibration_mastery_confidence_105",
            "mastery_confidence_shardrebalance",
            "O_LOG_N_IRTTHETACALIBRATION",
            "HyperScaleDB_IrtThetaCalibration",
            43,
            1,
            1.9,
            96.0,
            "IrtThetaCalibrationShardRebalance_mastery_confidence_Probe_105"
        ));
        return batch;
    }

    public double computeIrtThetaCalibrationItemDiscriminationMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IrtThetaCalibration.item_discrimination");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeIrtThetaCalibrationGuessingFloorCMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IrtThetaCalibration.guessing_floor_c");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeIrtThetaCalibrationThetaSeConvergeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IrtThetaCalibration.theta_se_converge");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeIrtThetaCalibrationCatNextQuestionMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IrtThetaCalibration.cat_next_question");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeIrtThetaCalibrationMasteryConfidenceMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IrtThetaCalibration.mastery_confidence");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
