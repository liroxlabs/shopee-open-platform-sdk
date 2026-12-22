package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * The {@code dropoff} object of the shipping parameter results:
 * available dropoff branches and 3PL slugs.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DropoffInfoEntry {

    /** List of available dropoff branches. */
    private List<BranchInfoEntry> branchList;

    /** List of available TW 3PL drop-off partners. */
    private List<SlugInfoEntry> slugList;

    /** Info of one dropoff branch. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BranchInfoEntry {

        /** The identity of the logistics branch. */
        private Long branchId;

        private String region;

        private String state;

        private String city;

        private String address;

        private String zipcode;

        private String district;

        private String town;
    }

    /** One TW 3PL drop-off partner. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SlugInfoEntry {

        /** The identity of the slug. */
        private String slug;

        /** The name of the slug. */
        private String slugName;
    }
}