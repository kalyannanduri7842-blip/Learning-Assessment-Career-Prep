package com.skillforge.curriculum.jvmtuning;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ClassloaderJfrProfileCurriculumModule {

    public record ClassloaderJfrProfileScenarioSpec(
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

    public record ClassloaderJfrProfileEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<ClassloaderJfrProfileScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, ClassloaderJfrProfileScenarioSpec> registryIndex = new LinkedHashMap<>();

    public ClassloaderJfrProfileCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<ClassloaderJfrProfileScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public ClassloaderJfrProfileEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<ClassloaderJfrProfileScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new ClassloaderJfrProfileEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<ClassloaderJfrProfileScenarioSpec> loadPhaseOneEntries() {
        List<ClassloaderJfrProfileScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_001",
            "flamegraph_cpu_hot_edgeboundary",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "CloudInfra_ClassloaderJfrProfile",
            33,
            2,
            1.15,
            96.0,
            "ClassloaderJfrProfileEdgeBoundary_flamegraph_cpu_hot_Probe_001"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_002",
            "tlab_waste_rate_faultrecovery",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "HyperScaleDB_ClassloaderJfrProfile",
            65,
            3,
            1.3,
            91.7,
            "ClassloaderJfrProfileFaultRecovery_tlab_waste_rate_Probe_002"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_003",
            "safepoint_tts_time_shardrebalance",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "DevProductivity_ClassloaderJfrProfile",
            103,
            4,
            1.45,
            87.0,
            "ClassloaderJfrProfileShardRebalance_safepoint_tts_time_Probe_003"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_004",
            "weak_ref_cleaner_lockcontention",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "RealTimeAds_ClassloaderJfrProfile",
            145,
            5,
            1.6,
            81.1,
            "ClassloaderJfrProfileLockContention_weak_ref_cleaner_Probe_004"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_005",
            "jfr_event_stream_invariantaudit",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "DistributedKV_ClassloaderJfrProfile",
            215,
            1,
            1.75,
            72.4,
            "ClassloaderJfrProfileInvariantAudit_jfr_event_stream_Probe_005"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_006",
            "flamegraph_cpu_hot_failoverdrill",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "CloudInfra_ClassloaderJfrProfile",
            45,
            2,
            1.9,
            91.0,
            "ClassloaderJfrProfileFailoverDrill_flamegraph_cpu_hot_Probe_006"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_007",
            "tlab_waste_rate_productiontrace",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "HyperScaleDB_ClassloaderJfrProfile",
            63,
            3,
            2.05,
            96.0,
            "ClassloaderJfrProfileProductionTrace_tlab_waste_rate_Probe_007"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_008",
            "safepoint_tts_time_baseline",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "DevProductivity_ClassloaderJfrProfile",
            95,
            4,
            2.2,
            93.1,
            "ClassloaderJfrProfileBaseline_safepoint_tts_time_Probe_008"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_009",
            "weak_ref_cleaner_streamingload",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "RealTimeAds_ClassloaderJfrProfile",
            133,
            5,
            1.0,
            88.4,
            "ClassloaderJfrProfileStreamingLoad_weak_ref_cleaner_Probe_009"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_010",
            "jfr_event_stream_scaleout",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "DistributedKV_ClassloaderJfrProfile",
            175,
            1,
            1.15,
            82.5,
            "ClassloaderJfrProfileScaleOut_jfr_event_stream_Probe_010"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_011",
            "flamegraph_cpu_hot_latencybudget",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "CloudInfra_ClassloaderJfrProfile",
            245,
            2,
            1.3,
            73.8,
            "ClassloaderJfrProfileLatencyBudget_flamegraph_cpu_hot_Probe_011"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_012",
            "tlab_waste_rate_memoryceiling",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "HyperScaleDB_ClassloaderJfrProfile",
            75,
            3,
            1.45,
            92.4,
            "ClassloaderJfrProfileMemoryCeiling_tlab_waste_rate_Probe_012"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_013",
            "safepoint_tts_time_regressioncheck",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "DevProductivity_ClassloaderJfrProfile",
            93,
            4,
            1.6,
            89.4,
            "ClassloaderJfrProfileRegressionCheck_safepoint_tts_time_Probe_013"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_014",
            "weak_ref_cleaner_zerodowntime",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "RealTimeAds_ClassloaderJfrProfile",
            125,
            5,
            1.75,
            94.5,
            "ClassloaderJfrProfileZeroDowntime_weak_ref_cleaner_Probe_014"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_015",
            "jfr_event_stream_staffreview",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "DistributedKV_ClassloaderJfrProfile",
            163,
            1,
            1.9,
            89.8,
            "ClassloaderJfrProfileStaffReview_jfr_event_stream_Probe_015"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_016",
            "flamegraph_cpu_hot_edgeboundary",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "CloudInfra_ClassloaderJfrProfile",
            205,
            2,
            2.05,
            83.9,
            "ClassloaderJfrProfileEdgeBoundary_flamegraph_cpu_hot_Probe_016"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_017",
            "tlab_waste_rate_faultrecovery",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "HyperScaleDB_ClassloaderJfrProfile",
            190,
            3,
            2.2,
            75.2,
            "ClassloaderJfrProfileFaultRecovery_tlab_waste_rate_Probe_017"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_018",
            "safepoint_tts_time_shardrebalance",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "DevProductivity_ClassloaderJfrProfile",
            20,
            4,
            1.0,
            93.8,
            "ClassloaderJfrProfileShardRebalance_safepoint_tts_time_Probe_018"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_019",
            "weak_ref_cleaner_lockcontention",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "RealTimeAds_ClassloaderJfrProfile",
            38,
            5,
            1.15,
            90.8,
            "ClassloaderJfrProfileLockContention_weak_ref_cleaner_Probe_019"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_020",
            "jfr_event_stream_invariantaudit",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "DistributedKV_ClassloaderJfrProfile",
            70,
            1,
            1.3,
            86.1,
            "ClassloaderJfrProfileInvariantAudit_jfr_event_stream_Probe_020"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_021",
            "flamegraph_cpu_hot_failoverdrill",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "CloudInfra_ClassloaderJfrProfile",
            108,
            2,
            1.45,
            91.2,
            "ClassloaderJfrProfileFailoverDrill_flamegraph_cpu_hot_Probe_021"
        ));
        return batch;
    }

    private static List<ClassloaderJfrProfileScenarioSpec> loadPhaseTwoEntries() {
        List<ClassloaderJfrProfileScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_022",
            "tlab_waste_rate_lockcontention",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "FinTechLedger_ClassloaderJfrProfile",
            215,
            3,
            1.6,
            78.0,
            "ClassloaderJfrProfileLockContention_tlab_waste_rate_Probe_022"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_023",
            "safepoint_tts_time_invariantaudit",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "EdgeSecurity_ClassloaderJfrProfile",
            45,
            4,
            1.75,
            96.0,
            "ClassloaderJfrProfileInvariantAudit_safepoint_tts_time_Probe_023"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_024",
            "weak_ref_cleaner_failoverdrill",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "CorePlatform_ClassloaderJfrProfile",
            63,
            5,
            1.9,
            93.6,
            "ClassloaderJfrProfileFailoverDrill_weak_ref_cleaner_Probe_024"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_025",
            "jfr_event_stream_productiontrace",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "AutonomousML_ClassloaderJfrProfile",
            95,
            1,
            2.05,
            88.9,
            "ClassloaderJfrProfileProductionTrace_jfr_event_stream_Probe_025"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_026",
            "flamegraph_cpu_hot_baseline",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "StreamIngest_ClassloaderJfrProfile",
            133,
            2,
            2.2,
            84.2,
            "ClassloaderJfrProfileBaseline_flamegraph_cpu_hot_Probe_026"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_027",
            "tlab_waste_rate_streamingload",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "FinTechLedger_ClassloaderJfrProfile",
            175,
            3,
            1.0,
            78.3,
            "ClassloaderJfrProfileStreamingLoad_tlab_waste_rate_Probe_027"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_028",
            "safepoint_tts_time_scaleout",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "EdgeSecurity_ClassloaderJfrProfile",
            245,
            4,
            1.15,
            79.4,
            "ClassloaderJfrProfileScaleOut_safepoint_tts_time_Probe_028"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_029",
            "weak_ref_cleaner_latencybudget",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "CorePlatform_ClassloaderJfrProfile",
            75,
            5,
            1.3,
            96.0,
            "ClassloaderJfrProfileLatencyBudget_weak_ref_cleaner_Probe_029"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_030",
            "jfr_event_stream_memoryceiling",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "AutonomousML_ClassloaderJfrProfile",
            93,
            1,
            1.45,
            95.0,
            "ClassloaderJfrProfileMemoryCeiling_jfr_event_stream_Probe_030"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_031",
            "flamegraph_cpu_hot_regressioncheck",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "StreamIngest_ClassloaderJfrProfile",
            125,
            2,
            1.6,
            90.3,
            "ClassloaderJfrProfileRegressionCheck_flamegraph_cpu_hot_Probe_031"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_032",
            "tlab_waste_rate_zerodowntime",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "FinTechLedger_ClassloaderJfrProfile",
            163,
            3,
            1.75,
            85.6,
            "ClassloaderJfrProfileZeroDowntime_tlab_waste_rate_Probe_032"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_033",
            "safepoint_tts_time_staffreview",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "EdgeSecurity_ClassloaderJfrProfile",
            205,
            4,
            1.9,
            79.7,
            "ClassloaderJfrProfileStaffReview_safepoint_tts_time_Probe_033"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_034",
            "weak_ref_cleaner_edgeboundary",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "CorePlatform_ClassloaderJfrProfile",
            190,
            5,
            2.05,
            71.0,
            "ClassloaderJfrProfileEdgeBoundary_weak_ref_cleaner_Probe_034"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_035",
            "jfr_event_stream_faultrecovery",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "AutonomousML_ClassloaderJfrProfile",
            20,
            1,
            2.2,
            96.0,
            "ClassloaderJfrProfileFaultRecovery_jfr_event_stream_Probe_035"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_036",
            "flamegraph_cpu_hot_shardrebalance",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "StreamIngest_ClassloaderJfrProfile",
            38,
            2,
            1.0,
            96.0,
            "ClassloaderJfrProfileShardRebalance_flamegraph_cpu_hot_Probe_036"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_037",
            "tlab_waste_rate_lockcontention",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "FinTechLedger_ClassloaderJfrProfile",
            70,
            3,
            1.15,
            91.7,
            "ClassloaderJfrProfileLockContention_tlab_waste_rate_Probe_037"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_038",
            "safepoint_tts_time_invariantaudit",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "EdgeSecurity_ClassloaderJfrProfile",
            108,
            4,
            1.3,
            87.0,
            "ClassloaderJfrProfileInvariantAudit_safepoint_tts_time_Probe_038"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_039",
            "weak_ref_cleaner_failoverdrill",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "CorePlatform_ClassloaderJfrProfile",
            150,
            5,
            1.45,
            81.1,
            "ClassloaderJfrProfileFailoverDrill_weak_ref_cleaner_Probe_039"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_040",
            "jfr_event_stream_productiontrace",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "AutonomousML_ClassloaderJfrProfile",
            220,
            1,
            1.6,
            72.4,
            "ClassloaderJfrProfileProductionTrace_jfr_event_stream_Probe_040"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_041",
            "flamegraph_cpu_hot_baseline",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "StreamIngest_ClassloaderJfrProfile",
            50,
            2,
            1.75,
            91.0,
            "ClassloaderJfrProfileBaseline_flamegraph_cpu_hot_Probe_041"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_042",
            "tlab_waste_rate_streamingload",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "FinTechLedger_ClassloaderJfrProfile",
            68,
            3,
            1.9,
            96.0,
            "ClassloaderJfrProfileStreamingLoad_tlab_waste_rate_Probe_042"
        ));
        return batch;
    }

    private static List<ClassloaderJfrProfileScenarioSpec> loadPhaseThreeEntries() {
        List<ClassloaderJfrProfileScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_043",
            "safepoint_tts_time_productiontrace",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "RealTimeAds_ClassloaderJfrProfile",
            133,
            4,
            2.05,
            89.8,
            "ClassloaderJfrProfileProductionTrace_safepoint_tts_time_Probe_043"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_044",
            "weak_ref_cleaner_baseline",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "DistributedKV_ClassloaderJfrProfile",
            175,
            5,
            2.2,
            83.9,
            "ClassloaderJfrProfileBaseline_weak_ref_cleaner_Probe_044"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_045",
            "jfr_event_stream_streamingload",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "CloudInfra_ClassloaderJfrProfile",
            245,
            1,
            1.0,
            75.2,
            "ClassloaderJfrProfileStreamingLoad_jfr_event_stream_Probe_045"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_046",
            "flamegraph_cpu_hot_scaleout",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "HyperScaleDB_ClassloaderJfrProfile",
            75,
            2,
            1.15,
            93.8,
            "ClassloaderJfrProfileScaleOut_flamegraph_cpu_hot_Probe_046"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_047",
            "tlab_waste_rate_latencybudget",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "DevProductivity_ClassloaderJfrProfile",
            93,
            3,
            1.3,
            90.8,
            "ClassloaderJfrProfileLatencyBudget_tlab_waste_rate_Probe_047"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_048",
            "safepoint_tts_time_memoryceiling",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "RealTimeAds_ClassloaderJfrProfile",
            125,
            4,
            1.45,
            86.1,
            "ClassloaderJfrProfileMemoryCeiling_safepoint_tts_time_Probe_048"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_049",
            "weak_ref_cleaner_regressioncheck",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "DistributedKV_ClassloaderJfrProfile",
            163,
            5,
            1.6,
            91.2,
            "ClassloaderJfrProfileRegressionCheck_weak_ref_cleaner_Probe_049"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_050",
            "jfr_event_stream_zerodowntime",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "CloudInfra_ClassloaderJfrProfile",
            205,
            1,
            1.75,
            85.3,
            "ClassloaderJfrProfileZeroDowntime_jfr_event_stream_Probe_050"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_051",
            "flamegraph_cpu_hot_staffreview",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "HyperScaleDB_ClassloaderJfrProfile",
            190,
            2,
            1.9,
            76.6,
            "ClassloaderJfrProfileStaffReview_flamegraph_cpu_hot_Probe_051"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_052",
            "tlab_waste_rate_edgeboundary",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "DevProductivity_ClassloaderJfrProfile",
            20,
            3,
            2.05,
            95.2,
            "ClassloaderJfrProfileEdgeBoundary_tlab_waste_rate_Probe_052"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_053",
            "safepoint_tts_time_faultrecovery",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "RealTimeAds_ClassloaderJfrProfile",
            38,
            4,
            2.2,
            92.2,
            "ClassloaderJfrProfileFaultRecovery_safepoint_tts_time_Probe_053"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_054",
            "weak_ref_cleaner_shardrebalance",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "DistributedKV_ClassloaderJfrProfile",
            70,
            5,
            1.0,
            87.5,
            "ClassloaderJfrProfileShardRebalance_weak_ref_cleaner_Probe_054"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_055",
            "jfr_event_stream_lockcontention",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "CloudInfra_ClassloaderJfrProfile",
            108,
            1,
            1.15,
            82.8,
            "ClassloaderJfrProfileLockContention_jfr_event_stream_Probe_055"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_056",
            "flamegraph_cpu_hot_invariantaudit",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "HyperScaleDB_ClassloaderJfrProfile",
            150,
            2,
            1.3,
            86.7,
            "ClassloaderJfrProfileInvariantAudit_flamegraph_cpu_hot_Probe_056"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_057",
            "tlab_waste_rate_failoverdrill",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "DevProductivity_ClassloaderJfrProfile",
            220,
            3,
            1.45,
            78.0,
            "ClassloaderJfrProfileFailoverDrill_tlab_waste_rate_Probe_057"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_058",
            "safepoint_tts_time_productiontrace",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "RealTimeAds_ClassloaderJfrProfile",
            50,
            4,
            1.6,
            96.0,
            "ClassloaderJfrProfileProductionTrace_safepoint_tts_time_Probe_058"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_059",
            "weak_ref_cleaner_baseline",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "DistributedKV_ClassloaderJfrProfile",
            68,
            5,
            1.75,
            93.6,
            "ClassloaderJfrProfileBaseline_weak_ref_cleaner_Probe_059"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_060",
            "jfr_event_stream_streamingload",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "CloudInfra_ClassloaderJfrProfile",
            100,
            1,
            1.9,
            88.9,
            "ClassloaderJfrProfileStreamingLoad_jfr_event_stream_Probe_060"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_061",
            "flamegraph_cpu_hot_scaleout",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "HyperScaleDB_ClassloaderJfrProfile",
            138,
            2,
            2.05,
            84.2,
            "ClassloaderJfrProfileScaleOut_flamegraph_cpu_hot_Probe_061"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_062",
            "tlab_waste_rate_latencybudget",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "DevProductivity_ClassloaderJfrProfile",
            180,
            3,
            2.2,
            78.3,
            "ClassloaderJfrProfileLatencyBudget_tlab_waste_rate_Probe_062"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_063",
            "safepoint_tts_time_memoryceiling",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "RealTimeAds_ClassloaderJfrProfile",
            250,
            4,
            1.0,
            79.4,
            "ClassloaderJfrProfileMemoryCeiling_safepoint_tts_time_Probe_063"
        ));
        return batch;
    }

    private static List<ClassloaderJfrProfileScenarioSpec> loadPhaseFourEntries() {
        List<ClassloaderJfrProfileScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_064",
            "weak_ref_cleaner_scaleout",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "AutonomousML_ClassloaderJfrProfile",
            93,
            5,
            1.15,
            96.0,
            "ClassloaderJfrProfileScaleOut_weak_ref_cleaner_Probe_064"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_065",
            "jfr_event_stream_latencybudget",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "StreamIngest_ClassloaderJfrProfile",
            125,
            1,
            1.3,
            91.7,
            "ClassloaderJfrProfileLatencyBudget_jfr_event_stream_Probe_065"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_066",
            "flamegraph_cpu_hot_memoryceiling",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "FinTechLedger_ClassloaderJfrProfile",
            163,
            2,
            1.45,
            87.0,
            "ClassloaderJfrProfileMemoryCeiling_flamegraph_cpu_hot_Probe_066"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_067",
            "tlab_waste_rate_regressioncheck",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "EdgeSecurity_ClassloaderJfrProfile",
            205,
            3,
            1.6,
            81.1,
            "ClassloaderJfrProfileRegressionCheck_tlab_waste_rate_Probe_067"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_068",
            "safepoint_tts_time_zerodowntime",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "CorePlatform_ClassloaderJfrProfile",
            190,
            4,
            1.75,
            72.4,
            "ClassloaderJfrProfileZeroDowntime_safepoint_tts_time_Probe_068"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_069",
            "weak_ref_cleaner_staffreview",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "AutonomousML_ClassloaderJfrProfile",
            20,
            5,
            1.9,
            91.0,
            "ClassloaderJfrProfileStaffReview_weak_ref_cleaner_Probe_069"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_070",
            "jfr_event_stream_edgeboundary",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "StreamIngest_ClassloaderJfrProfile",
            38,
            1,
            2.05,
            96.0,
            "ClassloaderJfrProfileEdgeBoundary_jfr_event_stream_Probe_070"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_071",
            "flamegraph_cpu_hot_faultrecovery",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "FinTechLedger_ClassloaderJfrProfile",
            70,
            2,
            2.2,
            93.1,
            "ClassloaderJfrProfileFaultRecovery_flamegraph_cpu_hot_Probe_071"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_072",
            "tlab_waste_rate_shardrebalance",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "EdgeSecurity_ClassloaderJfrProfile",
            108,
            3,
            1.0,
            88.4,
            "ClassloaderJfrProfileShardRebalance_tlab_waste_rate_Probe_072"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_073",
            "safepoint_tts_time_lockcontention",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "CorePlatform_ClassloaderJfrProfile",
            150,
            4,
            1.15,
            82.5,
            "ClassloaderJfrProfileLockContention_safepoint_tts_time_Probe_073"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_074",
            "weak_ref_cleaner_invariantaudit",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "AutonomousML_ClassloaderJfrProfile",
            220,
            5,
            1.3,
            73.8,
            "ClassloaderJfrProfileInvariantAudit_weak_ref_cleaner_Probe_074"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_075",
            "jfr_event_stream_failoverdrill",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "StreamIngest_ClassloaderJfrProfile",
            50,
            1,
            1.45,
            92.4,
            "ClassloaderJfrProfileFailoverDrill_jfr_event_stream_Probe_075"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_076",
            "flamegraph_cpu_hot_productiontrace",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "FinTechLedger_ClassloaderJfrProfile",
            68,
            2,
            1.6,
            89.4,
            "ClassloaderJfrProfileProductionTrace_flamegraph_cpu_hot_Probe_076"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_077",
            "tlab_waste_rate_baseline",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "EdgeSecurity_ClassloaderJfrProfile",
            100,
            3,
            1.75,
            94.5,
            "ClassloaderJfrProfileBaseline_tlab_waste_rate_Probe_077"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_078",
            "safepoint_tts_time_streamingload",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "CorePlatform_ClassloaderJfrProfile",
            138,
            4,
            1.9,
            89.8,
            "ClassloaderJfrProfileStreamingLoad_safepoint_tts_time_Probe_078"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_079",
            "weak_ref_cleaner_scaleout",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "AutonomousML_ClassloaderJfrProfile",
            180,
            5,
            2.05,
            83.9,
            "ClassloaderJfrProfileScaleOut_weak_ref_cleaner_Probe_079"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_080",
            "jfr_event_stream_latencybudget",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "StreamIngest_ClassloaderJfrProfile",
            250,
            1,
            2.2,
            75.2,
            "ClassloaderJfrProfileLatencyBudget_jfr_event_stream_Probe_080"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_081",
            "flamegraph_cpu_hot_memoryceiling",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "FinTechLedger_ClassloaderJfrProfile",
            80,
            2,
            1.0,
            93.8,
            "ClassloaderJfrProfileMemoryCeiling_flamegraph_cpu_hot_Probe_081"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_082",
            "tlab_waste_rate_regressioncheck",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "EdgeSecurity_ClassloaderJfrProfile",
            98,
            3,
            1.15,
            90.8,
            "ClassloaderJfrProfileRegressionCheck_tlab_waste_rate_Probe_082"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_083",
            "safepoint_tts_time_zerodowntime",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "CorePlatform_ClassloaderJfrProfile",
            130,
            4,
            1.3,
            86.1,
            "ClassloaderJfrProfileZeroDowntime_safepoint_tts_time_Probe_083"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_084",
            "weak_ref_cleaner_staffreview",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "AutonomousML_ClassloaderJfrProfile",
            168,
            5,
            1.45,
            91.2,
            "ClassloaderJfrProfileStaffReview_weak_ref_cleaner_Probe_084"
        ));
        return batch;
    }

    private static List<ClassloaderJfrProfileScenarioSpec> loadPhaseFiveEntries() {
        List<ClassloaderJfrProfileScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_085",
            "jfr_event_stream_regressioncheck",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "HyperScaleDB_ClassloaderJfrProfile",
            190,
            1,
            1.6,
            78.0,
            "ClassloaderJfrProfileRegressionCheck_jfr_event_stream_Probe_085"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_086",
            "flamegraph_cpu_hot_zerodowntime",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "DevProductivity_ClassloaderJfrProfile",
            20,
            2,
            1.75,
            96.0,
            "ClassloaderJfrProfileZeroDowntime_flamegraph_cpu_hot_Probe_086"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_087",
            "tlab_waste_rate_staffreview",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "RealTimeAds_ClassloaderJfrProfile",
            38,
            3,
            1.9,
            93.6,
            "ClassloaderJfrProfileStaffReview_tlab_waste_rate_Probe_087"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_088",
            "safepoint_tts_time_edgeboundary",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "DistributedKV_ClassloaderJfrProfile",
            70,
            4,
            2.05,
            88.9,
            "ClassloaderJfrProfileEdgeBoundary_safepoint_tts_time_Probe_088"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_089",
            "weak_ref_cleaner_faultrecovery",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "CloudInfra_ClassloaderJfrProfile",
            108,
            5,
            2.2,
            84.2,
            "ClassloaderJfrProfileFaultRecovery_weak_ref_cleaner_Probe_089"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_090",
            "jfr_event_stream_shardrebalance",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "HyperScaleDB_ClassloaderJfrProfile",
            150,
            1,
            1.0,
            78.3,
            "ClassloaderJfrProfileShardRebalance_jfr_event_stream_Probe_090"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_091",
            "flamegraph_cpu_hot_lockcontention",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "DevProductivity_ClassloaderJfrProfile",
            220,
            2,
            1.15,
            79.4,
            "ClassloaderJfrProfileLockContention_flamegraph_cpu_hot_Probe_091"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_092",
            "tlab_waste_rate_invariantaudit",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "RealTimeAds_ClassloaderJfrProfile",
            50,
            3,
            1.3,
            96.0,
            "ClassloaderJfrProfileInvariantAudit_tlab_waste_rate_Probe_092"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_093",
            "safepoint_tts_time_failoverdrill",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "DistributedKV_ClassloaderJfrProfile",
            68,
            4,
            1.45,
            95.0,
            "ClassloaderJfrProfileFailoverDrill_safepoint_tts_time_Probe_093"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_094",
            "weak_ref_cleaner_productiontrace",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "CloudInfra_ClassloaderJfrProfile",
            100,
            5,
            1.6,
            90.3,
            "ClassloaderJfrProfileProductionTrace_weak_ref_cleaner_Probe_094"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_095",
            "jfr_event_stream_baseline",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "HyperScaleDB_ClassloaderJfrProfile",
            138,
            1,
            1.75,
            85.6,
            "ClassloaderJfrProfileBaseline_jfr_event_stream_Probe_095"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_096",
            "flamegraph_cpu_hot_streamingload",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "DevProductivity_ClassloaderJfrProfile",
            180,
            2,
            1.9,
            79.7,
            "ClassloaderJfrProfileStreamingLoad_flamegraph_cpu_hot_Probe_096"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_097",
            "tlab_waste_rate_scaleout",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "RealTimeAds_ClassloaderJfrProfile",
            250,
            3,
            2.05,
            71.0,
            "ClassloaderJfrProfileScaleOut_tlab_waste_rate_Probe_097"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_098",
            "safepoint_tts_time_latencybudget",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "DistributedKV_ClassloaderJfrProfile",
            80,
            4,
            2.2,
            96.0,
            "ClassloaderJfrProfileLatencyBudget_safepoint_tts_time_Probe_098"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_099",
            "weak_ref_cleaner_memoryceiling",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "CloudInfra_ClassloaderJfrProfile",
            98,
            5,
            1.0,
            96.0,
            "ClassloaderJfrProfileMemoryCeiling_weak_ref_cleaner_Probe_099"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_100",
            "jfr_event_stream_regressioncheck",
            "O_N_LINEAR_CLASSLOADERJFRPROFILE",
            "HyperScaleDB_ClassloaderJfrProfile",
            130,
            1,
            1.15,
            91.7,
            "ClassloaderJfrProfileRegressionCheck_jfr_event_stream_Probe_100"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_flamegraph_cpu_hot_101",
            "flamegraph_cpu_hot_zerodowntime",
            "O_N_LOG_N_CLASSLOADERJFRPROFILE",
            "DevProductivity_ClassloaderJfrProfile",
            168,
            2,
            1.3,
            87.0,
            "ClassloaderJfrProfileZeroDowntime_flamegraph_cpu_hot_Probe_101"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_tlab_waste_rate_102",
            "tlab_waste_rate_staffreview",
            "O_N_SQRT_N_CLASSLOADERJFRPROFILE",
            "RealTimeAds_ClassloaderJfrProfile",
            125,
            3,
            1.45,
            81.1,
            "ClassloaderJfrProfileStaffReview_tlab_waste_rate_Probe_102"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_safepoint_tts_time_103",
            "safepoint_tts_time_edgeboundary",
            "O_N_2_QUAD_CLASSLOADERJFRPROFILE",
            "DistributedKV_ClassloaderJfrProfile",
            195,
            4,
            1.6,
            72.4,
            "ClassloaderJfrProfileEdgeBoundary_safepoint_tts_time_Probe_103"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_weak_ref_cleaner_104",
            "weak_ref_cleaner_faultrecovery",
            "O_1_CONST_CLASSLOADERJFRPROFILE",
            "CloudInfra_ClassloaderJfrProfile",
            25,
            5,
            1.75,
            91.0,
            "ClassloaderJfrProfileFaultRecovery_weak_ref_cleaner_Probe_104"
        ));
        batch.add(new ClassloaderJfrProfileScenarioSpec(
            "classloader_jit_jfr_jfr_event_stream_105",
            "jfr_event_stream_shardrebalance",
            "O_LOG_N_CLASSLOADERJFRPROFILE",
            "HyperScaleDB_ClassloaderJfrProfile",
            43,
            1,
            1.9,
            96.0,
            "ClassloaderJfrProfileShardRebalance_jfr_event_stream_Probe_105"
        ));
        return batch;
    }

    public double computeClassloaderJfrProfileFlamegraphCpuHotMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ClassloaderJfrProfile.flamegraph_cpu_hot");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeClassloaderJfrProfileTlabWasteRateMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ClassloaderJfrProfile.tlab_waste_rate");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeClassloaderJfrProfileSafepointTtsTimeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ClassloaderJfrProfile.safepoint_tts_time");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeClassloaderJfrProfileWeakRefCleanerMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ClassloaderJfrProfile.weak_ref_cleaner");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeClassloaderJfrProfileJfrEventStreamMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ClassloaderJfrProfile.jfr_event_stream");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
