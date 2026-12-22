package com.skillforge.curriculum.atsoptimization;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ResumeLayoutParserCurriculumModule {

    public record ResumeLayoutParserScenarioSpec(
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

    public record ResumeLayoutParserEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<ResumeLayoutParserScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, ResumeLayoutParserScenarioSpec> registryIndex = new LinkedHashMap<>();

    public ResumeLayoutParserCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<ResumeLayoutParserScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public ResumeLayoutParserEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<ResumeLayoutParserScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new ResumeLayoutParserEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<ResumeLayoutParserScenarioSpec> loadPhaseOneEntries() {
        List<ResumeLayoutParserScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_001",
            "two_column_order_edgeboundary",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "CloudInfra_ResumeLayoutParser",
            33,
            2,
            1.15,
            96.0,
            "ResumeLayoutParserEdgeBoundary_two_column_order_Probe_001"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_002",
            "table_ocr_bleed_faultrecovery",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "HyperScaleDB_ResumeLayoutParser",
            65,
            3,
            1.3,
            91.7,
            "ResumeLayoutParserFaultRecovery_table_ocr_bleed_Probe_002"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_003",
            "heading_hierarchy_shardrebalance",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "DevProductivity_ResumeLayoutParser",
            103,
            4,
            1.45,
            87.0,
            "ResumeLayoutParserShardRebalance_heading_hierarchy_Probe_003"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_004",
            "date_gap_parse_lockcontention",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "RealTimeAds_ResumeLayoutParser",
            145,
            5,
            1.6,
            81.1,
            "ResumeLayoutParserLockContention_date_gap_parse_Probe_004"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_005",
            "pdf_glyph_extract_invariantaudit",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "DistributedKV_ResumeLayoutParser",
            215,
            1,
            1.75,
            72.4,
            "ResumeLayoutParserInvariantAudit_pdf_glyph_extract_Probe_005"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_006",
            "two_column_order_failoverdrill",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "CloudInfra_ResumeLayoutParser",
            45,
            2,
            1.9,
            91.0,
            "ResumeLayoutParserFailoverDrill_two_column_order_Probe_006"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_007",
            "table_ocr_bleed_productiontrace",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "HyperScaleDB_ResumeLayoutParser",
            63,
            3,
            2.05,
            96.0,
            "ResumeLayoutParserProductionTrace_table_ocr_bleed_Probe_007"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_008",
            "heading_hierarchy_baseline",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "DevProductivity_ResumeLayoutParser",
            95,
            4,
            2.2,
            93.1,
            "ResumeLayoutParserBaseline_heading_hierarchy_Probe_008"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_009",
            "date_gap_parse_streamingload",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "RealTimeAds_ResumeLayoutParser",
            133,
            5,
            1.0,
            88.4,
            "ResumeLayoutParserStreamingLoad_date_gap_parse_Probe_009"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_010",
            "pdf_glyph_extract_scaleout",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "DistributedKV_ResumeLayoutParser",
            175,
            1,
            1.15,
            82.5,
            "ResumeLayoutParserScaleOut_pdf_glyph_extract_Probe_010"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_011",
            "two_column_order_latencybudget",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "CloudInfra_ResumeLayoutParser",
            245,
            2,
            1.3,
            73.8,
            "ResumeLayoutParserLatencyBudget_two_column_order_Probe_011"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_012",
            "table_ocr_bleed_memoryceiling",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "HyperScaleDB_ResumeLayoutParser",
            75,
            3,
            1.45,
            92.4,
            "ResumeLayoutParserMemoryCeiling_table_ocr_bleed_Probe_012"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_013",
            "heading_hierarchy_regressioncheck",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "DevProductivity_ResumeLayoutParser",
            93,
            4,
            1.6,
            89.4,
            "ResumeLayoutParserRegressionCheck_heading_hierarchy_Probe_013"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_014",
            "date_gap_parse_zerodowntime",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "RealTimeAds_ResumeLayoutParser",
            125,
            5,
            1.75,
            94.5,
            "ResumeLayoutParserZeroDowntime_date_gap_parse_Probe_014"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_015",
            "pdf_glyph_extract_staffreview",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "DistributedKV_ResumeLayoutParser",
            163,
            1,
            1.9,
            89.8,
            "ResumeLayoutParserStaffReview_pdf_glyph_extract_Probe_015"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_016",
            "two_column_order_edgeboundary",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "CloudInfra_ResumeLayoutParser",
            205,
            2,
            2.05,
            83.9,
            "ResumeLayoutParserEdgeBoundary_two_column_order_Probe_016"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_017",
            "table_ocr_bleed_faultrecovery",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "HyperScaleDB_ResumeLayoutParser",
            190,
            3,
            2.2,
            75.2,
            "ResumeLayoutParserFaultRecovery_table_ocr_bleed_Probe_017"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_018",
            "heading_hierarchy_shardrebalance",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "DevProductivity_ResumeLayoutParser",
            20,
            4,
            1.0,
            93.8,
            "ResumeLayoutParserShardRebalance_heading_hierarchy_Probe_018"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_019",
            "date_gap_parse_lockcontention",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "RealTimeAds_ResumeLayoutParser",
            38,
            5,
            1.15,
            90.8,
            "ResumeLayoutParserLockContention_date_gap_parse_Probe_019"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_020",
            "pdf_glyph_extract_invariantaudit",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "DistributedKV_ResumeLayoutParser",
            70,
            1,
            1.3,
            86.1,
            "ResumeLayoutParserInvariantAudit_pdf_glyph_extract_Probe_020"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_021",
            "two_column_order_failoverdrill",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "CloudInfra_ResumeLayoutParser",
            108,
            2,
            1.45,
            91.2,
            "ResumeLayoutParserFailoverDrill_two_column_order_Probe_021"
        ));
        return batch;
    }

    private static List<ResumeLayoutParserScenarioSpec> loadPhaseTwoEntries() {
        List<ResumeLayoutParserScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_022",
            "table_ocr_bleed_lockcontention",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "FinTechLedger_ResumeLayoutParser",
            215,
            3,
            1.6,
            78.0,
            "ResumeLayoutParserLockContention_table_ocr_bleed_Probe_022"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_023",
            "heading_hierarchy_invariantaudit",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "EdgeSecurity_ResumeLayoutParser",
            45,
            4,
            1.75,
            96.0,
            "ResumeLayoutParserInvariantAudit_heading_hierarchy_Probe_023"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_024",
            "date_gap_parse_failoverdrill",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "CorePlatform_ResumeLayoutParser",
            63,
            5,
            1.9,
            93.6,
            "ResumeLayoutParserFailoverDrill_date_gap_parse_Probe_024"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_025",
            "pdf_glyph_extract_productiontrace",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "AutonomousML_ResumeLayoutParser",
            95,
            1,
            2.05,
            88.9,
            "ResumeLayoutParserProductionTrace_pdf_glyph_extract_Probe_025"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_026",
            "two_column_order_baseline",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "StreamIngest_ResumeLayoutParser",
            133,
            2,
            2.2,
            84.2,
            "ResumeLayoutParserBaseline_two_column_order_Probe_026"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_027",
            "table_ocr_bleed_streamingload",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "FinTechLedger_ResumeLayoutParser",
            175,
            3,
            1.0,
            78.3,
            "ResumeLayoutParserStreamingLoad_table_ocr_bleed_Probe_027"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_028",
            "heading_hierarchy_scaleout",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "EdgeSecurity_ResumeLayoutParser",
            245,
            4,
            1.15,
            79.4,
            "ResumeLayoutParserScaleOut_heading_hierarchy_Probe_028"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_029",
            "date_gap_parse_latencybudget",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "CorePlatform_ResumeLayoutParser",
            75,
            5,
            1.3,
            96.0,
            "ResumeLayoutParserLatencyBudget_date_gap_parse_Probe_029"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_030",
            "pdf_glyph_extract_memoryceiling",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "AutonomousML_ResumeLayoutParser",
            93,
            1,
            1.45,
            95.0,
            "ResumeLayoutParserMemoryCeiling_pdf_glyph_extract_Probe_030"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_031",
            "two_column_order_regressioncheck",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "StreamIngest_ResumeLayoutParser",
            125,
            2,
            1.6,
            90.3,
            "ResumeLayoutParserRegressionCheck_two_column_order_Probe_031"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_032",
            "table_ocr_bleed_zerodowntime",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "FinTechLedger_ResumeLayoutParser",
            163,
            3,
            1.75,
            85.6,
            "ResumeLayoutParserZeroDowntime_table_ocr_bleed_Probe_032"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_033",
            "heading_hierarchy_staffreview",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "EdgeSecurity_ResumeLayoutParser",
            205,
            4,
            1.9,
            79.7,
            "ResumeLayoutParserStaffReview_heading_hierarchy_Probe_033"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_034",
            "date_gap_parse_edgeboundary",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "CorePlatform_ResumeLayoutParser",
            190,
            5,
            2.05,
            71.0,
            "ResumeLayoutParserEdgeBoundary_date_gap_parse_Probe_034"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_035",
            "pdf_glyph_extract_faultrecovery",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "AutonomousML_ResumeLayoutParser",
            20,
            1,
            2.2,
            96.0,
            "ResumeLayoutParserFaultRecovery_pdf_glyph_extract_Probe_035"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_036",
            "two_column_order_shardrebalance",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "StreamIngest_ResumeLayoutParser",
            38,
            2,
            1.0,
            96.0,
            "ResumeLayoutParserShardRebalance_two_column_order_Probe_036"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_037",
            "table_ocr_bleed_lockcontention",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "FinTechLedger_ResumeLayoutParser",
            70,
            3,
            1.15,
            91.7,
            "ResumeLayoutParserLockContention_table_ocr_bleed_Probe_037"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_038",
            "heading_hierarchy_invariantaudit",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "EdgeSecurity_ResumeLayoutParser",
            108,
            4,
            1.3,
            87.0,
            "ResumeLayoutParserInvariantAudit_heading_hierarchy_Probe_038"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_039",
            "date_gap_parse_failoverdrill",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "CorePlatform_ResumeLayoutParser",
            150,
            5,
            1.45,
            81.1,
            "ResumeLayoutParserFailoverDrill_date_gap_parse_Probe_039"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_040",
            "pdf_glyph_extract_productiontrace",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "AutonomousML_ResumeLayoutParser",
            220,
            1,
            1.6,
            72.4,
            "ResumeLayoutParserProductionTrace_pdf_glyph_extract_Probe_040"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_041",
            "two_column_order_baseline",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "StreamIngest_ResumeLayoutParser",
            50,
            2,
            1.75,
            91.0,
            "ResumeLayoutParserBaseline_two_column_order_Probe_041"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_042",
            "table_ocr_bleed_streamingload",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "FinTechLedger_ResumeLayoutParser",
            68,
            3,
            1.9,
            96.0,
            "ResumeLayoutParserStreamingLoad_table_ocr_bleed_Probe_042"
        ));
        return batch;
    }

    private static List<ResumeLayoutParserScenarioSpec> loadPhaseThreeEntries() {
        List<ResumeLayoutParserScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_043",
            "heading_hierarchy_productiontrace",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "RealTimeAds_ResumeLayoutParser",
            133,
            4,
            2.05,
            89.8,
            "ResumeLayoutParserProductionTrace_heading_hierarchy_Probe_043"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_044",
            "date_gap_parse_baseline",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "DistributedKV_ResumeLayoutParser",
            175,
            5,
            2.2,
            83.9,
            "ResumeLayoutParserBaseline_date_gap_parse_Probe_044"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_045",
            "pdf_glyph_extract_streamingload",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "CloudInfra_ResumeLayoutParser",
            245,
            1,
            1.0,
            75.2,
            "ResumeLayoutParserStreamingLoad_pdf_glyph_extract_Probe_045"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_046",
            "two_column_order_scaleout",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "HyperScaleDB_ResumeLayoutParser",
            75,
            2,
            1.15,
            93.8,
            "ResumeLayoutParserScaleOut_two_column_order_Probe_046"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_047",
            "table_ocr_bleed_latencybudget",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "DevProductivity_ResumeLayoutParser",
            93,
            3,
            1.3,
            90.8,
            "ResumeLayoutParserLatencyBudget_table_ocr_bleed_Probe_047"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_048",
            "heading_hierarchy_memoryceiling",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "RealTimeAds_ResumeLayoutParser",
            125,
            4,
            1.45,
            86.1,
            "ResumeLayoutParserMemoryCeiling_heading_hierarchy_Probe_048"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_049",
            "date_gap_parse_regressioncheck",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "DistributedKV_ResumeLayoutParser",
            163,
            5,
            1.6,
            91.2,
            "ResumeLayoutParserRegressionCheck_date_gap_parse_Probe_049"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_050",
            "pdf_glyph_extract_zerodowntime",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "CloudInfra_ResumeLayoutParser",
            205,
            1,
            1.75,
            85.3,
            "ResumeLayoutParserZeroDowntime_pdf_glyph_extract_Probe_050"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_051",
            "two_column_order_staffreview",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "HyperScaleDB_ResumeLayoutParser",
            190,
            2,
            1.9,
            76.6,
            "ResumeLayoutParserStaffReview_two_column_order_Probe_051"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_052",
            "table_ocr_bleed_edgeboundary",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "DevProductivity_ResumeLayoutParser",
            20,
            3,
            2.05,
            95.2,
            "ResumeLayoutParserEdgeBoundary_table_ocr_bleed_Probe_052"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_053",
            "heading_hierarchy_faultrecovery",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "RealTimeAds_ResumeLayoutParser",
            38,
            4,
            2.2,
            92.2,
            "ResumeLayoutParserFaultRecovery_heading_hierarchy_Probe_053"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_054",
            "date_gap_parse_shardrebalance",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "DistributedKV_ResumeLayoutParser",
            70,
            5,
            1.0,
            87.5,
            "ResumeLayoutParserShardRebalance_date_gap_parse_Probe_054"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_055",
            "pdf_glyph_extract_lockcontention",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "CloudInfra_ResumeLayoutParser",
            108,
            1,
            1.15,
            82.8,
            "ResumeLayoutParserLockContention_pdf_glyph_extract_Probe_055"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_056",
            "two_column_order_invariantaudit",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "HyperScaleDB_ResumeLayoutParser",
            150,
            2,
            1.3,
            86.7,
            "ResumeLayoutParserInvariantAudit_two_column_order_Probe_056"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_057",
            "table_ocr_bleed_failoverdrill",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "DevProductivity_ResumeLayoutParser",
            220,
            3,
            1.45,
            78.0,
            "ResumeLayoutParserFailoverDrill_table_ocr_bleed_Probe_057"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_058",
            "heading_hierarchy_productiontrace",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "RealTimeAds_ResumeLayoutParser",
            50,
            4,
            1.6,
            96.0,
            "ResumeLayoutParserProductionTrace_heading_hierarchy_Probe_058"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_059",
            "date_gap_parse_baseline",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "DistributedKV_ResumeLayoutParser",
            68,
            5,
            1.75,
            93.6,
            "ResumeLayoutParserBaseline_date_gap_parse_Probe_059"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_060",
            "pdf_glyph_extract_streamingload",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "CloudInfra_ResumeLayoutParser",
            100,
            1,
            1.9,
            88.9,
            "ResumeLayoutParserStreamingLoad_pdf_glyph_extract_Probe_060"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_061",
            "two_column_order_scaleout",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "HyperScaleDB_ResumeLayoutParser",
            138,
            2,
            2.05,
            84.2,
            "ResumeLayoutParserScaleOut_two_column_order_Probe_061"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_062",
            "table_ocr_bleed_latencybudget",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "DevProductivity_ResumeLayoutParser",
            180,
            3,
            2.2,
            78.3,
            "ResumeLayoutParserLatencyBudget_table_ocr_bleed_Probe_062"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_063",
            "heading_hierarchy_memoryceiling",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "RealTimeAds_ResumeLayoutParser",
            250,
            4,
            1.0,
            79.4,
            "ResumeLayoutParserMemoryCeiling_heading_hierarchy_Probe_063"
        ));
        return batch;
    }

    private static List<ResumeLayoutParserScenarioSpec> loadPhaseFourEntries() {
        List<ResumeLayoutParserScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_064",
            "date_gap_parse_scaleout",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "AutonomousML_ResumeLayoutParser",
            93,
            5,
            1.15,
            96.0,
            "ResumeLayoutParserScaleOut_date_gap_parse_Probe_064"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_065",
            "pdf_glyph_extract_latencybudget",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "StreamIngest_ResumeLayoutParser",
            125,
            1,
            1.3,
            91.7,
            "ResumeLayoutParserLatencyBudget_pdf_glyph_extract_Probe_065"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_066",
            "two_column_order_memoryceiling",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "FinTechLedger_ResumeLayoutParser",
            163,
            2,
            1.45,
            87.0,
            "ResumeLayoutParserMemoryCeiling_two_column_order_Probe_066"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_067",
            "table_ocr_bleed_regressioncheck",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "EdgeSecurity_ResumeLayoutParser",
            205,
            3,
            1.6,
            81.1,
            "ResumeLayoutParserRegressionCheck_table_ocr_bleed_Probe_067"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_068",
            "heading_hierarchy_zerodowntime",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "CorePlatform_ResumeLayoutParser",
            190,
            4,
            1.75,
            72.4,
            "ResumeLayoutParserZeroDowntime_heading_hierarchy_Probe_068"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_069",
            "date_gap_parse_staffreview",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "AutonomousML_ResumeLayoutParser",
            20,
            5,
            1.9,
            91.0,
            "ResumeLayoutParserStaffReview_date_gap_parse_Probe_069"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_070",
            "pdf_glyph_extract_edgeboundary",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "StreamIngest_ResumeLayoutParser",
            38,
            1,
            2.05,
            96.0,
            "ResumeLayoutParserEdgeBoundary_pdf_glyph_extract_Probe_070"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_071",
            "two_column_order_faultrecovery",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "FinTechLedger_ResumeLayoutParser",
            70,
            2,
            2.2,
            93.1,
            "ResumeLayoutParserFaultRecovery_two_column_order_Probe_071"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_072",
            "table_ocr_bleed_shardrebalance",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "EdgeSecurity_ResumeLayoutParser",
            108,
            3,
            1.0,
            88.4,
            "ResumeLayoutParserShardRebalance_table_ocr_bleed_Probe_072"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_073",
            "heading_hierarchy_lockcontention",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "CorePlatform_ResumeLayoutParser",
            150,
            4,
            1.15,
            82.5,
            "ResumeLayoutParserLockContention_heading_hierarchy_Probe_073"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_074",
            "date_gap_parse_invariantaudit",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "AutonomousML_ResumeLayoutParser",
            220,
            5,
            1.3,
            73.8,
            "ResumeLayoutParserInvariantAudit_date_gap_parse_Probe_074"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_075",
            "pdf_glyph_extract_failoverdrill",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "StreamIngest_ResumeLayoutParser",
            50,
            1,
            1.45,
            92.4,
            "ResumeLayoutParserFailoverDrill_pdf_glyph_extract_Probe_075"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_076",
            "two_column_order_productiontrace",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "FinTechLedger_ResumeLayoutParser",
            68,
            2,
            1.6,
            89.4,
            "ResumeLayoutParserProductionTrace_two_column_order_Probe_076"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_077",
            "table_ocr_bleed_baseline",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "EdgeSecurity_ResumeLayoutParser",
            100,
            3,
            1.75,
            94.5,
            "ResumeLayoutParserBaseline_table_ocr_bleed_Probe_077"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_078",
            "heading_hierarchy_streamingload",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "CorePlatform_ResumeLayoutParser",
            138,
            4,
            1.9,
            89.8,
            "ResumeLayoutParserStreamingLoad_heading_hierarchy_Probe_078"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_079",
            "date_gap_parse_scaleout",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "AutonomousML_ResumeLayoutParser",
            180,
            5,
            2.05,
            83.9,
            "ResumeLayoutParserScaleOut_date_gap_parse_Probe_079"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_080",
            "pdf_glyph_extract_latencybudget",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "StreamIngest_ResumeLayoutParser",
            250,
            1,
            2.2,
            75.2,
            "ResumeLayoutParserLatencyBudget_pdf_glyph_extract_Probe_080"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_081",
            "two_column_order_memoryceiling",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "FinTechLedger_ResumeLayoutParser",
            80,
            2,
            1.0,
            93.8,
            "ResumeLayoutParserMemoryCeiling_two_column_order_Probe_081"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_082",
            "table_ocr_bleed_regressioncheck",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "EdgeSecurity_ResumeLayoutParser",
            98,
            3,
            1.15,
            90.8,
            "ResumeLayoutParserRegressionCheck_table_ocr_bleed_Probe_082"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_083",
            "heading_hierarchy_zerodowntime",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "CorePlatform_ResumeLayoutParser",
            130,
            4,
            1.3,
            86.1,
            "ResumeLayoutParserZeroDowntime_heading_hierarchy_Probe_083"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_084",
            "date_gap_parse_staffreview",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "AutonomousML_ResumeLayoutParser",
            168,
            5,
            1.45,
            91.2,
            "ResumeLayoutParserStaffReview_date_gap_parse_Probe_084"
        ));
        return batch;
    }

    private static List<ResumeLayoutParserScenarioSpec> loadPhaseFiveEntries() {
        List<ResumeLayoutParserScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_085",
            "pdf_glyph_extract_regressioncheck",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "HyperScaleDB_ResumeLayoutParser",
            190,
            1,
            1.6,
            78.0,
            "ResumeLayoutParserRegressionCheck_pdf_glyph_extract_Probe_085"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_086",
            "two_column_order_zerodowntime",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "DevProductivity_ResumeLayoutParser",
            20,
            2,
            1.75,
            96.0,
            "ResumeLayoutParserZeroDowntime_two_column_order_Probe_086"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_087",
            "table_ocr_bleed_staffreview",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "RealTimeAds_ResumeLayoutParser",
            38,
            3,
            1.9,
            93.6,
            "ResumeLayoutParserStaffReview_table_ocr_bleed_Probe_087"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_088",
            "heading_hierarchy_edgeboundary",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "DistributedKV_ResumeLayoutParser",
            70,
            4,
            2.05,
            88.9,
            "ResumeLayoutParserEdgeBoundary_heading_hierarchy_Probe_088"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_089",
            "date_gap_parse_faultrecovery",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "CloudInfra_ResumeLayoutParser",
            108,
            5,
            2.2,
            84.2,
            "ResumeLayoutParserFaultRecovery_date_gap_parse_Probe_089"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_090",
            "pdf_glyph_extract_shardrebalance",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "HyperScaleDB_ResumeLayoutParser",
            150,
            1,
            1.0,
            78.3,
            "ResumeLayoutParserShardRebalance_pdf_glyph_extract_Probe_090"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_091",
            "two_column_order_lockcontention",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "DevProductivity_ResumeLayoutParser",
            220,
            2,
            1.15,
            79.4,
            "ResumeLayoutParserLockContention_two_column_order_Probe_091"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_092",
            "table_ocr_bleed_invariantaudit",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "RealTimeAds_ResumeLayoutParser",
            50,
            3,
            1.3,
            96.0,
            "ResumeLayoutParserInvariantAudit_table_ocr_bleed_Probe_092"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_093",
            "heading_hierarchy_failoverdrill",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "DistributedKV_ResumeLayoutParser",
            68,
            4,
            1.45,
            95.0,
            "ResumeLayoutParserFailoverDrill_heading_hierarchy_Probe_093"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_094",
            "date_gap_parse_productiontrace",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "CloudInfra_ResumeLayoutParser",
            100,
            5,
            1.6,
            90.3,
            "ResumeLayoutParserProductionTrace_date_gap_parse_Probe_094"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_095",
            "pdf_glyph_extract_baseline",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "HyperScaleDB_ResumeLayoutParser",
            138,
            1,
            1.75,
            85.6,
            "ResumeLayoutParserBaseline_pdf_glyph_extract_Probe_095"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_096",
            "two_column_order_streamingload",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "DevProductivity_ResumeLayoutParser",
            180,
            2,
            1.9,
            79.7,
            "ResumeLayoutParserStreamingLoad_two_column_order_Probe_096"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_097",
            "table_ocr_bleed_scaleout",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "RealTimeAds_ResumeLayoutParser",
            250,
            3,
            2.05,
            71.0,
            "ResumeLayoutParserScaleOut_table_ocr_bleed_Probe_097"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_098",
            "heading_hierarchy_latencybudget",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "DistributedKV_ResumeLayoutParser",
            80,
            4,
            2.2,
            96.0,
            "ResumeLayoutParserLatencyBudget_heading_hierarchy_Probe_098"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_099",
            "date_gap_parse_memoryceiling",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "CloudInfra_ResumeLayoutParser",
            98,
            5,
            1.0,
            96.0,
            "ResumeLayoutParserMemoryCeiling_date_gap_parse_Probe_099"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_100",
            "pdf_glyph_extract_regressioncheck",
            "O_N_LINEAR_RESUMELAYOUTPARSER",
            "HyperScaleDB_ResumeLayoutParser",
            130,
            1,
            1.15,
            91.7,
            "ResumeLayoutParserRegressionCheck_pdf_glyph_extract_Probe_100"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_two_column_order_101",
            "two_column_order_zerodowntime",
            "O_N_LOG_N_RESUMELAYOUTPARSER",
            "DevProductivity_ResumeLayoutParser",
            168,
            2,
            1.3,
            87.0,
            "ResumeLayoutParserZeroDowntime_two_column_order_Probe_101"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_table_ocr_bleed_102",
            "table_ocr_bleed_staffreview",
            "O_N_SQRT_N_RESUMELAYOUTPARSER",
            "RealTimeAds_ResumeLayoutParser",
            125,
            3,
            1.45,
            81.1,
            "ResumeLayoutParserStaffReview_table_ocr_bleed_Probe_102"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_heading_hierarchy_103",
            "heading_hierarchy_edgeboundary",
            "O_N_2_QUAD_RESUMELAYOUTPARSER",
            "DistributedKV_ResumeLayoutParser",
            195,
            4,
            1.6,
            72.4,
            "ResumeLayoutParserEdgeBoundary_heading_hierarchy_Probe_103"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_date_gap_parse_104",
            "date_gap_parse_faultrecovery",
            "O_1_CONST_RESUMELAYOUTPARSER",
            "CloudInfra_ResumeLayoutParser",
            25,
            5,
            1.75,
            91.0,
            "ResumeLayoutParserFaultRecovery_date_gap_parse_Probe_104"
        ));
        batch.add(new ResumeLayoutParserScenarioSpec(
            "resume_layout_parser_pdf_glyph_extract_105",
            "pdf_glyph_extract_shardrebalance",
            "O_LOG_N_RESUMELAYOUTPARSER",
            "HyperScaleDB_ResumeLayoutParser",
            43,
            1,
            1.9,
            96.0,
            "ResumeLayoutParserShardRebalance_pdf_glyph_extract_Probe_105"
        ));
        return batch;
    }

    public double computeResumeLayoutParserTwoColumnOrderMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ResumeLayoutParser.two_column_order");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeResumeLayoutParserTableOcrBleedMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ResumeLayoutParser.table_ocr_bleed");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeResumeLayoutParserHeadingHierarchyMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ResumeLayoutParser.heading_hierarchy");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeResumeLayoutParserDateGapParseMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ResumeLayoutParser.date_gap_parse");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeResumeLayoutParserPdfGlyphExtractMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ResumeLayoutParser.pdf_glyph_extract");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
