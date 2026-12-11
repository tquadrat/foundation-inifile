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

package org.tquadrat.foundation.inifile.resource;

import static org.apiguardian.api.API.Status.STABLE;

import java.io.IOException;
import java.io.InputStream;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.inifile.ReadOnlyINIFile;
import org.tquadrat.foundation.inifile.internal.INIFileImpl;

/**
 *  <p>{@summary The API for the read-only access to Windows-style
 *  configuration files that lives a program resources.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: ResourceINIFile.java 1321 2026-12-06 16:47:36Z tquadrat $
 *
 *  @UMLGraph.link
 *  @since 0.25.17
 */
@SuppressWarnings( {"ClassNamePrefixedWithPackageName"} )
@ClassVersion( sourceVersion = "$Id: ResourceINIFile.java 1321 2026-12-06 16:47:36Z tquadrat $" )
@API( status = STABLE, since = "0.25.17" )
public sealed interface ResourceINIFile extends ReadOnlyINIFile
    permits INIFileImpl
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Reads the contents of an INI file from the given
     *  {@link InputStream}.}</p>
     *
     *  @param  inputStream The input stream.
     *  @return The new instance of {@class}.
     *  @throws IOException A problem occurred when reading the input stream.
     */
    public static ResourceINIFile open( final InputStream inputStream ) throws IOException { return INIFileImpl.open( inputStream ); }
}
//  interface ResourceINIFile

/*
 *  End of File
 */