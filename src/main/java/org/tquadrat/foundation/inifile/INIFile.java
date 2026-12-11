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

import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Collection;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.inifile.internal.INIFileImpl;
import org.tquadrat.foundation.lang.StringConverter;

/**
 *  <p>{@summary The API for the access to Windows-style configuration
 *  files.}</p>
 *
 *  @note   Changes will not be persisted automatically!
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: INIFile.java 1321 2026-12-06 16:47:36Z tquadrat $
 *
 *  @UMLGraph.link
 *  @since 0.1.0
 */
@SuppressWarnings( {"ClassWithTooManyMethods", "ClassNamePrefixedWithPackageName", "NewClassNamingConvention"} )
@ClassVersion( sourceVersion = "$Id: INIFile.java 1321 2026-12-06 16:47:36Z tquadrat $" )
@API( status = STABLE, since = "0.1.0" )
public sealed interface INIFile extends ReadOnlyINIFile
    permits org.tquadrat.foundation.inifile.internal.INIFileImpl
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Adds the given comment to the INI file.}</p>
     *  <p>The new comment will be appended to an already existing one.</p>
     *
     *  @param  comment The comment.
     */
    public void addComment( final String comment );

    /**
     *  <p>{@summary Adds the given comment to the given group.}</p>
     *  <p>The new comment will be appended to an already existing one.</p>
     *
     *  @param  group   The group.
     *  @param  comment The comment.
     */
    public void addComment( final String group, final String comment );

    /**
     *  <p>{@summary Adds the given comment to the value that is identified by
     *  the given group and key.}</p>
     *  <p>The new comment will be appended to an already existing one.</p>
     *
     *  @param  group   The group.
     *  @param  key The key for the value.
     *  @param  comment The comment.
     */
    public void addComment( final String group, final String key, final String comment );

    /**
     *  <p>{@summary Creates an empty INI file.} If the file already exists, it
     *  will be overwritten without notice.</p>
     *  <p>The given file is used to store the value on a call to
     *  {@link #save()}.</p>
     *
     *  @param  file    The file.
     *  @return The new instance.
     *  @throws IOException The file cannot be created.
     */
    public static INIFile create( final Path file ) throws IOException
    {
        return INIFileImpl.create( file );
    }   //  create()

    /**
     *  <p>{@summary Loads the entries for the INI file.}</p>
     *
     *  @param  entries The entries.
     */
    public default void loadEntries( final Entry... entries )
    {
        for( final var entry : requireNonNullArgument( entries, "entries" ) )
        {
            setValue( entry.group(), entry.key(), entry.value() );
        }
    }   //  loadEntries()

    /**
     *  <p>{@summary Loads the entries for the INI file.}</p>
     *
     *  @param  entries The entries.
     */
    public default void loadEntries( final Collection<Entry> entries )
    {
        loadEntries( entries.toArray( Entry []::new ) );
    }   //  loadEntries()

    /**
     *  <p>{@summary Opens the given INI file and reads its contents. If the
     *  file does not exist yet, a new, empty file will be created.}</p>
     *
     *  @param  file    The file.
     *  @return The new instance.
     *  @throws IOException A problem occurred when reading the file.
     */
    public static INIFile open( final Path file ) throws IOException { return INIFileImpl.open( file ); }

    /**
     *  <p>{@summary Re-reads the values.}</p>
     *
     *  @throws IOException A problem occurred when reading the file.
     */
    public void refresh() throws IOException;

    /**
     *  <p>{@summary Saves the contents of the INI file to the file that was
     *  provided to
     *  {@link #create(Path)}
     *  or
     *  {@link #open(Path)}.}</p>
     *  <p>This method has to be called to persist any changes made to the
     *  contents of the INI file.</p>
     *
     *  @throws IOException  A problem occurred when writing the contents to
     *      the file.
     */
    public void save() throws IOException;

    /**
     *  <p>{@summary Sets the given comment to the INI file.}</p>
     *  <p>The new comment will replace any already existing comment.</p>
     *
     *  @param  comment The comment.
     *
     *  @since 0.4.3
     */
    @API( status = STABLE, since = "0.4.3" )
    public void setComment( final String comment );

    /**
     *  <p>{@summary Sets the given comment to the given group.}</p>
     *  <p>The new comment will replace any already existing comment.</p>
     *
     *  @param  group   The group.
     *  @param  comment The comment.
     *
     *  @since 0.4.3
     */
    @API( status = STABLE, since = "0.4.3" )
    public void setComment( final String group, final String comment );

    /**
     *  <p>{@summary Sets the given comment to the value that is identified by
     *  the given group and key.}</p>
     *  <p>The new comment will replace any already existing comment.</p>
     *
     *  @param  group   The group.
     *  @param  key The key for the value.
     *  @param  comment The comment.
     *
     *  @since 0.4.3
     */
    @API( status = STABLE, since = "0.4.3" )
    public void setComment( final String group, final String key, final String comment );

    /**
     *  <p>{@summary Stores the given value with the given key to the given
     *  group.}</p>
     *
     *  @param  group   The group.
     *  @param  key The key.
     *  @param  value   The value.
     */
    public void setValue( final String group, final String key, final String value );

    /**
     *  <p>{@summary Stores the given value with the given key to the given
     *  group.}</p>
     *
     *  @param  <S> The source type for the value.
     *  @param  group   The group.
     *  @param  key The key.
     *  @param  value   The value.
     *  @param  stringConverter The instance of
     *      {@link StringConverter}
     *      that is used to convert the value to a String.
     */
    public default <S> void setValue( final String group, final String key, final S value, final StringConverter<S> stringConverter )
    {
        setValue( group, key, requireNonNullArgument( stringConverter, "stringConverter" ).toString( value ) );
    }   //  setValue()
}
//  interface INIFile

/*
 *  End of File
 */