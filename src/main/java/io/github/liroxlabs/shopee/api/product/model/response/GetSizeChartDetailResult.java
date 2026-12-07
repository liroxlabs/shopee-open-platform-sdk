package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_size_chart_detail}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSizeChartDetailResult {

    private Long sizeChartId;

    private String sizeChartName;

    private SizeChartTable sizeChartTable;

    /** The size chart is a table of measurement columns. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SizeChartTable {

        private List<SizeChartColumnEntry> columnList;
    }

    /** One column (a measurement kind) of the size chart table. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SizeChartColumnEntry {

        private Measurement measurement;

        private List<MeasurementValueEntry> measurementValueList;
    }

    /** Column header of a measurement. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class Measurement {

        /**
         * Single Dropdown / Input Single Number / Input Range Number.
         */
        private String inputType;

        /** Name of the column header. */
        private String displayName;

        private String unit;
    }

    /** One measurement value. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class MeasurementValueEntry {

        /** For input single number. */
        private Double value;

        /** For input range number. */
        private Double minValue;

        /** For input range number. */
        private Double maxValue;

        /** For single dropdown. */
        private String option;
    }
}