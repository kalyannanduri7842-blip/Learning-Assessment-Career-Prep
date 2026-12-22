package com.skillforge.curriculum.cloudnative;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class OtelTraceSamplingCurriculumModule {

    public record OtelTraceSamplingScenarioSpec(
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

    public record OtelTraceSamplingEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<OtelTraceSamplingScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, OtelTraceSamplingScenarioSpec> registryIndex = new LinkedHashMap<>();

    public OtelTraceSamplingCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<OtelTraceSamplingScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public OtelTraceSamplingEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<OtelTraceSamplingScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new OtelTraceSamplingEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<OtelTraceSamplingScenarioSpec> loadPhaseOneEntries() {
        List<OtelTraceSamplingScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_001",
            "tail_error_sample_edgeboundary",
            "O_LOG_N_OTELTRACESAMPLING",
            "CloudInfra_OtelTraceSampling",
            33,
            2,
            1.15,
            96.0,
            "OtelTraceSamplingEdgeBoundary_tail_error_sample_Probe_001"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_002",
            "exemplar_histogram_faultrecovery",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "HyperScaleDB_OtelTraceSampling",
            65,
            3,
            1.3,
            91.7,
            "OtelTraceSamplingFaultRecovery_exemplar_histogram_Probe_002"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_003",
            "cardinality_label_shardrebalance",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "DevProductivity_OtelTraceSampling",
            103,
            4,
            1.45,
            87.0,
            "OtelTraceSamplingShardRebalance_cardinality_label_Probe_003"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_004",
            "slo_burn_rate_alert_lockcontention",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "RealTimeAds_OtelTraceSampling",
            145,
            5,
            1.6,
            81.1,
            "OtelTraceSamplingLockContention_slo_burn_rate_alert_Probe_004"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_005",
            "ebpf_profiler_invariantaudit",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "DistributedKV_OtelTraceSampling",
            215,
            1,
            1.75,
            72.4,
            "OtelTraceSamplingInvariantAudit_ebpf_profiler_Probe_005"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_006",
            "tail_error_sample_failoverdrill",
            "O_1_CONST_OTELTRACESAMPLING",
            "CloudInfra_OtelTraceSampling",
            45,
            2,
            1.9,
            91.0,
            "OtelTraceSamplingFailoverDrill_tail_error_sample_Probe_006"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_007",
            "exemplar_histogram_productiontrace",
            "O_LOG_N_OTELTRACESAMPLING",
            "HyperScaleDB_OtelTraceSampling",
            63,
            3,
            2.05,
            96.0,
            "OtelTraceSamplingProductionTrace_exemplar_histogram_Probe_007"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_008",
            "cardinality_label_baseline",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "DevProductivity_OtelTraceSampling",
            95,
            4,
            2.2,
            93.1,
            "OtelTraceSamplingBaseline_cardinality_label_Probe_008"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_009",
            "slo_burn_rate_alert_streamingload",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "RealTimeAds_OtelTraceSampling",
            133,
            5,
            1.0,
            88.4,
            "OtelTraceSamplingStreamingLoad_slo_burn_rate_alert_Probe_009"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_010",
            "ebpf_profiler_scaleout",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "DistributedKV_OtelTraceSampling",
            175,
            1,
            1.15,
            82.5,
            "OtelTraceSamplingScaleOut_ebpf_profiler_Probe_010"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_011",
            "tail_error_sample_latencybudget",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "CloudInfra_OtelTraceSampling",
            245,
            2,
            1.3,
            73.8,
            "OtelTraceSamplingLatencyBudget_tail_error_sample_Probe_011"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_012",
            "exemplar_histogram_memoryceiling",
            "O_1_CONST_OTELTRACESAMPLING",
            "HyperScaleDB_OtelTraceSampling",
            75,
            3,
            1.45,
            92.4,
            "OtelTraceSamplingMemoryCeiling_exemplar_histogram_Probe_012"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_013",
            "cardinality_label_regressioncheck",
            "O_LOG_N_OTELTRACESAMPLING",
            "DevProductivity_OtelTraceSampling",
            93,
            4,
            1.6,
            89.4,
            "OtelTraceSamplingRegressionCheck_cardinality_label_Probe_013"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_014",
            "slo_burn_rate_alert_zerodowntime",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "RealTimeAds_OtelTraceSampling",
            125,
            5,
            1.75,
            94.5,
            "OtelTraceSamplingZeroDowntime_slo_burn_rate_alert_Probe_014"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_015",
            "ebpf_profiler_staffreview",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "DistributedKV_OtelTraceSampling",
            163,
            1,
            1.9,
            89.8,
            "OtelTraceSamplingStaffReview_ebpf_profiler_Probe_015"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_016",
            "tail_error_sample_edgeboundary",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "CloudInfra_OtelTraceSampling",
            205,
            2,
            2.05,
            83.9,
            "OtelTraceSamplingEdgeBoundary_tail_error_sample_Probe_016"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_017",
            "exemplar_histogram_faultrecovery",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "HyperScaleDB_OtelTraceSampling",
            190,
            3,
            2.2,
            75.2,
            "OtelTraceSamplingFaultRecovery_exemplar_histogram_Probe_017"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_018",
            "cardinality_label_shardrebalance",
            "O_1_CONST_OTELTRACESAMPLING",
            "DevProductivity_OtelTraceSampling",
            20,
            4,
            1.0,
            93.8,
            "OtelTraceSamplingShardRebalance_cardinality_label_Probe_018"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_019",
            "slo_burn_rate_alert_lockcontention",
            "O_LOG_N_OTELTRACESAMPLING",
            "RealTimeAds_OtelTraceSampling",
            38,
            5,
            1.15,
            90.8,
            "OtelTraceSamplingLockContention_slo_burn_rate_alert_Probe_019"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_020",
            "ebpf_profiler_invariantaudit",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "DistributedKV_OtelTraceSampling",
            70,
            1,
            1.3,
            86.1,
            "OtelTraceSamplingInvariantAudit_ebpf_profiler_Probe_020"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_021",
            "tail_error_sample_failoverdrill",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "CloudInfra_OtelTraceSampling",
            108,
            2,
            1.45,
            91.2,
            "OtelTraceSamplingFailoverDrill_tail_error_sample_Probe_021"
        ));
        return batch;
    }

    private static List<OtelTraceSamplingScenarioSpec> loadPhaseTwoEntries() {
        List<OtelTraceSamplingScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_022",
            "exemplar_histogram_lockcontention",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "FinTechLedger_OtelTraceSampling",
            215,
            3,
            1.6,
            78.0,
            "OtelTraceSamplingLockContention_exemplar_histogram_Probe_022"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_023",
            "cardinality_label_invariantaudit",
            "O_1_CONST_OTELTRACESAMPLING",
            "EdgeSecurity_OtelTraceSampling",
            45,
            4,
            1.75,
            96.0,
            "OtelTraceSamplingInvariantAudit_cardinality_label_Probe_023"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_024",
            "slo_burn_rate_alert_failoverdrill",
            "O_LOG_N_OTELTRACESAMPLING",
            "CorePlatform_OtelTraceSampling",
            63,
            5,
            1.9,
            93.6,
            "OtelTraceSamplingFailoverDrill_slo_burn_rate_alert_Probe_024"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_025",
            "ebpf_profiler_productiontrace",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "AutonomousML_OtelTraceSampling",
            95,
            1,
            2.05,
            88.9,
            "OtelTraceSamplingProductionTrace_ebpf_profiler_Probe_025"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_026",
            "tail_error_sample_baseline",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "StreamIngest_OtelTraceSampling",
            133,
            2,
            2.2,
            84.2,
            "OtelTraceSamplingBaseline_tail_error_sample_Probe_026"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_027",
            "exemplar_histogram_streamingload",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "FinTechLedger_OtelTraceSampling",
            175,
            3,
            1.0,
            78.3,
            "OtelTraceSamplingStreamingLoad_exemplar_histogram_Probe_027"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_028",
            "cardinality_label_scaleout",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "EdgeSecurity_OtelTraceSampling",
            245,
            4,
            1.15,
            79.4,
            "OtelTraceSamplingScaleOut_cardinality_label_Probe_028"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_029",
            "slo_burn_rate_alert_latencybudget",
            "O_1_CONST_OTELTRACESAMPLING",
            "CorePlatform_OtelTraceSampling",
            75,
            5,
            1.3,
            96.0,
            "OtelTraceSamplingLatencyBudget_slo_burn_rate_alert_Probe_029"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_030",
            "ebpf_profiler_memoryceiling",
            "O_LOG_N_OTELTRACESAMPLING",
            "AutonomousML_OtelTraceSampling",
            93,
            1,
            1.45,
            95.0,
            "OtelTraceSamplingMemoryCeiling_ebpf_profiler_Probe_030"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_031",
            "tail_error_sample_regressioncheck",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "StreamIngest_OtelTraceSampling",
            125,
            2,
            1.6,
            90.3,
            "OtelTraceSamplingRegressionCheck_tail_error_sample_Probe_031"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_032",
            "exemplar_histogram_zerodowntime",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "FinTechLedger_OtelTraceSampling",
            163,
            3,
            1.75,
            85.6,
            "OtelTraceSamplingZeroDowntime_exemplar_histogram_Probe_032"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_033",
            "cardinality_label_staffreview",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "EdgeSecurity_OtelTraceSampling",
            205,
            4,
            1.9,
            79.7,
            "OtelTraceSamplingStaffReview_cardinality_label_Probe_033"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_034",
            "slo_burn_rate_alert_edgeboundary",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "CorePlatform_OtelTraceSampling",
            190,
            5,
            2.05,
            71.0,
            "OtelTraceSamplingEdgeBoundary_slo_burn_rate_alert_Probe_034"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_035",
            "ebpf_profiler_faultrecovery",
            "O_1_CONST_OTELTRACESAMPLING",
            "AutonomousML_OtelTraceSampling",
            20,
            1,
            2.2,
            96.0,
            "OtelTraceSamplingFaultRecovery_ebpf_profiler_Probe_035"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_036",
            "tail_error_sample_shardrebalance",
            "O_LOG_N_OTELTRACESAMPLING",
            "StreamIngest_OtelTraceSampling",
            38,
            2,
            1.0,
            96.0,
            "OtelTraceSamplingShardRebalance_tail_error_sample_Probe_036"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_037",
            "exemplar_histogram_lockcontention",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "FinTechLedger_OtelTraceSampling",
            70,
            3,
            1.15,
            91.7,
            "OtelTraceSamplingLockContention_exemplar_histogram_Probe_037"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_038",
            "cardinality_label_invariantaudit",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "EdgeSecurity_OtelTraceSampling",
            108,
            4,
            1.3,
            87.0,
            "OtelTraceSamplingInvariantAudit_cardinality_label_Probe_038"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_039",
            "slo_burn_rate_alert_failoverdrill",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "CorePlatform_OtelTraceSampling",
            150,
            5,
            1.45,
            81.1,
            "OtelTraceSamplingFailoverDrill_slo_burn_rate_alert_Probe_039"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_040",
            "ebpf_profiler_productiontrace",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "AutonomousML_OtelTraceSampling",
            220,
            1,
            1.6,
            72.4,
            "OtelTraceSamplingProductionTrace_ebpf_profiler_Probe_040"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_041",
            "tail_error_sample_baseline",
            "O_1_CONST_OTELTRACESAMPLING",
            "StreamIngest_OtelTraceSampling",
            50,
            2,
            1.75,
            91.0,
            "OtelTraceSamplingBaseline_tail_error_sample_Probe_041"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_042",
            "exemplar_histogram_streamingload",
            "O_LOG_N_OTELTRACESAMPLING",
            "FinTechLedger_OtelTraceSampling",
            68,
            3,
            1.9,
            96.0,
            "OtelTraceSamplingStreamingLoad_exemplar_histogram_Probe_042"
        ));
        return batch;
    }

    private static List<OtelTraceSamplingScenarioSpec> loadPhaseThreeEntries() {
        List<OtelTraceSamplingScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_043",
            "cardinality_label_productiontrace",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "RealTimeAds_OtelTraceSampling",
            133,
            4,
            2.05,
            89.8,
            "OtelTraceSamplingProductionTrace_cardinality_label_Probe_043"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_044",
            "slo_burn_rate_alert_baseline",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "DistributedKV_OtelTraceSampling",
            175,
            5,
            2.2,
            83.9,
            "OtelTraceSamplingBaseline_slo_burn_rate_alert_Probe_044"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_045",
            "ebpf_profiler_streamingload",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "CloudInfra_OtelTraceSampling",
            245,
            1,
            1.0,
            75.2,
            "OtelTraceSamplingStreamingLoad_ebpf_profiler_Probe_045"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_046",
            "tail_error_sample_scaleout",
            "O_1_CONST_OTELTRACESAMPLING",
            "HyperScaleDB_OtelTraceSampling",
            75,
            2,
            1.15,
            93.8,
            "OtelTraceSamplingScaleOut_tail_error_sample_Probe_046"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_047",
            "exemplar_histogram_latencybudget",
            "O_LOG_N_OTELTRACESAMPLING",
            "DevProductivity_OtelTraceSampling",
            93,
            3,
            1.3,
            90.8,
            "OtelTraceSamplingLatencyBudget_exemplar_histogram_Probe_047"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_048",
            "cardinality_label_memoryceiling",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "RealTimeAds_OtelTraceSampling",
            125,
            4,
            1.45,
            86.1,
            "OtelTraceSamplingMemoryCeiling_cardinality_label_Probe_048"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_049",
            "slo_burn_rate_alert_regressioncheck",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "DistributedKV_OtelTraceSampling",
            163,
            5,
            1.6,
            91.2,
            "OtelTraceSamplingRegressionCheck_slo_burn_rate_alert_Probe_049"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_050",
            "ebpf_profiler_zerodowntime",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "CloudInfra_OtelTraceSampling",
            205,
            1,
            1.75,
            85.3,
            "OtelTraceSamplingZeroDowntime_ebpf_profiler_Probe_050"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_051",
            "tail_error_sample_staffreview",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "HyperScaleDB_OtelTraceSampling",
            190,
            2,
            1.9,
            76.6,
            "OtelTraceSamplingStaffReview_tail_error_sample_Probe_051"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_052",
            "exemplar_histogram_edgeboundary",
            "O_1_CONST_OTELTRACESAMPLING",
            "DevProductivity_OtelTraceSampling",
            20,
            3,
            2.05,
            95.2,
            "OtelTraceSamplingEdgeBoundary_exemplar_histogram_Probe_052"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_053",
            "cardinality_label_faultrecovery",
            "O_LOG_N_OTELTRACESAMPLING",
            "RealTimeAds_OtelTraceSampling",
            38,
            4,
            2.2,
            92.2,
            "OtelTraceSamplingFaultRecovery_cardinality_label_Probe_053"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_054",
            "slo_burn_rate_alert_shardrebalance",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "DistributedKV_OtelTraceSampling",
            70,
            5,
            1.0,
            87.5,
            "OtelTraceSamplingShardRebalance_slo_burn_rate_alert_Probe_054"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_055",
            "ebpf_profiler_lockcontention",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "CloudInfra_OtelTraceSampling",
            108,
            1,
            1.15,
            82.8,
            "OtelTraceSamplingLockContention_ebpf_profiler_Probe_055"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_056",
            "tail_error_sample_invariantaudit",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "HyperScaleDB_OtelTraceSampling",
            150,
            2,
            1.3,
            86.7,
            "OtelTraceSamplingInvariantAudit_tail_error_sample_Probe_056"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_057",
            "exemplar_histogram_failoverdrill",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "DevProductivity_OtelTraceSampling",
            220,
            3,
            1.45,
            78.0,
            "OtelTraceSamplingFailoverDrill_exemplar_histogram_Probe_057"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_058",
            "cardinality_label_productiontrace",
            "O_1_CONST_OTELTRACESAMPLING",
            "RealTimeAds_OtelTraceSampling",
            50,
            4,
            1.6,
            96.0,
            "OtelTraceSamplingProductionTrace_cardinality_label_Probe_058"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_059",
            "slo_burn_rate_alert_baseline",
            "O_LOG_N_OTELTRACESAMPLING",
            "DistributedKV_OtelTraceSampling",
            68,
            5,
            1.75,
            93.6,
            "OtelTraceSamplingBaseline_slo_burn_rate_alert_Probe_059"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_060",
            "ebpf_profiler_streamingload",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "CloudInfra_OtelTraceSampling",
            100,
            1,
            1.9,
            88.9,
            "OtelTraceSamplingStreamingLoad_ebpf_profiler_Probe_060"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_061",
            "tail_error_sample_scaleout",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "HyperScaleDB_OtelTraceSampling",
            138,
            2,
            2.05,
            84.2,
            "OtelTraceSamplingScaleOut_tail_error_sample_Probe_061"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_062",
            "exemplar_histogram_latencybudget",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "DevProductivity_OtelTraceSampling",
            180,
            3,
            2.2,
            78.3,
            "OtelTraceSamplingLatencyBudget_exemplar_histogram_Probe_062"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_063",
            "cardinality_label_memoryceiling",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "RealTimeAds_OtelTraceSampling",
            250,
            4,
            1.0,
            79.4,
            "OtelTraceSamplingMemoryCeiling_cardinality_label_Probe_063"
        ));
        return batch;
    }

    private static List<OtelTraceSamplingScenarioSpec> loadPhaseFourEntries() {
        List<OtelTraceSamplingScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_064",
            "slo_burn_rate_alert_scaleout",
            "O_LOG_N_OTELTRACESAMPLING",
            "AutonomousML_OtelTraceSampling",
            93,
            5,
            1.15,
            96.0,
            "OtelTraceSamplingScaleOut_slo_burn_rate_alert_Probe_064"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_065",
            "ebpf_profiler_latencybudget",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "StreamIngest_OtelTraceSampling",
            125,
            1,
            1.3,
            91.7,
            "OtelTraceSamplingLatencyBudget_ebpf_profiler_Probe_065"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_066",
            "tail_error_sample_memoryceiling",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "FinTechLedger_OtelTraceSampling",
            163,
            2,
            1.45,
            87.0,
            "OtelTraceSamplingMemoryCeiling_tail_error_sample_Probe_066"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_067",
            "exemplar_histogram_regressioncheck",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "EdgeSecurity_OtelTraceSampling",
            205,
            3,
            1.6,
            81.1,
            "OtelTraceSamplingRegressionCheck_exemplar_histogram_Probe_067"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_068",
            "cardinality_label_zerodowntime",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "CorePlatform_OtelTraceSampling",
            190,
            4,
            1.75,
            72.4,
            "OtelTraceSamplingZeroDowntime_cardinality_label_Probe_068"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_069",
            "slo_burn_rate_alert_staffreview",
            "O_1_CONST_OTELTRACESAMPLING",
            "AutonomousML_OtelTraceSampling",
            20,
            5,
            1.9,
            91.0,
            "OtelTraceSamplingStaffReview_slo_burn_rate_alert_Probe_069"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_070",
            "ebpf_profiler_edgeboundary",
            "O_LOG_N_OTELTRACESAMPLING",
            "StreamIngest_OtelTraceSampling",
            38,
            1,
            2.05,
            96.0,
            "OtelTraceSamplingEdgeBoundary_ebpf_profiler_Probe_070"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_071",
            "tail_error_sample_faultrecovery",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "FinTechLedger_OtelTraceSampling",
            70,
            2,
            2.2,
            93.1,
            "OtelTraceSamplingFaultRecovery_tail_error_sample_Probe_071"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_072",
            "exemplar_histogram_shardrebalance",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "EdgeSecurity_OtelTraceSampling",
            108,
            3,
            1.0,
            88.4,
            "OtelTraceSamplingShardRebalance_exemplar_histogram_Probe_072"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_073",
            "cardinality_label_lockcontention",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "CorePlatform_OtelTraceSampling",
            150,
            4,
            1.15,
            82.5,
            "OtelTraceSamplingLockContention_cardinality_label_Probe_073"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_074",
            "slo_burn_rate_alert_invariantaudit",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "AutonomousML_OtelTraceSampling",
            220,
            5,
            1.3,
            73.8,
            "OtelTraceSamplingInvariantAudit_slo_burn_rate_alert_Probe_074"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_075",
            "ebpf_profiler_failoverdrill",
            "O_1_CONST_OTELTRACESAMPLING",
            "StreamIngest_OtelTraceSampling",
            50,
            1,
            1.45,
            92.4,
            "OtelTraceSamplingFailoverDrill_ebpf_profiler_Probe_075"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_076",
            "tail_error_sample_productiontrace",
            "O_LOG_N_OTELTRACESAMPLING",
            "FinTechLedger_OtelTraceSampling",
            68,
            2,
            1.6,
            89.4,
            "OtelTraceSamplingProductionTrace_tail_error_sample_Probe_076"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_077",
            "exemplar_histogram_baseline",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "EdgeSecurity_OtelTraceSampling",
            100,
            3,
            1.75,
            94.5,
            "OtelTraceSamplingBaseline_exemplar_histogram_Probe_077"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_078",
            "cardinality_label_streamingload",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "CorePlatform_OtelTraceSampling",
            138,
            4,
            1.9,
            89.8,
            "OtelTraceSamplingStreamingLoad_cardinality_label_Probe_078"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_079",
            "slo_burn_rate_alert_scaleout",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "AutonomousML_OtelTraceSampling",
            180,
            5,
            2.05,
            83.9,
            "OtelTraceSamplingScaleOut_slo_burn_rate_alert_Probe_079"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_080",
            "ebpf_profiler_latencybudget",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "StreamIngest_OtelTraceSampling",
            250,
            1,
            2.2,
            75.2,
            "OtelTraceSamplingLatencyBudget_ebpf_profiler_Probe_080"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_081",
            "tail_error_sample_memoryceiling",
            "O_1_CONST_OTELTRACESAMPLING",
            "FinTechLedger_OtelTraceSampling",
            80,
            2,
            1.0,
            93.8,
            "OtelTraceSamplingMemoryCeiling_tail_error_sample_Probe_081"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_082",
            "exemplar_histogram_regressioncheck",
            "O_LOG_N_OTELTRACESAMPLING",
            "EdgeSecurity_OtelTraceSampling",
            98,
            3,
            1.15,
            90.8,
            "OtelTraceSamplingRegressionCheck_exemplar_histogram_Probe_082"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_083",
            "cardinality_label_zerodowntime",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "CorePlatform_OtelTraceSampling",
            130,
            4,
            1.3,
            86.1,
            "OtelTraceSamplingZeroDowntime_cardinality_label_Probe_083"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_084",
            "slo_burn_rate_alert_staffreview",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "AutonomousML_OtelTraceSampling",
            168,
            5,
            1.45,
            91.2,
            "OtelTraceSamplingStaffReview_slo_burn_rate_alert_Probe_084"
        ));
        return batch;
    }

    private static List<OtelTraceSamplingScenarioSpec> loadPhaseFiveEntries() {
        List<OtelTraceSamplingScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_085",
            "ebpf_profiler_regressioncheck",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "HyperScaleDB_OtelTraceSampling",
            190,
            1,
            1.6,
            78.0,
            "OtelTraceSamplingRegressionCheck_ebpf_profiler_Probe_085"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_086",
            "tail_error_sample_zerodowntime",
            "O_1_CONST_OTELTRACESAMPLING",
            "DevProductivity_OtelTraceSampling",
            20,
            2,
            1.75,
            96.0,
            "OtelTraceSamplingZeroDowntime_tail_error_sample_Probe_086"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_087",
            "exemplar_histogram_staffreview",
            "O_LOG_N_OTELTRACESAMPLING",
            "RealTimeAds_OtelTraceSampling",
            38,
            3,
            1.9,
            93.6,
            "OtelTraceSamplingStaffReview_exemplar_histogram_Probe_087"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_088",
            "cardinality_label_edgeboundary",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "DistributedKV_OtelTraceSampling",
            70,
            4,
            2.05,
            88.9,
            "OtelTraceSamplingEdgeBoundary_cardinality_label_Probe_088"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_089",
            "slo_burn_rate_alert_faultrecovery",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "CloudInfra_OtelTraceSampling",
            108,
            5,
            2.2,
            84.2,
            "OtelTraceSamplingFaultRecovery_slo_burn_rate_alert_Probe_089"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_090",
            "ebpf_profiler_shardrebalance",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "HyperScaleDB_OtelTraceSampling",
            150,
            1,
            1.0,
            78.3,
            "OtelTraceSamplingShardRebalance_ebpf_profiler_Probe_090"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_091",
            "tail_error_sample_lockcontention",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "DevProductivity_OtelTraceSampling",
            220,
            2,
            1.15,
            79.4,
            "OtelTraceSamplingLockContention_tail_error_sample_Probe_091"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_092",
            "exemplar_histogram_invariantaudit",
            "O_1_CONST_OTELTRACESAMPLING",
            "RealTimeAds_OtelTraceSampling",
            50,
            3,
            1.3,
            96.0,
            "OtelTraceSamplingInvariantAudit_exemplar_histogram_Probe_092"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_093",
            "cardinality_label_failoverdrill",
            "O_LOG_N_OTELTRACESAMPLING",
            "DistributedKV_OtelTraceSampling",
            68,
            4,
            1.45,
            95.0,
            "OtelTraceSamplingFailoverDrill_cardinality_label_Probe_093"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_094",
            "slo_burn_rate_alert_productiontrace",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "CloudInfra_OtelTraceSampling",
            100,
            5,
            1.6,
            90.3,
            "OtelTraceSamplingProductionTrace_slo_burn_rate_alert_Probe_094"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_095",
            "ebpf_profiler_baseline",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "HyperScaleDB_OtelTraceSampling",
            138,
            1,
            1.75,
            85.6,
            "OtelTraceSamplingBaseline_ebpf_profiler_Probe_095"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_096",
            "tail_error_sample_streamingload",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "DevProductivity_OtelTraceSampling",
            180,
            2,
            1.9,
            79.7,
            "OtelTraceSamplingStreamingLoad_tail_error_sample_Probe_096"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_097",
            "exemplar_histogram_scaleout",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "RealTimeAds_OtelTraceSampling",
            250,
            3,
            2.05,
            71.0,
            "OtelTraceSamplingScaleOut_exemplar_histogram_Probe_097"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_098",
            "cardinality_label_latencybudget",
            "O_1_CONST_OTELTRACESAMPLING",
            "DistributedKV_OtelTraceSampling",
            80,
            4,
            2.2,
            96.0,
            "OtelTraceSamplingLatencyBudget_cardinality_label_Probe_098"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_099",
            "slo_burn_rate_alert_memoryceiling",
            "O_LOG_N_OTELTRACESAMPLING",
            "CloudInfra_OtelTraceSampling",
            98,
            5,
            1.0,
            96.0,
            "OtelTraceSamplingMemoryCeiling_slo_burn_rate_alert_Probe_099"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_100",
            "ebpf_profiler_regressioncheck",
            "O_N_LINEAR_OTELTRACESAMPLING",
            "HyperScaleDB_OtelTraceSampling",
            130,
            1,
            1.15,
            91.7,
            "OtelTraceSamplingRegressionCheck_ebpf_profiler_Probe_100"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_tail_error_sample_101",
            "tail_error_sample_zerodowntime",
            "O_N_LOG_N_OTELTRACESAMPLING",
            "DevProductivity_OtelTraceSampling",
            168,
            2,
            1.3,
            87.0,
            "OtelTraceSamplingZeroDowntime_tail_error_sample_Probe_101"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_exemplar_histogram_102",
            "exemplar_histogram_staffreview",
            "O_N_SQRT_N_OTELTRACESAMPLING",
            "RealTimeAds_OtelTraceSampling",
            125,
            3,
            1.45,
            81.1,
            "OtelTraceSamplingStaffReview_exemplar_histogram_Probe_102"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_cardinality_label_103",
            "cardinality_label_edgeboundary",
            "O_N_2_QUAD_OTELTRACESAMPLING",
            "DistributedKV_OtelTraceSampling",
            195,
            4,
            1.6,
            72.4,
            "OtelTraceSamplingEdgeBoundary_cardinality_label_Probe_103"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_slo_burn_rate_alert_104",
            "slo_burn_rate_alert_faultrecovery",
            "O_1_CONST_OTELTRACESAMPLING",
            "CloudInfra_OtelTraceSampling",
            25,
            5,
            1.75,
            91.0,
            "OtelTraceSamplingFaultRecovery_slo_burn_rate_alert_Probe_104"
        ));
        batch.add(new OtelTraceSamplingScenarioSpec(
            "otel_trace_sampling_ebpf_profiler_105",
            "ebpf_profiler_shardrebalance",
            "O_LOG_N_OTELTRACESAMPLING",
            "HyperScaleDB_OtelTraceSampling",
            43,
            1,
            1.9,
            96.0,
            "OtelTraceSamplingShardRebalance_ebpf_profiler_Probe_105"
        ));
        return batch;
    }

    public double computeOtelTraceSamplingTailErrorSampleMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for OtelTraceSampling.tail_error_sample");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeOtelTraceSamplingExemplarHistogramMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for OtelTraceSampling.exemplar_histogram");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeOtelTraceSamplingCardinalityLabelMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for OtelTraceSampling.cardinality_label");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeOtelTraceSamplingSloBurnRateAlertMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for OtelTraceSampling.slo_burn_rate_alert");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeOtelTraceSamplingEbpfProfilerMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for OtelTraceSampling.ebpf_profiler");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
