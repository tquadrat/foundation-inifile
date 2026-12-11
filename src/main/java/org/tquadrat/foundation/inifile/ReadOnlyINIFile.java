/*
 * ============================================================================
 *  Copyright © 2002-2026 by Thomas Thrien.
 *  All Rights Reserved.
 * ============================================================================
 *  Licensed to the public under the agreements of the GNU Lesser General Public
 *  License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *       http://www.gnu.org/licenses/lgpl.html
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 *  WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 *  License for the specific language governing permissions and limitations
 *  under the License.
 */

package org.tquadrat.foundation.inifile;

import static java.lang.Integer.signum;
import static java.lang.String.format;
import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.CommonConstants.EMPTY_STRING;
import static org.tquadrat.foundation.lang.Objects.mapFromNull;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;

import java.util.Collection;
import java.util.Optional;
import java.util.function.Supplier;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.inifile.resource.ResourceINIFile;
import org.tquadrat.foundation.lang.StringConverter;

/**
 *  <p>{@summary The API for the read-only access to Windows-style
 *  configuration files.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: ReadOnlyINIFile.java 1323 2026-12-06 23:50:18Z tquadrat $
 *
 *  @UMLGraph.link
 *  @since 0.25.17
 */
@ClassVersion( sourceVersion = "$Id: ReadOnlyINIFile.java 1323 2026-12-06 23:50:18Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public sealed interface ReadOnlyINIFile
    permits INIFile, ResourceINIFile
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary An entry for the INI file.}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: ReadOnlyINIFile.java 1323 2026-12-06 23:50:18Z tquadrat $
     *
     *  @param  group   The group for the entry.
     *  @param  key The key for the entry.
     *  @param  value   The entry's value.
     *
     *  @UMLGraph.link
     *  @since 0.1.0
     */
    @SuppressWarnings( {"InnerClassOfInterface", "NewClassNamingConvention"} )
    public record Entry( String group, String key, String value ) implements Comparable<Entry>
    {
            /*---------*\
        ====** Methods **======================================================
            \*---------*/
        /**
         *  {@inheritDoc}
         *
         *  @since 0.4.2
         */
        @Override
        @API( status = STABLE, since = "0.4.2" )
        public int compareTo( final Entry o )
        {
            final Supplier<String> emptyString = () -> EMPTY_STRING;
            var retValue = signum( mapFromNull( group, emptyString ).compareTo( mapFromNull( o.group, emptyString ) ) );
            if( retValue == 0 ) retValue = signum( mapFromNull( key, emptyString ).compareTo( mapFromNull( o.key, emptyString ) ) );
            if( retValue == 0 ) retValue = signum( mapFromNull( value, emptyString ).compareTo( mapFromNull( o.value, emptyString ) ) );

            //---* Done *------------------------------------------------------
            return retValue;
        }   //  compare()

        /**
         *  {@inheritDoc}
         */
        @Override
        public final String toString() { return format( "%s/%s = %s", group, key, value ); }

        /**
         *  <p>{@summary Retrieves the value and translates it to the desired
         *  type.}</p>
         *
         *  @param  <T> The target type.
         *  @param  stringConverter The implementation of
         *      {@link StringConverter}
         *      that is used to convert the stored value into the target type.
         *  @return The value; can be {@null}.
         */
        public final <T> T value( final StringConverter<? extends T> stringConverter )
        {
            final var retValue = requireNonNullArgument( stringConverter, "stringConverter" ).fromString( value() );

            //---* Done *----------------------------------------------------------
            return retValue;
        }   //  value()
    }
    //  record Entry

        /*-----------*\
    ====** Constants **========================================================
        \*-----------*/
    /**
     *  <p>{@summary The line length for an INI file: {@value}.}</p>
     */
    public static final int LINE_LENGTH = 75;

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Retrieves the value for the given key from the given
     *  group.}</p>
     *
     *  @param  group   The group.
     *  @param  key The key for the value.
     *  @return An instance of
     *      {@link Optional}
     *      that holds the retrieved value.
     */
    public Optional<String> getValue( final String group, final String key );

    /**
     *  <p>{@summary Retrieves the value for the given key from the given
     *  group.}</p>
     *
     *  @param  group   The group.
     *  @param  key The key for the value.
     *  @param  defaultValue    The value that will be returned if no other
     *      value could be found; can be {@null}.
     *  @return The value.
     */
    public String getValue( final String group, final String key, final String defaultValue );

    /**
     *  <p>{@summary Retrieves the value for the given key from the given
     *  group.}</p>
     *
     *  @param  <T> The target type.
     *  @param  group   The group.
     *  @param  key The key for the value.
     *  @param  stringConverter The implementation of
     *      {@link StringConverter}
     *      that is used to convert the stored value into the target type.
     *  @return An instance of
     *      {@link Optional}
     *      that holds the retrieved value.
     */
    public <T> Optional<T> getValue( final String group, final String key, final StringConverter<? extends T> stringConverter );

    /**
     *  <p>{@summary Retrieves the value for the given key from the given
     *  group.}</p>
     *
     *  @param  <T> The target type.
     *  @param  group   The group.
     *  @param  key The key for the value.
     *  @param  stringConverter The implementation of
     *      {@link StringConverter}
     *      that is used to convert the stored value into the target type.
     *  @param  defaultValue    The value that will be returned if no other
     *      value could be found; can be {@null}.
     *  @return The value.
     */
    public <T> T getValue( final String group, final String key, final StringConverter<T> stringConverter, final T defaultValue );

    /**
     *  <p>{@summary Checks whether the INI file contains a group with the
     *  given name.}</p>
     *  <p>This method will not throw an exception for an invalid group name;
     *  instead it returns {@false}.</p>
     *
     *  @param  group   The group.
     *  @return {@true} if there is a group with the given name,
     *      {@false} otherwise.
     */
    @SuppressWarnings( "BooleanMethodIsAlwaysInverted" )
    public boolean hasGroup( final String group );

    /**
     *  <p>{@summary Checks whether the INI file contains an entry with the
     *  given key.}</p>
     *  <p>This method will not throw an exception for an invalid group name or
     *  an invalid key; instead it returns {@false}.</p>
     *
     *  @param  group   The group.
     *  @param  key The key.
     *  @return {@true} if there is an entry with the given key,
     *      {@false} otherwise.
     */
    @SuppressWarnings( "BooleanMethodIsAlwaysInverted" )
    public boolean hasValue( final String group, final String key );

    /**
     *  <p>{@summary Returns all entries of the INI file.}</p>
     *
     *  @return The entries.
     */
    public Collection<Entry> listEntries();

    /**
     *  <p>{@summary Returns all entries of the INI file that are in the given
     *  group.}</p>
     *
     *  @param  group   The group.
     *  @return The entries.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public Collection<Entry> listEntries( final String group );
}
//  interface ReadOnlyINIFile

/*
 *  End of File
 */