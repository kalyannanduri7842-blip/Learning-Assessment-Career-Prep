package com.skillforge.curriculum.adaptiveengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class MicroDrillComposerCurriculumModule {

    public record MicroDrillComposerScenarioSpec(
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

    public record MicroDrillComposerEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<MicroDrillComposerScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, MicroDrillComposerScenarioSpec> registryIndex = new LinkedHashMap<>();

    public MicroDrillComposerCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<MicroDrillComposerScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public MicroDrillComposerEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<MicroDrillComposerScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new MicroDrillComposerEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<MicroDrillComposerScenarioSpec> loadPhaseOneEntries() {
        List<MicroDrillComposerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_001",
            "twenty_min_sprint_edgeboundary",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "CloudInfra_MicroDrillComposer",
            33,
            2,
            1.15,
            96.0,
            "MicroDrillComposerEdgeBoundary_twenty_min_sprint_Probe_001"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_002",
            "mixed_interleave_faultrecovery",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "HyperScaleDB_MicroDrillComposer",
            65,
            3,
            1.3,
            91.7,
            "MicroDrillComposerFaultRecovery_mixed_interleave_Probe_002"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_003",
            "error_pattern_retry_shardrebalance",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "DevProductivity_MicroDrillComposer",
            103,
            4,
            1.45,
            87.0,
            "MicroDrillComposerShardRebalance_error_pattern_retry_Probe_003"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_004",
            "fatigue_load_cap_lockcontention",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "RealTimeAds_MicroDrillComposer",
            145,
            5,
            1.6,
            81.1,
            "MicroDrillComposerLockContention_fatigue_load_cap_Probe_004"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_005",
            "warmup_ramp_invariantaudit",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "DistributedKV_MicroDrillComposer",
            215,
            1,
            1.75,
            72.4,
            "MicroDrillComposerInvariantAudit_warmup_ramp_Probe_005"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_006",
            "twenty_min_sprint_failoverdrill",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "CloudInfra_MicroDrillComposer",
            45,
            2,
            1.9,
            91.0,
            "MicroDrillComposerFailoverDrill_twenty_min_sprint_Probe_006"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_007",
            "mixed_interleave_productiontrace",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "HyperScaleDB_MicroDrillComposer",
            63,
            3,
            2.05,
            96.0,
            "MicroDrillComposerProductionTrace_mixed_interleave_Probe_007"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_008",
            "error_pattern_retry_baseline",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "DevProductivity_MicroDrillComposer",
            95,
            4,
            2.2,
            93.1,
            "MicroDrillComposerBaseline_error_pattern_retry_Probe_008"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_009",
            "fatigue_load_cap_streamingload",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "RealTimeAds_MicroDrillComposer",
            133,
            5,
            1.0,
            88.4,
            "MicroDrillComposerStreamingLoad_fatigue_load_cap_Probe_009"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_010",
            "warmup_ramp_scaleout",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "DistributedKV_MicroDrillComposer",
            175,
            1,
            1.15,
            82.5,
            "MicroDrillComposerScaleOut_warmup_ramp_Probe_010"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_011",
            "twenty_min_sprint_latencybudget",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "CloudInfra_MicroDrillComposer",
            245,
            2,
            1.3,
            73.8,
            "MicroDrillComposerLatencyBudget_twenty_min_sprint_Probe_011"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_012",
            "mixed_interleave_memoryceiling",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "HyperScaleDB_MicroDrillComposer",
            75,
            3,
            1.45,
            92.4,
            "MicroDrillComposerMemoryCeiling_mixed_interleave_Probe_012"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_013",
            "error_pattern_retry_regressioncheck",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "DevProductivity_MicroDrillComposer",
            93,
            4,
            1.6,
            89.4,
            "MicroDrillComposerRegressionCheck_error_pattern_retry_Probe_013"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_014",
            "fatigue_load_cap_zerodowntime",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "RealTimeAds_MicroDrillComposer",
            125,
            5,
            1.75,
            94.5,
            "MicroDrillComposerZeroDowntime_fatigue_load_cap_Probe_014"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_015",
            "warmup_ramp_staffreview",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "DistributedKV_MicroDrillComposer",
            163,
            1,
            1.9,
            89.8,
            "MicroDrillComposerStaffReview_warmup_ramp_Probe_015"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_016",
            "twenty_min_sprint_edgeboundary",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "CloudInfra_MicroDrillComposer",
            205,
            2,
            2.05,
            83.9,
            "MicroDrillComposerEdgeBoundary_twenty_min_sprint_Probe_016"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_017",
            "mixed_interleave_faultrecovery",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "HyperScaleDB_MicroDrillComposer",
            190,
            3,
            2.2,
            75.2,
            "MicroDrillComposerFaultRecovery_mixed_interleave_Probe_017"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_018",
            "error_pattern_retry_shardrebalance",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "DevProductivity_MicroDrillComposer",
            20,
            4,
            1.0,
            93.8,
            "MicroDrillComposerShardRebalance_error_pattern_retry_Probe_018"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_019",
            "fatigue_load_cap_lockcontention",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "RealTimeAds_MicroDrillComposer",
            38,
            5,
            1.15,
            90.8,
            "MicroDrillComposerLockContention_fatigue_load_cap_Probe_019"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_020",
            "warmup_ramp_invariantaudit",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "DistributedKV_MicroDrillComposer",
            70,
            1,
            1.3,
            86.1,
            "MicroDrillComposerInvariantAudit_warmup_ramp_Probe_020"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_021",
            "twenty_min_sprint_failoverdrill",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "CloudInfra_MicroDrillComposer",
            108,
            2,
            1.45,
            91.2,
            "MicroDrillComposerFailoverDrill_twenty_min_sprint_Probe_021"
        ));
        return batch;
    }

    private static List<MicroDrillComposerScenarioSpec> loadPhaseTwoEntries() {
        List<MicroDrillComposerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_022",
            "mixed_interleave_lockcontention",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "FinTechLedger_MicroDrillComposer",
            215,
            3,
            1.6,
            78.0,
            "MicroDrillComposerLockContention_mixed_interleave_Probe_022"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_023",
            "error_pattern_retry_invariantaudit",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "EdgeSecurity_MicroDrillComposer",
            45,
            4,
            1.75,
            96.0,
            "MicroDrillComposerInvariantAudit_error_pattern_retry_Probe_023"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_024",
            "fatigue_load_cap_failoverdrill",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "CorePlatform_MicroDrillComposer",
            63,
            5,
            1.9,
            93.6,
            "MicroDrillComposerFailoverDrill_fatigue_load_cap_Probe_024"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_025",
            "warmup_ramp_productiontrace",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "AutonomousML_MicroDrillComposer",
            95,
            1,
            2.05,
            88.9,
            "MicroDrillComposerProductionTrace_warmup_ramp_Probe_025"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_026",
            "twenty_min_sprint_baseline",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "StreamIngest_MicroDrillComposer",
            133,
            2,
            2.2,
            84.2,
            "MicroDrillComposerBaseline_twenty_min_sprint_Probe_026"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_027",
            "mixed_interleave_streamingload",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "FinTechLedger_MicroDrillComposer",
            175,
            3,
            1.0,
            78.3,
            "MicroDrillComposerStreamingLoad_mixed_interleave_Probe_027"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_028",
            "error_pattern_retry_scaleout",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "EdgeSecurity_MicroDrillComposer",
            245,
            4,
            1.15,
            79.4,
            "MicroDrillComposerScaleOut_error_pattern_retry_Probe_028"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_029",
            "fatigue_load_cap_latencybudget",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "CorePlatform_MicroDrillComposer",
            75,
            5,
            1.3,
            96.0,
            "MicroDrillComposerLatencyBudget_fatigue_load_cap_Probe_029"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_030",
            "warmup_ramp_memoryceiling",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "AutonomousML_MicroDrillComposer",
            93,
            1,
            1.45,
            95.0,
            "MicroDrillComposerMemoryCeiling_warmup_ramp_Probe_030"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_031",
            "twenty_min_sprint_regressioncheck",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "StreamIngest_MicroDrillComposer",
            125,
            2,
            1.6,
            90.3,
            "MicroDrillComposerRegressionCheck_twenty_min_sprint_Probe_031"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_032",
            "mixed_interleave_zerodowntime",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "FinTechLedger_MicroDrillComposer",
            163,
            3,
            1.75,
            85.6,
            "MicroDrillComposerZeroDowntime_mixed_interleave_Probe_032"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_033",
            "error_pattern_retry_staffreview",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "EdgeSecurity_MicroDrillComposer",
            205,
            4,
            1.9,
            79.7,
            "MicroDrillComposerStaffReview_error_pattern_retry_Probe_033"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_034",
            "fatigue_load_cap_edgeboundary",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "CorePlatform_MicroDrillComposer",
            190,
            5,
            2.05,
            71.0,
            "MicroDrillComposerEdgeBoundary_fatigue_load_cap_Probe_034"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_035",
            "warmup_ramp_faultrecovery",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "AutonomousML_MicroDrillComposer",
            20,
            1,
            2.2,
            96.0,
            "MicroDrillComposerFaultRecovery_warmup_ramp_Probe_035"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_036",
            "twenty_min_sprint_shardrebalance",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "StreamIngest_MicroDrillComposer",
            38,
            2,
            1.0,
            96.0,
            "MicroDrillComposerShardRebalance_twenty_min_sprint_Probe_036"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_037",
            "mixed_interleave_lockcontention",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "FinTechLedger_MicroDrillComposer",
            70,
            3,
            1.15,
            91.7,
            "MicroDrillComposerLockContention_mixed_interleave_Probe_037"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_038",
            "error_pattern_retry_invariantaudit",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "EdgeSecurity_MicroDrillComposer",
            108,
            4,
            1.3,
            87.0,
            "MicroDrillComposerInvariantAudit_error_pattern_retry_Probe_038"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_039",
            "fatigue_load_cap_failoverdrill",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "CorePlatform_MicroDrillComposer",
            150,
            5,
            1.45,
            81.1,
            "MicroDrillComposerFailoverDrill_fatigue_load_cap_Probe_039"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_040",
            "warmup_ramp_productiontrace",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "AutonomousML_MicroDrillComposer",
            220,
            1,
            1.6,
            72.4,
            "MicroDrillComposerProductionTrace_warmup_ramp_Probe_040"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_041",
            "twenty_min_sprint_baseline",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "StreamIngest_MicroDrillComposer",
            50,
            2,
            1.75,
            91.0,
            "MicroDrillComposerBaseline_twenty_min_sprint_Probe_041"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_042",
            "mixed_interleave_streamingload",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "FinTechLedger_MicroDrillComposer",
            68,
            3,
            1.9,
            96.0,
            "MicroDrillComposerStreamingLoad_mixed_interleave_Probe_042"
        ));
        return batch;
    }

    private static List<MicroDrillComposerScenarioSpec> loadPhaseThreeEntries() {
        List<MicroDrillComposerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_043",
            "error_pattern_retry_productiontrace",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "RealTimeAds_MicroDrillComposer",
            133,
            4,
            2.05,
            89.8,
            "MicroDrillComposerProductionTrace_error_pattern_retry_Probe_043"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_044",
            "fatigue_load_cap_baseline",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "DistributedKV_MicroDrillComposer",
            175,
            5,
            2.2,
            83.9,
            "MicroDrillComposerBaseline_fatigue_load_cap_Probe_044"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_045",
            "warmup_ramp_streamingload",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "CloudInfra_MicroDrillComposer",
            245,
            1,
            1.0,
            75.2,
            "MicroDrillComposerStreamingLoad_warmup_ramp_Probe_045"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_046",
            "twenty_min_sprint_scaleout",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "HyperScaleDB_MicroDrillComposer",
            75,
            2,
            1.15,
            93.8,
            "MicroDrillComposerScaleOut_twenty_min_sprint_Probe_046"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_047",
            "mixed_interleave_latencybudget",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "DevProductivity_MicroDrillComposer",
            93,
            3,
            1.3,
            90.8,
            "MicroDrillComposerLatencyBudget_mixed_interleave_Probe_047"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_048",
            "error_pattern_retry_memoryceiling",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "RealTimeAds_MicroDrillComposer",
            125,
            4,
            1.45,
            86.1,
            "MicroDrillComposerMemoryCeiling_error_pattern_retry_Probe_048"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_049",
            "fatigue_load_cap_regressioncheck",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "DistributedKV_MicroDrillComposer",
            163,
            5,
            1.6,
            91.2,
            "MicroDrillComposerRegressionCheck_fatigue_load_cap_Probe_049"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_050",
            "warmup_ramp_zerodowntime",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "CloudInfra_MicroDrillComposer",
            205,
            1,
            1.75,
            85.3,
            "MicroDrillComposerZeroDowntime_warmup_ramp_Probe_050"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_051",
            "twenty_min_sprint_staffreview",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "HyperScaleDB_MicroDrillComposer",
            190,
            2,
            1.9,
            76.6,
            "MicroDrillComposerStaffReview_twenty_min_sprint_Probe_051"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_052",
            "mixed_interleave_edgeboundary",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "DevProductivity_MicroDrillComposer",
            20,
            3,
            2.05,
            95.2,
            "MicroDrillComposerEdgeBoundary_mixed_interleave_Probe_052"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_053",
            "error_pattern_retry_faultrecovery",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "RealTimeAds_MicroDrillComposer",
            38,
            4,
            2.2,
            92.2,
            "MicroDrillComposerFaultRecovery_error_pattern_retry_Probe_053"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_054",
            "fatigue_load_cap_shardrebalance",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "DistributedKV_MicroDrillComposer",
            70,
            5,
            1.0,
            87.5,
            "MicroDrillComposerShardRebalance_fatigue_load_cap_Probe_054"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_055",
            "warmup_ramp_lockcontention",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "CloudInfra_MicroDrillComposer",
            108,
            1,
            1.15,
            82.8,
            "MicroDrillComposerLockContention_warmup_ramp_Probe_055"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_056",
            "twenty_min_sprint_invariantaudit",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "HyperScaleDB_MicroDrillComposer",
            150,
            2,
            1.3,
            86.7,
            "MicroDrillComposerInvariantAudit_twenty_min_sprint_Probe_056"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_057",
            "mixed_interleave_failoverdrill",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "DevProductivity_MicroDrillComposer",
            220,
            3,
            1.45,
            78.0,
            "MicroDrillComposerFailoverDrill_mixed_interleave_Probe_057"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_058",
            "error_pattern_retry_productiontrace",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "RealTimeAds_MicroDrillComposer",
            50,
            4,
            1.6,
            96.0,
            "MicroDrillComposerProductionTrace_error_pattern_retry_Probe_058"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_059",
            "fatigue_load_cap_baseline",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "DistributedKV_MicroDrillComposer",
            68,
            5,
            1.75,
            93.6,
            "MicroDrillComposerBaseline_fatigue_load_cap_Probe_059"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_060",
            "warmup_ramp_streamingload",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "CloudInfra_MicroDrillComposer",
            100,
            1,
            1.9,
            88.9,
            "MicroDrillComposerStreamingLoad_warmup_ramp_Probe_060"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_061",
            "twenty_min_sprint_scaleout",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "HyperScaleDB_MicroDrillComposer",
            138,
            2,
            2.05,
            84.2,
            "MicroDrillComposerScaleOut_twenty_min_sprint_Probe_061"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_062",
            "mixed_interleave_latencybudget",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "DevProductivity_MicroDrillComposer",
            180,
            3,
            2.2,
            78.3,
            "MicroDrillComposerLatencyBudget_mixed_interleave_Probe_062"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_063",
            "error_pattern_retry_memoryceiling",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "RealTimeAds_MicroDrillComposer",
            250,
            4,
            1.0,
            79.4,
            "MicroDrillComposerMemoryCeiling_error_pattern_retry_Probe_063"
        ));
        return batch;
    }

    private static List<MicroDrillComposerScenarioSpec> loadPhaseFourEntries() {
        List<MicroDrillComposerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_064",
            "fatigue_load_cap_scaleout",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "AutonomousML_MicroDrillComposer",
            93,
            5,
            1.15,
            96.0,
            "MicroDrillComposerScaleOut_fatigue_load_cap_Probe_064"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_065",
            "warmup_ramp_latencybudget",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "StreamIngest_MicroDrillComposer",
            125,
            1,
            1.3,
            91.7,
            "MicroDrillComposerLatencyBudget_warmup_ramp_Probe_065"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_066",
            "twenty_min_sprint_memoryceiling",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "FinTechLedger_MicroDrillComposer",
            163,
            2,
            1.45,
            87.0,
            "MicroDrillComposerMemoryCeiling_twenty_min_sprint_Probe_066"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_067",
            "mixed_interleave_regressioncheck",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "EdgeSecurity_MicroDrillComposer",
            205,
            3,
            1.6,
            81.1,
            "MicroDrillComposerRegressionCheck_mixed_interleave_Probe_067"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_068",
            "error_pattern_retry_zerodowntime",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "CorePlatform_MicroDrillComposer",
            190,
            4,
            1.75,
            72.4,
            "MicroDrillComposerZeroDowntime_error_pattern_retry_Probe_068"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_069",
            "fatigue_load_cap_staffreview",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "AutonomousML_MicroDrillComposer",
            20,
            5,
            1.9,
            91.0,
            "MicroDrillComposerStaffReview_fatigue_load_cap_Probe_069"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_070",
            "warmup_ramp_edgeboundary",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "StreamIngest_MicroDrillComposer",
            38,
            1,
            2.05,
            96.0,
            "MicroDrillComposerEdgeBoundary_warmup_ramp_Probe_070"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_071",
            "twenty_min_sprint_faultrecovery",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "FinTechLedger_MicroDrillComposer",
            70,
            2,
            2.2,
            93.1,
            "MicroDrillComposerFaultRecovery_twenty_min_sprint_Probe_071"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_072",
            "mixed_interleave_shardrebalance",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "EdgeSecurity_MicroDrillComposer",
            108,
            3,
            1.0,
            88.4,
            "MicroDrillComposerShardRebalance_mixed_interleave_Probe_072"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_073",
            "error_pattern_retry_lockcontention",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "CorePlatform_MicroDrillComposer",
            150,
            4,
            1.15,
            82.5,
            "MicroDrillComposerLockContention_error_pattern_retry_Probe_073"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_074",
            "fatigue_load_cap_invariantaudit",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "AutonomousML_MicroDrillComposer",
            220,
            5,
            1.3,
            73.8,
            "MicroDrillComposerInvariantAudit_fatigue_load_cap_Probe_074"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_075",
            "warmup_ramp_failoverdrill",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "StreamIngest_MicroDrillComposer",
            50,
            1,
            1.45,
            92.4,
            "MicroDrillComposerFailoverDrill_warmup_ramp_Probe_075"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_076",
            "twenty_min_sprint_productiontrace",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "FinTechLedger_MicroDrillComposer",
            68,
            2,
            1.6,
            89.4,
            "MicroDrillComposerProductionTrace_twenty_min_sprint_Probe_076"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_077",
            "mixed_interleave_baseline",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "EdgeSecurity_MicroDrillComposer",
            100,
            3,
            1.75,
            94.5,
            "MicroDrillComposerBaseline_mixed_interleave_Probe_077"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_078",
            "error_pattern_retry_streamingload",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "CorePlatform_MicroDrillComposer",
            138,
            4,
            1.9,
            89.8,
            "MicroDrillComposerStreamingLoad_error_pattern_retry_Probe_078"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_079",
            "fatigue_load_cap_scaleout",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "AutonomousML_MicroDrillComposer",
            180,
            5,
            2.05,
            83.9,
            "MicroDrillComposerScaleOut_fatigue_load_cap_Probe_079"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_080",
            "warmup_ramp_latencybudget",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "StreamIngest_MicroDrillComposer",
            250,
            1,
            2.2,
            75.2,
            "MicroDrillComposerLatencyBudget_warmup_ramp_Probe_080"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_081",
            "twenty_min_sprint_memoryceiling",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "FinTechLedger_MicroDrillComposer",
            80,
            2,
            1.0,
            93.8,
            "MicroDrillComposerMemoryCeiling_twenty_min_sprint_Probe_081"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_082",
            "mixed_interleave_regressioncheck",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "EdgeSecurity_MicroDrillComposer",
            98,
            3,
            1.15,
            90.8,
            "MicroDrillComposerRegressionCheck_mixed_interleave_Probe_082"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_083",
            "error_pattern_retry_zerodowntime",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "CorePlatform_MicroDrillComposer",
            130,
            4,
            1.3,
            86.1,
            "MicroDrillComposerZeroDowntime_error_pattern_retry_Probe_083"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_084",
            "fatigue_load_cap_staffreview",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "AutonomousML_MicroDrillComposer",
            168,
            5,
            1.45,
            91.2,
            "MicroDrillComposerStaffReview_fatigue_load_cap_Probe_084"
        ));
        return batch;
    }

    private static List<MicroDrillComposerScenarioSpec> loadPhaseFiveEntries() {
        List<MicroDrillComposerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_085",
            "warmup_ramp_regressioncheck",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "HyperScaleDB_MicroDrillComposer",
            190,
            1,
            1.6,
            78.0,
            "MicroDrillComposerRegressionCheck_warmup_ramp_Probe_085"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_086",
            "twenty_min_sprint_zerodowntime",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "DevProductivity_MicroDrillComposer",
            20,
            2,
            1.75,
            96.0,
            "MicroDrillComposerZeroDowntime_twenty_min_sprint_Probe_086"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_087",
            "mixed_interleave_staffreview",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "RealTimeAds_MicroDrillComposer",
            38,
            3,
            1.9,
            93.6,
            "MicroDrillComposerStaffReview_mixed_interleave_Probe_087"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_088",
            "error_pattern_retry_edgeboundary",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "DistributedKV_MicroDrillComposer",
            70,
            4,
            2.05,
            88.9,
            "MicroDrillComposerEdgeBoundary_error_pattern_retry_Probe_088"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_089",
            "fatigue_load_cap_faultrecovery",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "CloudInfra_MicroDrillComposer",
            108,
            5,
            2.2,
            84.2,
            "MicroDrillComposerFaultRecovery_fatigue_load_cap_Probe_089"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_090",
            "warmup_ramp_shardrebalance",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "HyperScaleDB_MicroDrillComposer",
            150,
            1,
            1.0,
            78.3,
            "MicroDrillComposerShardRebalance_warmup_ramp_Probe_090"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_091",
            "twenty_min_sprint_lockcontention",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "DevProductivity_MicroDrillComposer",
            220,
            2,
            1.15,
            79.4,
            "MicroDrillComposerLockContention_twenty_min_sprint_Probe_091"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_092",
            "mixed_interleave_invariantaudit",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "RealTimeAds_MicroDrillComposer",
            50,
            3,
            1.3,
            96.0,
            "MicroDrillComposerInvariantAudit_mixed_interleave_Probe_092"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_093",
            "error_pattern_retry_failoverdrill",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "DistributedKV_MicroDrillComposer",
            68,
            4,
            1.45,
            95.0,
            "MicroDrillComposerFailoverDrill_error_pattern_retry_Probe_093"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_094",
            "fatigue_load_cap_productiontrace",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "CloudInfra_MicroDrillComposer",
            100,
            5,
            1.6,
            90.3,
            "MicroDrillComposerProductionTrace_fatigue_load_cap_Probe_094"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_095",
            "warmup_ramp_baseline",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "HyperScaleDB_MicroDrillComposer",
            138,
            1,
            1.75,
            85.6,
            "MicroDrillComposerBaseline_warmup_ramp_Probe_095"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_096",
            "twenty_min_sprint_streamingload",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "DevProductivity_MicroDrillComposer",
            180,
            2,
            1.9,
            79.7,
            "MicroDrillComposerStreamingLoad_twenty_min_sprint_Probe_096"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_097",
            "mixed_interleave_scaleout",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "RealTimeAds_MicroDrillComposer",
            250,
            3,
            2.05,
            71.0,
            "MicroDrillComposerScaleOut_mixed_interleave_Probe_097"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_098",
            "error_pattern_retry_latencybudget",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "DistributedKV_MicroDrillComposer",
            80,
            4,
            2.2,
            96.0,
            "MicroDrillComposerLatencyBudget_error_pattern_retry_Probe_098"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_099",
            "fatigue_load_cap_memoryceiling",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "CloudInfra_MicroDrillComposer",
            98,
            5,
            1.0,
            96.0,
            "MicroDrillComposerMemoryCeiling_fatigue_load_cap_Probe_099"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_100",
            "warmup_ramp_regressioncheck",
            "O_N_LINEAR_MICRODRILLCOMPOSER",
            "HyperScaleDB_MicroDrillComposer",
            130,
            1,
            1.15,
            91.7,
            "MicroDrillComposerRegressionCheck_warmup_ramp_Probe_100"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_twenty_min_sprint_101",
            "twenty_min_sprint_zerodowntime",
            "O_N_LOG_N_MICRODRILLCOMPOSER",
            "DevProductivity_MicroDrillComposer",
            168,
            2,
            1.3,
            87.0,
            "MicroDrillComposerZeroDowntime_twenty_min_sprint_Probe_101"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_mixed_interleave_102",
            "mixed_interleave_staffreview",
            "O_N_SQRT_N_MICRODRILLCOMPOSER",
            "RealTimeAds_MicroDrillComposer",
            125,
            3,
            1.45,
            81.1,
            "MicroDrillComposerStaffReview_mixed_interleave_Probe_102"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_error_pattern_retry_103",
            "error_pattern_retry_edgeboundary",
            "O_N_2_QUAD_MICRODRILLCOMPOSER",
            "DistributedKV_MicroDrillComposer",
            195,
            4,
            1.6,
            72.4,
            "MicroDrillComposerEdgeBoundary_error_pattern_retry_Probe_103"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_fatigue_load_cap_104",
            "fatigue_load_cap_faultrecovery",
            "O_1_CONST_MICRODRILLCOMPOSER",
            "CloudInfra_MicroDrillComposer",
            25,
            5,
            1.75,
            91.0,
            "MicroDrillComposerFaultRecovery_fatigue_load_cap_Probe_104"
        ));
        batch.add(new MicroDrillComposerScenarioSpec(
            "micro_drill_composer_warmup_ramp_105",
            "warmup_ramp_shardrebalance",
            "O_LOG_N_MICRODRILLCOMPOSER",
            "HyperScaleDB_MicroDrillComposer",
            43,
            1,
            1.9,
            96.0,
            "MicroDrillComposerShardRebalance_warmup_ramp_Probe_105"
        ));
        return batch;
    }

    public double computeMicroDrillComposerTwentyMinSprintMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MicroDrillComposer.twenty_min_sprint");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMicroDrillComposerMixedInterleaveMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MicroDrillComposer.mixed_interleave");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMicroDrillComposerErrorPatternRetryMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MicroDrillComposer.error_pattern_retry");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMicroDrillComposerFatigueLoadCapMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MicroDrillComposer.fatigue_load_cap");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMicroDrillComposerWarmupRampMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MicroDrillComposer.warmup_ramp");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
